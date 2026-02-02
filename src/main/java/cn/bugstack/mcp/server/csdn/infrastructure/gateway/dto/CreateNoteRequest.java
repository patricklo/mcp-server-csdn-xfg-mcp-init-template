package cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @description 创建笔记请求DTO
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @create 2025-01-26
 */
@Data
public class CreateNoteRequest {

    @JsonProperty("req_data")
    private ReqData reqData;

    @Data
    public static class ReqData {
        private String text;

        @JsonProperty("image_ids")
        private String[] imageIds;
    }
}
