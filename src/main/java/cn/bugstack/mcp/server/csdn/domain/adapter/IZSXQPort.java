package cn.bugstack.mcp.server.csdn.domain.adapter;

import cn.bugstack.mcp.server.csdn.domain.model.ArticleFunctionRequest;
import cn.bugstack.mcp.server.csdn.domain.model.ArticleFunctionResponse;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.CreateNoteRequest;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.dto.CreateNoteResponse;

import java.io.IOException;

public interface IZSXQPort {
    ArticleFunctionResponse writeArticle(ArticleFunctionRequest request) throws IOException;
}
