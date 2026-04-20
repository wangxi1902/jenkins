package com.codex.jenkinshello.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final WebLogInterceptor webLogInterceptor;

    public WebMvcConfig(WebLogInterceptor webLogInterceptor) {
        this.webLogInterceptor = webLogInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(webLogInterceptor).addPathPatterns("/**");
    }
}
