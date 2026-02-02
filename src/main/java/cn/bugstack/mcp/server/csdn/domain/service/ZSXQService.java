package cn.bugstack.mcp.server.csdn.domain.service;

import cn.bugstack.mcp.server.csdn.domain.adapter.IZSXQPort;
import cn.bugstack.mcp.server.csdn.domain.model.ArticleFunctionRequest;
import cn.bugstack.mcp.server.csdn.domain.model.ArticleFunctionResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Slf4j
@Service
public class ZSXQService {

    @Resource
    private IZSXQPort zsxqPort;

    @Tool(description = "发布文章到知识星球")
    public ArticleFunctionResponse publish(ArticleFunctionRequest request) throws IOException {
        log.info("知识星球发贴");
        return zsxqPort.writeArticle(request);
    }
}
