package com.yagmurdagli.apitests.base;

import com.yagmurdagli.apitests.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.jupiter.api.BeforeAll;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

import static org.hamcrest.Matchers.lessThan;

/**
 * Tüm test sınıflarının ortak tabanı.
 * Tekrarlanan ayarlar (base URI, content type, cevap süresi) tek yerde tanımlanır.
 */
public abstract class BaseApiTest {

    protected static RequestSpecification requestSpec;
    protected static ResponseSpecification responseTimeSpec;

    @BeforeAll
    static void setUpSpecs() {
        // Türkçe Windows'ta "FAILURE".toLowerCase() -> "faılure" olur ve Rest Assured
        // 4xx cevaplarını yanlış işler. Testler her makinede aynı çalışsın diye dil sabitlenir.
        Locale.setDefault(Locale.ROOT);

        // Test başarısız olursa istek ve cevabı konsola yazdır (hata ayıklamayı kolaylaştırır)
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(TestConfig.BASE_URI)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();

        // Her cevap için ortak kural: x süre altında dönmeli
        responseTimeSpec = new ResponseSpecBuilder()
                .expectResponseTime(lessThan(TestConfig.MAX_RESPONSE_TIME_MS), TimeUnit.MILLISECONDS)
                .build();
    }
}
