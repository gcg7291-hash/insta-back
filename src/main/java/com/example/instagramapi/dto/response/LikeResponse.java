package com.example.instagramapi.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LikeResponse {
    private boolean liked;
    private long likesCount;


// { liked: true, likeCount: 10}
    public static LikeResponse of(boolean liked, long likesCount){
        return LikeResponse.builder()
                .liked(liked)
                .likesCount(likesCount)
                .build();
    }
}

