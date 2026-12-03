package com.yagmurdagli.apitests.config;

/**
 * Testlerin ortak ayarları. Değerler komut satırından ezilebilir:
 * mvn test -Dbase.uri=https://... -Dmax.response.time.ms=2000
 */
public final class TestConfig {

    public static final String BASE_URI =
            System.getProperty("base.uri", "https://jsonplaceholder.typicode.com");

    /** Her cevabın bu süreden (ms) kısa sürede dönmesi beklenir. */
    public static final long MAX_RESPONSE_TIME_MS =
            Long.parseLong(System.getProperty("max.response.time.ms", "3000"));

    private TestConfig() {
    }
}
