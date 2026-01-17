package org.example.final_project.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class DIContainer {
    @Bean
    @Scope("singleton")//singleton(default) : sẽ tạo một instance duy nhất của ModelMapper trong toàn bộ ứng dụng
    // prototype: mỗi lần yêu cầu sẽ tạo một instance mới
    public ModelMapper modelMapper (){
        return new ModelMapper();
    }
}