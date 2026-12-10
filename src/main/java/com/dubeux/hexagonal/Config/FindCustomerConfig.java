package com.dubeux.hexagonal.Config;

import com.dubeux.hexagonal.Adapters.Out.FindCustomerByIdAdapter;
import com.dubeux.hexagonal.Application.Core.Usecase.FindCustomerByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FindCustomerConfig {
    @Bean
    public FindCustomerByIdUseCase findCustomerByIdUseCase(FindCustomerByIdAdapter findCustomerByIdAdapter){
        return new FindCustomerByIdUseCase(findCustomerByIdAdapter);
    }

}
