package org.app.expensetracker.Configs;

import org.modelmapper.ModelMapper;
import org.modelmapper.record.RecordModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    ModelMapper mapper() {
        return new ModelMapper().registerModule(new RecordModule());
    }
}
