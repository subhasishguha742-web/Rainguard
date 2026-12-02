package com.rainguard.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class DbTest {

    @Test
    fun `fresh install creates all tables with correct schema`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbFile = File(context.filesDir, "rainguard_test_fresh.db")
        if (dbFile.exists()) dbFile.delete()

        val db = Db(context)
        val readableDb = db.readableDatabase

        // Verify tables exist
        val tables = readableDb.rawQuery(
            "SELECT name FROM sqlite_master WHERE type='table'", null
        ).use { cursor ->
            buildList { while (cursor.moveToNext()) add(cursor.getString(0)) }
        }

        assertTrue(tables.contains("locations"))
        assertTrue(tables.contains("weather_snapshots"))
        assertTrue(tables.contains("weather_events"))
        assertTrue(tables.contains("alerts"))
        assertTrue(tables.contains("settings"))
        assertTrue(tables.contains("monitor_runs"))

        // Verify settings has default values
        readableDb.rawQuery("SELECT * FROM settings WHERE id = 1", null).use { cursor ->
            assertTrue(cursor.moveToFirst())
            assertEquals(60, cursor.getInt(cursor.getColumnIndexOrThrow("monitoring_interval")))
            assertEquals(50, cursor.getInt(cursor.getColumnIndexOrThrow("rain_threshold")))
            assertEquals(1, cursor.getInt(cursor.getColumnIndexOrThrow("sound_enabled")))
            assertEquals(1, cursor.getInt(cursor.getColumnIndexOrThrow("vibration_enabled")))
            assertEquals(1, cursor.getInt(cursor.getColumnIndexOrThrow("gps_enabled")))
            assertEquals("C", cursor.getString(cursor.getColumnIndexOrThrow("temperature_unit")))
        }

        // Verify thunderstorm_probability column exists (fresh install applies V2 which adds it)
        val columns = readableDb.rawQuery("PRAGMA table_info(weather_snapshots)", null).use { cursor ->
            buildList { while (cursor.moveToNext()) add(cursor.getString(1)) }
        }
        assertTrue(columns.contains("thunderstorm_probability"))

        // Verify indexes exist
        val indexes = readableDb.rawQuery(
            "SELECT name FROM sqlite_master WHERE type='index'", null
        ).use { cursor ->
            buildList { while (cursor.moveToNext()) add(cursor.getString(0)) }
        }
        assertTrue(indexes.contains("idx_snapshots_loc_time"))
        assertTrue(indexes.contains("idx_events_loc_status_start"))
        assertTrue(indexes.contains("idx_alerts_dedupe"))

        dbFile.delete()
    }

    @Test
    fun `migration v1 to v2 adds thunderstorm_probability column`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbFile = File(context.filesDir, "rainguard_test_migration.db")
        if (dbFile.exists()) dbFile.delete()

        // Create with version 1
        class TestHelperV1 : SQLiteOpenHelper(context, "rainguard_test_migration.db", null, 1) {
            override fun onCreate(db: SQLiteDatabase) {
                Migrations.apply(db, 1)
            }
            override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
        }
        val dbV1 = TestHelperV1()
        val readableV1 = dbV1.readableDatabase

        // Verify column doesn't exist in V1
        val columnsV1 = readableV1.rawQuery("PRAGMA table_info(weather_snapshots)", null).use { cursor ->
            buildList { while (cursor.moveToNext()) add(cursor.getString(1)) } // column name
        }
        assertTrue(!columnsV1.contains("thunderstorm_probability"))

        // Close V1 helper before opening V2
        dbV1.close()

        // Upgrade to V2 - this triggers onUpgrade
        class TestHelperV2 : SQLiteOpenHelper(context, "rainguard_test_migration.db", null, 2) {
            override fun onCreate(db: SQLiteDatabase) {
                // Not called when upgrading from existing DB
                Migrations.apply(db, 1)
                Migrations.apply(db, 2)
            }
            override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
                (oldVersion + 1..newVersion).forEach { v -> Migrations.apply(db, v) }
            }
        }
        val dbV2 = TestHelperV2()
        val readableV2 = dbV2.readableDatabase

        // Verify V2 migration ran: column was added (no DROP COLUMN in V2)
        val columnsV2 = readableV2.rawQuery("PRAGMA table_info(weather_snapshots)", null).use { cursor ->
            buildList { while (cursor.moveToNext()) add(cursor.getString(1)) }
        }
        assertTrue(columnsV2.contains("thunderstorm_probability"))
        // Verify other columns still exist
        assertTrue(columnsV2.contains("precipitation_probability"))
        assertTrue(columnsV2.contains("precipitation"))

        dbV2.close()
        dbFile.delete()
    }

    @Test
    fun `fresh install and v1-to-v2 upgrade produce identical schema`() {
        val context = ApplicationProvider.getApplicationContext<Context>()

        // Fresh install (schema version 2)
        val freshDbFile = File(context.filesDir, "rainguard_test_fresh_schema.db")
        if (freshDbFile.exists()) freshDbFile.delete()
        val freshDb = Db(context)
        val freshColumns = freshDb.readableDatabase.rawQuery("PRAGMA table_info(weather_snapshots)", null).use { cursor ->
            buildList { while (cursor.moveToNext()) add(cursor.getString(1)) }
        }
        freshDb.close()
        freshDbFile.delete()

        // V1 -> V2 upgrade
        val migDbFile = File(context.filesDir, "rainguard_test_mig_schema.db")
        if (migDbFile.exists()) migDbFile.delete()
        class TestHelperV1 : SQLiteOpenHelper(context, "rainguard_test_mig_schema.db", null, 1) {
            override fun onCreate(db: SQLiteDatabase) { Migrations.apply(db, 1) }
            override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
        }
        val dbV1 = TestHelperV1()
        dbV1.close()

        class TestHelperV2 : SQLiteOpenHelper(context, "rainguard_test_mig_schema.db", null, 2) {
            override fun onCreate(db: SQLiteDatabase) { Migrations.apply(db, 1); Migrations.apply(db, 2) }
            override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
                (oldVersion + 1..newVersion).forEach { v -> Migrations.apply(db, v) }
            }
        }
        val dbV2 = TestHelperV2()
        val migColumns = dbV2.readableDatabase.rawQuery("PRAGMA table_info(weather_snapshots)", null).use { cursor ->
            buildList { while (cursor.moveToNext()) add(cursor.getString(1)) }
        }
        dbV2.close()
        migDbFile.delete()

        // Both should have identical columns (including thunderstorm_probability)
        assertEquals(freshColumns, migColumns)
    }

    @Test
    fun `migration v2 to v3 keeps settings intact`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbFile = File(context.filesDir, "rainguard_test_migration_v3.db")
        if (dbFile.exists()) dbFile.delete()

        // Build a V2 database
        class TestHelperV2 : SQLiteOpenHelper(context, "rainguard_test_migration_v3.db", null, 2) {
            override fun onCreate(db: SQLiteDatabase) {
                Migrations.apply(db, 1)
                Migrations.apply(db, 2)
            }
            override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
        }
        val dbV2 = TestHelperV2()
        dbV2.close()

        // Upgrade to V3 — V3 is guarded (reminder_interval already present from V1), so
        // it must be a no-op that leaves settings readable.
        class TestHelperV3 : SQLiteOpenHelper(context, "rainguard_test_migration_v3.db", null, 3) {
            override fun onCreate(db: SQLiteDatabase) {
                Migrations.apply(db, 1)
                Migrations.apply(db, 2)
            }
            override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
                (oldVersion + 1..newVersion).forEach { v -> Migrations.apply(db, v) }
            }
        }
        val dbV3 = TestHelperV3()
        val settingsCols = dbV3.readableDatabase.rawQuery("PRAGMA table_info(settings)", null).use { cursor ->
            buildList { while (cursor.moveToNext()) add(cursor.getString(1)) }
        }
        assertTrue(settingsCols.contains("reminder_interval"))
        dbV3.readableDatabase.rawQuery("SELECT reminder_interval FROM settings WHERE id = 1", null).use { cursor ->
            assertTrue(cursor.moveToFirst())
            assertEquals(60, cursor.getInt(0))
        }
        dbV3.close()
        dbFile.delete()
    }
}