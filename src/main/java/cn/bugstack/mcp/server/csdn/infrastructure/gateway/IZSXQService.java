package cn.bugstack.mcp.server.csdn.infrastructure.gateway;

import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.CreateNoteRequest;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.CreateNoteResponse;
import retrofit2.Call;
import retrofit2.http.*;

/**
 * @description 知识星球服务接口
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @create 2025-01-26
 */
public interface IZSXQService {

    /**
     * 创建笔记
     *
     * @param cookie Cookie字符串
     * @param xAduid x-aduid
     * @param xRequestId x-request-id
     * @param xSignature x-signature
     * @param xTimestamp x-timestamp
     * @param xVersion x-version
     * @param request 请求体
     * @return 响应结果
     */
    @POST("v2/notes")
    @Headers({
            "accept: application/json, text/plain, */*",
            "accept-language: en,zh-CN;q=0.9,zh;q=0.8,zh-TW;q=0.7,zh-HK;q=0.6",
            "content-type: application/json",
            "origin: https://wx.zsxq.com",
            "referer: https://wx.zsxq.com/",
            "user-agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36",
            "sec-fetch-mode: cors",
            "sec-fetch-site: same-site"
    })
    Call<CreateNoteResponse> createNote(
            @Header("Cookie") String cookie,
            @Header("x-aduid") String xAduid,
            @Header("x-request-id") String xRequestId,
            @Header("x-signature") String xSignature,
            @Header("x-timestamp") String xTimestamp,
            @Header("x-version") String xVersion,
            @Body CreateNoteRequest request
    );
}
