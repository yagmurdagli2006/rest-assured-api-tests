package com.yagmurdagli.apitests.data;

import com.yagmurdagli.apitests.model.Post;

/**
 * Test verilerini testlerden ayırır: veri değişirse sadece burası güncellenir.
 */
public final class PostTestData {

    public static final int EXISTING_POST_ID = 1;
    public static final int NON_EXISTING_POST_ID = 99999;
    public static final int USER_ID = 1;
    public static final int POSTS_PER_USER = 10;
    public static final String POST_1_TITLE =
            "sunt aut facere repellat provident occaecati excepturi optio reprehenderit";

    /** JSONPlaceholder yeni oluşturulan kayda her zaman id=101 verir. */
    public static final int CREATED_POST_ID = 101;

    private PostTestData() {
    }

    public static Post newPost() {
        return new Post(USER_ID,
                "Rest Assured ile API testi",
                "Bu kayıt otomatik regresyon testi tarafından oluşturuldu.");
    }
}
