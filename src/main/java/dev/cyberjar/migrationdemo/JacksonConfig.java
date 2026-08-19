package dev.cyberjar.migrationdemo;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.module.SimpleModule;

import java.math.BigDecimal;

@Configuration(proxyBeanMethods = false)
public class JacksonConfig {

    @Bean
    JsonMapperBuilderCustomizer creditSerializerCustomizer() {


        return builder -> {
            SimpleModule module = new SimpleModule();

            module.addSerializer(
                    BigDecimal.class,
                    new CreditSerializer()
            );

            builder.addModule(module);
        };
    }
}