// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.exchange.spot.matching.config;

import com.exchange.spot.matching.engine.MatchingEngine;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EngineConfig {

    @Bean
    public MatchingEngine matchingEngine() {
        return new MatchingEngine();
    }
}
