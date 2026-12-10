package com.dubeux.hexagonal.Adapters.Out;

import com.dubeux.hexagonal.Adapters.Out.Repository.CustomerRepository;
import com.dubeux.hexagonal.Adapters.Out.Repository.Mapper.CustomerEntityMapper;
import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import com.dubeux.hexagonal.Application.Ports.Out.UpdateCustomerOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UpdateCustomerAdapter implements UpdateCustomerOutputPort {
    @Autowired
    CustomerRepository _customerRepository;

    @Autowired
    CustomerEntityMapper _customerEntityMapper;

    @Override
    public void update(Customer customer) {
        var entity = _customerEntityMapper.toCustomerEntity(customer);
        _customerRepository.save(entity);

    }
}
