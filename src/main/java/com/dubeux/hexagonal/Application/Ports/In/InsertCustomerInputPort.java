package com.dubeux.hexagonal.Application.Ports.In;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;

public interface InsertCustomerInputPort {
    void insert(Customer customer, String zipCode);
}
