package dev.cyberjar.migrationdemo;

import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration(proxyBeanMethods = false)
public class JacksonConfig {

    @Bean
    Jackson2ObjectMapperBuilderCustomizer creditSerializerCustomizer() {

        return builder ->
                builder.serializerByType(
                        BigDecimal.class,
                        new CreditSerializer()
                );
    }
}