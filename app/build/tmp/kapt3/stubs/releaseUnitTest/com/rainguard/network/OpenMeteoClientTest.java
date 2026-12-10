package com.rainguard.network;

@org.junit.runner.RunWith(value = org.robolectric.RobolectricTestRunner.class)
@org.robolectric.annotation.Config(sdk = {34})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\b\u0010\f\u001a\u00020\tH\u0007J\b\u0010\r\u001a\u00020\tH\u0007J\b\u0010\u000e\u001a\u00020\tH\u0007J\b\u0010\u000f\u001a\u00020\tH\u0007J\b\u0010\u0010\u001a\u00020\tH\u0007J\b\u0010\u0011\u001a\u00020\tH\u0007J\b\u0010\u0012\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/rainguard/network/OpenMeteoClientTest;", "", "()V", "INVALID_JSON", "", "MISSING_PROB_JSON", "NULL_PROB_JSON", "VALID_JSON", "forecast url contains correct parameters", "", "geocode failure returns null", "parse empty hourly array returns null", "parse geocode empty or malformed returns null", "parse geocode results", "parse invalid json returns null", "parse missing hourly object returns null", "parse missing precipitation_probability returns null for prob", "parse null precipitation_probability entry returns null for that hour", "parse valid response returns all fields", "app_releaseUnitTest"})
public final class OpenMeteoClientTest {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String VALID_JSON = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String MISSING_PROB_JSON = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String INVALID_JSON = "{\"hourly\": {\"time\": [\"invalid\"}}}";
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String NULL_PROB_JSON = null;
    
    public OpenMeteoClientTest() {
        super();
    }
}