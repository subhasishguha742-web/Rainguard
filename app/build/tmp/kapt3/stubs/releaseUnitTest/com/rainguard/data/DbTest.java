package com.rainguard.data;

@org.junit.runner.RunWith(value = org.robolectric.RobolectricTestRunner.class)
@org.robolectric.annotation.Config(sdk = {34})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007\u00a8\u0006\b"}, d2 = {"Lcom/rainguard/data/DbTest;", "", "()V", "fresh install and v1-to-v2 upgrade produce identical schema", "", "fresh install creates all tables with correct schema", "migration v1 to v2 adds thunderstorm_probability column", "migration v2 to v3 keeps settings intact", "app_releaseUnitTest"})
public final class DbTest {
    
    public DbTest() {
        super();
    }
}