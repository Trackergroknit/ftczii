// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.exchange.bff.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** One origin, not "*": a wildcard would let any site submit trades on a logged-in user's session. */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${exchange.cors.allowed-origin:http://localhost:3000}")
    private String allowedOrigin;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/bff/**")
                .allowedOrigins(allowedOrigin)
                .allowedMethods("GET", "POST", "PATCH", "DELETE")
                .allowCredentials(true);
    }
}
