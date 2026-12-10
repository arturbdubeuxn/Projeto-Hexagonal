package com.dubeux.hexagonal.Adapters.Out;

import com.dubeux.hexagonal.Adapters.Out.Repository.CustomerRepository;
import com.dubeux.hexagonal.Adapters.Out.Repository.Mapper.CustomerEntityMapper;
import com.dubeux.hexagonal.Application.Ports.Out.DeleteCustomerByIdOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DeleteCustomerByIdAdapter implements DeleteCustomerByIdOutputPort {
    @Autowired
    CustomerEntityMapper _customerMapper;
    @Autowired
    CustomerRepository _customerRepository;
    @Override
    public void delete(String id) {
        _customerRepository.deleteById(id);

    }
}
