package com.dubeux.hexagonal.Adapters.Out;

import com.dubeux.hexagonal.Adapters.Out.Repository.CustomerRepository;
import com.dubeux.hexagonal.Adapters.Out.Repository.Mapper.CustomerEntityMapper;
import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import com.dubeux.hexagonal.Application.Ports.Out.FindCustomerByIdOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class FindCustomerByIdAdapter implements FindCustomerByIdOutputPort {
    @Autowired
    private CustomerRepository _customerRepository;

    @Autowired
    private CustomerEntityMapper _customerMapper;

    @Override
    public Optional<Customer> find(String id) {
       var entity =  _customerRepository.findById(id);
        return entity.map(customerEntity -> _customerMapper.toCustomer(customerEntity));
    }
}
