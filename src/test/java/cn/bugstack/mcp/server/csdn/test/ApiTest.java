package cn.bugstack.mcp.server.csdn.test;

import cn.bugstack.mcp.server.csdn.infrastructure.gateway.IZSXQService;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.CreateNoteRequest;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.CreateNoteResponse;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import retrofit2.Response;

import java.util.UUID;

/**
 * @description API测试类
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @create 2025-01-26
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class ApiTest {

    private final Logger log = LoggerFactory.getLogger(ApiTest.class);

    @Autowired
    private IZSXQService zsxqService;

    /**
     * 测试知识星球创建笔记接口
     */
    @Test
    public void testCreateNote() {
        log.info("========== 开始测试 IZSXQService.createNote 接口 ==========");
        
        try {
            // 1. 准备请求参数
            log.info("步骤1: 准备请求参数");
            CreateNoteRequest request = new CreateNoteRequest();
            CreateNoteRequest.ReqData reqData = new CreateNoteRequest.ReqData();
            reqData.setText("test\n");
            reqData.setImageIds(new String[0]);
            request.setReqData(reqData);
            log.info("请求内容: text={}, imageIds={}", reqData.getText(), reqData.getImageIds());

            // 2. 准备 Cookie（从 curl 命令中提取，实际使用时需要替换为有效的 Cookie）
            log.info("步骤2: 准备认证信息");
            String cookie = "sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%2219bc70621f5bc3-07d582485716d38-26061a51-3686400-19bc70621f6c1e%22%2C%22first_id%22%3A%22%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTliYzcwNjIxZjViYzMtMDdkNTgyNDg1NzE2ZDM4LTI2MDYxYTUxLTM2ODY0MDAtMTliYzcwNjIxZjZjMWUifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%22%2C%22value%22%3A%22%22%7D%2C%22%24device_id%22%3A%2219bc70621f5bc3-07d582485716d38-26061a51-3686400-19bc70621f6c1e%22%7D; zsxq_access_token=694ECCCD-1C25-48F0-8F57-ECCC2573E253_3CECBE79877F2DBE; abtest_env=product";

            // 3. 准备签名相关参数
            log.info("步骤3: 准备签名参数");
            // 注意：以下参数需要根据实际请求动态生成
            // x-signature 需要根据请求内容动态计算，每次请求可能不同
            String xAduid = "502a67610-e630-4ca4-75f6-df44558913f";
            String xRequestId = UUID.randomUUID().toString().replace("-", "");
            String xSignature = "e5b3190dfffabd05b7d382113c2272832fafe7df"; // 示例值，实际需要动态计算
            String xTimestamp = String.valueOf(System.currentTimeMillis() / 1000);
            String xVersion = "2.87.0";
            
            log.info("签名参数 - xAduid: {}, xRequestId: {}, xTimestamp: {}, xVersion: {}", 
                    xAduid, xRequestId, xTimestamp, xVersion);

            // 4. 调用接口
            log.info("步骤4: 调用 IZSXQService.createNote 接口");
            Response<CreateNoteResponse> response = zsxqService.createNote(
                    cookie,
                    xAduid,
                    xRequestId,
                    xSignature,
                    xTimestamp,
                    xVersion,
                    request
            ).execute();

            // 5. 处理响应
            log.info("步骤5: 处理响应结果");
            if (response.isSuccessful() && response.body() != null) {
                CreateNoteResponse responseBody = response.body();
                log.info("✅ 接口调用成功！");
                log.info("响应状态: succeeded = {}", responseBody.getSucceeded());
                
                if (responseBody.getRespData() != null && responseBody.getRespData().getNote() != null) {
                    CreateNoteResponse.Note note = responseBody.getRespData().getNote();
                    log.info("📝 笔记信息:");
                    log.info("  - 笔记ID: {}", note.getNoteId());
                    log.info("  - 内容: {}", note.getText());
                    log.info("  - 创建时间: {}", note.getCreateTime());
                    log.info("  - 点赞数: {}", note.getLikesCount());
                    log.info("  - 评论数: {}", note.getCommentsCount());
                    
                    if (note.getOwner() != null) {
                        CreateNoteResponse.Owner owner = note.getOwner();
                        log.info("👤 作者信息:");
                        log.info("  - 用户ID: {}", owner.getUserId());
                        log.info("  - 姓名: {}", owner.getName());
                        log.info("  - 位置: {}", owner.getLocation());
                    }
                } else {
                    log.warn("⚠️ 响应数据为空");
                }
            } else {
                log.error("❌ 接口调用失败！");
                log.error("HTTP状态码: {}", response.code());
                log.error("HTTP状态消息: {}", response.message());
                
                if (response.errorBody() != null) {
                    String errorBody = response.errorBody().string();
                    log.error("错误响应体: {}", errorBody);
                }
            }
            
            log.info("========== 测试 IZSXQService.createNote 接口完成 ==========");
        } catch (Exception e) {
            log.error("❌ 测试执行异常", e);
            log.error("异常堆栈:", e);
        }
    }
}
