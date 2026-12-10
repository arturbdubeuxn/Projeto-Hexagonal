package com.dubeux.hexagonal.Application.Ports.Out;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;

public interface UpdateCustomerOutputPort {
    void update(Customer customer);
}
