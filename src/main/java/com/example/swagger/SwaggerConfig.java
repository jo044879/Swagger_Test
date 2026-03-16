package com.example.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("타이틀로 알려줘 API")
                        .version("1.0 -> commit처럼 이제 이게 얼마나 바뀌었다 알려주기 가능")
                        .description("어떤 내용인지 알려주기 뭐 추가되었다 이런거 가능"));
    }
}