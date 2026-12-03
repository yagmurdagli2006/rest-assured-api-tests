package com.yagmurdagli.apitests.tests;

import com.yagmurdagli.apitests.base.BaseApiTest;
import com.yagmurdagli.apitests.data.PostTestData;
import com.yagmurdagli.apitests.model.Post;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static com.yagmurdagli.apitests.data.PostTestData.CREATED_POST_ID;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("regression")
@DisplayName("POST /posts testleri")
class CreatePostTests extends BaseApiTest {

    @Test
    @Tag("smoke")
    @DisplayName("POJO request body ile gönderi oluşturulur: 201, gövde ve süre kontrolü")
    void createPost_withPojoBody_returnsCreatedPost() {
        Post request = PostTestData.newPost();

        given()
                .spec(requestSpec)
                .body(request)                                 // request body (JSON)
        .when()
                .post("/posts")
        .then()
                .spec(responseTimeSpec)                        // x süre altında cevap
                .statusCode(201)                               // status code kontrolü
                .body("id", equalTo(CREATED_POST_ID))          // body değer kontrolleri
                .body("userId", equalTo(request.getUserId()))
                .body("title", equalTo(request.getTitle()))
                .body("body", equalTo(request.getBody()));
    }

    @Test
    @DisplayName("Cevap POJO'ya dönüştürülüp alan alan karşılaştırılır")
    void createPost_responseDeserializesToPojo() {
        Post request = PostTestData.newPost();

        Post response = given()
                .spec(requestSpec)
                .body(request)
        .when()
                .post("/posts")
        .then()
                .spec(responseTimeSpec)
                .statusCode(201)
                .extract().as(Post.class);

        assertAll("Oluşturulan gönderi",
                () -> assertEquals(CREATED_POST_ID, response.getId()),
                () -> assertEquals(request.getUserId(), response.getUserId()),
                () -> assertEquals(request.getTitle(), response.getTitle()),
                () -> assertEquals(request.getBody(), response.getBody()));
    }

    @Test
    @DisplayName("Map ile kurulan request body de doğru işlenir")
    void createPost_withMapBody_returnsCreatedPost() {
        Map<String, Object> body = Map.of(
                "userId", 2,
                "title", "Map ile gönderi",
                "body", "Türkçe karakter kontrolü: ğüşiöç");

        given()
                .spec(requestSpec)
                .body(body)
        .when()
                .post("/posts")
        .then()
                .spec(responseTimeSpec)
                .statusCode(201)
                .body("id", notNullValue())
                .body("userId", equalTo(2))
                .body("body", containsString("ğüşiöç"));
    }
}
