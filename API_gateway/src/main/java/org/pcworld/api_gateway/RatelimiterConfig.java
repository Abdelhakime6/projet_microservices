package org.pcworld.api_gateway;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import reactor.core.publisher.Mono;

@Configuration
public class RatelimiterConfig {

    @Bean
    @Primary
    KeyResolver keyResolver(){
        return exchange -> {

        String user = exchange.getRequest().getQueryParams().getFirst("user");

            return Mono.just(user != null ? user : "anonymous");
        };
    }

    @Bean
    KeyResolver ipKeyresolver(){
        return exchange -> {
            String ip = exchange.getRequest().getRemoteAddress().getAddress().getHostAddress();
            return Mono.just(ip);
        };
    }

//    @Bean
//    RedisRateLimiter redisRateLimiter(){
//        return new RedisRateLimiter(10,20);
//    }

}
