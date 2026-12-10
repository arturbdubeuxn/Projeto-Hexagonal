package com.dubeux.hexagonal.Application.Ports.Out;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;

public interface InsertCustomerOutputPort {
    void insert(Customer customer);
}
