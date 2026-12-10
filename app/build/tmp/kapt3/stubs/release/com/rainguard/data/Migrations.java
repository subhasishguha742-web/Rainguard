package com.rainguard.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/rainguard/data/Migrations;", "", "()V", "SCHEMA_VERSION", "", "V1", "", "", "V2", "V3", "addColumnIfMissing", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "table", "column", "ddl", "apply", "version", "app_release"})
public final class Migrations {
    public static final int SCHEMA_VERSION = 3;
    
    /**
     * Version 1: initial schema.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> V1 = null;
    
    /**
     * Version 2: add thunderstorm_probability column (no DROP COLUMN - unsupported on old SQLite).
     * Column is kept as ignored; fresh installs and V1→V2 upgrades produce identical schema.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> V2 = null;
    
    /**
     * Version 3: ensure reminder_interval column on settings.
     * Guarded: V1 already creates it, so the ALTER runs only where missing.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> V3 = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.rainguard.data.Migrations INSTANCE = null;
    
    private Migrations() {
        super();
    }
    
    public final void apply(@org.jetbrains.annotations.NotNull()
    android.database.sqlite.SQLiteDatabase db, int version) {
    }
    
    /**
     * Add each column in `ddl` only if not already present (constant table name, safe).
     */
    private final void addColumnIfMissing(android.database.sqlite.SQLiteDatabase db, java.lang.String table, java.lang.String column, java.util.List<java.lang.String> ddl) {
    }
}