package com.dubeux.hexagonal.Application.Ports.Out;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;

import java.util.Optional;

public interface FindCustomerByIdOutputPort {
    Optional<Customer> find(String id);
}
