package com.dubeux.hexagonal.Application.Ports.In;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;

public interface FindCustomerByIdInputPort {
    Customer find(String id);
}
