package cn.bugstack.mcp.server.csdn;

import cn.bugstack.mcp.server.csdn.domain.service.ZSXQService;
import cn.bugstack.mcp.server.csdn.infrastructure.gateway.IZSXQService;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
@Configuration
public class McpServerApplication {

    private static final String ZSXQ_BASE_URL = "https://api.zsxq.com/";

    public static void main(String[] args) {
        SpringApplication.run(McpServerApplication.class, args);
    }

    @Bean
    public OkHttpClient okHttpClient() {
        return new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();
    }

    @Bean
    public Retrofit zsxqRetrofit(OkHttpClient okHttpClient) {
        ObjectMapper objectMapper = new ObjectMapper();
        return new Retrofit.Builder()
                .baseUrl(ZSXQ_BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(JacksonConverterFactory.create(objectMapper))
                .build();
    }

    @Bean
    public IZSXQService zsxqService(Retrofit zsxqRetrofit) {
        return zsxqRetrofit.create(IZSXQService.class);
    }

    @Bean
    public ToolCallbackProvider zsxqTools(ZSXQService zsxqService) {
        return MethodToolCallbackProvider.builder().toolObjects(zsxqService).build();
    }
}
