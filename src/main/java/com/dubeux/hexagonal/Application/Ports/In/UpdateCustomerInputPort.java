package com.dubeux.hexagonal.Application.Ports.In;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;

public interface UpdateCustomerInputPort {

     void update(Customer customer, String zipcode);
}
