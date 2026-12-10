package com.dubeux.hexagonal.Config;

import com.dubeux.hexagonal.Adapters.Out.DeleteCustomerByIdAdapter;
import com.dubeux.hexagonal.Application.Core.Usecase.DeleteCustomerUseCase;
import com.dubeux.hexagonal.Application.Core.Usecase.FindCustomerByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeleteCustomerConfig {
    @Bean
    public DeleteCustomerUseCase deleteCustomerUseCase(FindCustomerByIdUseCase findCustomerByIdUseCase, DeleteCustomerByIdAdapter deleteCustomerByIdAdapter){
        return new DeleteCustomerUseCase(findCustomerByIdUseCase,deleteCustomerByIdAdapter);
    }
}
