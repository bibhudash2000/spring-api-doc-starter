package com.odibizz.apidoc.autoconfig;

import com.odibizz.apidoc.config.ApiDocProperties;
import com.odibizz.apidoc.controller.ApiDocsController;
import com.odibizz.apidoc.service.ApiDocService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;


@Configuration
@ConditionalOnWebApplication
@EnableConfigurationProperties(ApiDocProperties.class)
public class ApiDocAutoConfiguration {


    @Bean
    public ApiDocService apiDocService(RequestMappingHandlerMapping handlerMapping, ApiDocProperties properties) {
        return new ApiDocService(handlerMapping, properties);
    }


    @Bean
    public ApiDocsController apiDocsController(ApiDocService apiDocService) {
        return new ApiDocsController(apiDocService);
    }
}