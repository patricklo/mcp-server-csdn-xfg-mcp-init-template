package cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @description 创建笔记响应DTO
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @create 2025-01-26
 */
@Data
public class CreateNoteResponse {

    private Boolean succeeded;

    @JsonProperty("resp_data")
    private RespData respData;

    @Data
    public static class RespData {
        private Note note;
    }

    @Data
    public static class Note {
        @JsonProperty("note_id")
        private Long noteId;

        private String text;

        @JsonProperty("create_time")
        private String createTime;

        private Owner owner;

        private Reference reference;

        @JsonProperty("likes_count")
        private Integer likesCount;

        @JsonProperty("comments_count")
        private Integer commentsCount;

        @JsonProperty("referenced_count")
        private Integer referencedCount;

        @JsonProperty("latest_likes")
        private List<Object> latestLikes;

        @JsonProperty("show_comments")
        private List<Object> showComments;
    }

    @Data
    public static class Owner {
        @JsonProperty("user_id")
        private Long userId;

        @JsonProperty("unique_id")
        private String uniqueId;

        private String name;

        @JsonProperty("avatar_url")
        private String avatarUrl;

        private String location;
    }

    @Data
    public static class Reference {
        private String type;
        private String text;
    }
}
