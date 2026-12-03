package com.yagmurdagli.apitests.tests;

import com.yagmurdagli.apitests.base.BaseApiTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.yagmurdagli.apitests.data.PostTestData.*;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

@Tag("regression")
@DisplayName("GET /posts testleri")
class GetPostsTests extends BaseApiTest {

    @Test
    @Tag("smoke")
    @DisplayName("Var olan gönderi getirilir: status 200, beklenen alanlar ve süre kontrolü")
    void getSinglePost_returnsExpectedPost() {
        given()
                .spec(requestSpec)
                .pathParam("id", EXISTING_POST_ID)
        .when()
                .get("/posts/{id}")
        .then()
                .spec(responseTimeSpec)                       // x süre altında cevap
                .statusCode(200)                              // status code kontrolü
                .contentType(ContentType.JSON)
                .body("id", equalTo(EXISTING_POST_ID))        // body değer kontrolleri
                .body("userId", equalTo(USER_ID))
                .body("title", equalTo(POST_1_TITLE))
                .body("body", not(emptyOrNullString()));
    }

    @Test
    @DisplayName("Gönderi cevabı JSON şemasına (sözleşmeye) uyar")
    void getSinglePost_matchesJsonSchema() {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts/{id}", EXISTING_POST_ID)
        .then()
                .spec(responseTimeSpec)
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    @ParameterizedTest(name = "id = {0}")
    @ValueSource(ints = {1, 25, 50, 100})
    @DisplayName("Farklı id değerleri için doğru gönderi döner")
    void getPostById_returnsSameId(int postId) {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts/{id}", postId)
        .then()
                .spec(responseTimeSpec)
                .statusCode(200)
                .body("id", equalTo(postId));
    }

    @Test
    @DisplayName("Query parametresi ile filtreleme: kullanıcının tüm gönderileri döner")
    void getPostsByUser_returnsOnlyThatUsersPosts() {
        given()
                .spec(requestSpec)
                .queryParam("userId", USER_ID)
        .when()
                .get("/posts")
        .then()
                .spec(responseTimeSpec)
                .statusCode(200)
                .body("$", hasSize(POSTS_PER_USER))
                .body("userId", everyItem(equalTo(USER_ID)))
                .body("id", everyItem(notNullValue()));
    }

    @Test
    @DisplayName("Negatif senaryo: olmayan gönderi 404 döner")
    void getNonExistingPost_returns404() {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts/{id}", NON_EXISTING_POST_ID)
        .then()
                .spec(responseTimeSpec)
                .statusCode(404);
    }
}
