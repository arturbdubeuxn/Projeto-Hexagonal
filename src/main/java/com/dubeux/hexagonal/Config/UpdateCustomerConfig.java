package com.dubeux.hexagonal.Config;

import com.dubeux.hexagonal.Adapters.Out.FindAddressByZipCodeAdapter;
import com.dubeux.hexagonal.Adapters.Out.UpdateCustomerAdapter;
import com.dubeux.hexagonal.Application.Core.Usecase.FindCustomerByIdUseCase;
import com.dubeux.hexagonal.Application.Core.Usecase.UpdateCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UpdateCustomerConfig {
    @Bean
    public UpdateCustomerUseCase updateCustomerUseCase(FindCustomerByIdUseCase findCustomerByIdUseCase, FindAddressByZipCodeAdapter findAddressByZipCodeAdapter , UpdateCustomerAdapter updateCustomerAdapter){
        return new UpdateCustomerUseCase(findCustomerByIdUseCase,findAddressByZipCodeAdapter,updateCustomerAdapter);
    }
}
