package com.dubeux.hexagonal.Application.Core.Usecase;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import com.dubeux.hexagonal.Application.Ports.In.FindCustomerByIdInputPort;
import com.dubeux.hexagonal.Application.Ports.Out.FindCustomerByIdOutputPort;

public class FindCustomerByIdUseCase implements FindCustomerByIdInputPort {
    private final FindCustomerByIdOutputPort _findCustomerByIdOutputPort;

    public FindCustomerByIdUseCase(FindCustomerByIdOutputPort findCustomerByIdOutputPort) {
        _findCustomerByIdOutputPort = findCustomerByIdOutputPort;
    }
    @Override
    public Customer find(String id){
        return _findCustomerByIdOutputPort.find(id)
                .orElseThrow(() -> new RuntimeException("Customer not Found"));
    }
}
