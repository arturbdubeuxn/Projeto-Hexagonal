package com.dubeux.hexagonal.Application.Core.Usecase;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import com.dubeux.hexagonal.Application.Ports.In.FindCustomerByIdInputPort;
import com.dubeux.hexagonal.Application.Ports.In.UpdateCustomerInputPort;
import com.dubeux.hexagonal.Application.Ports.Out.FindAddressByZipCoudeOutPort;
import com.dubeux.hexagonal.Application.Ports.Out.FindCustomerByIdOutputPort;
import com.dubeux.hexagonal.Application.Ports.Out.UpdateCustomerOutputPort;

public class UpdateCustomerUseCase implements UpdateCustomerInputPort {
    private final FindCustomerByIdInputPort _findCustomerByIdInputPort;
    private final FindAddressByZipCoudeOutPort _findAddressByZipCodeOutputPort;
    private final UpdateCustomerOutputPort _updateCustomerOutputPort;

    public UpdateCustomerUseCase(FindCustomerByIdInputPort findCustomerByIdInputPort, FindAddressByZipCoudeOutPort findAddressByZipCodeOutputPort, UpdateCustomerOutputPort updateCustomerOutputPort) {
        _findCustomerByIdInputPort = findCustomerByIdInputPort;
        _findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        _updateCustomerOutputPort = updateCustomerOutputPort;
    }

    @Override
    public void update(Customer customer, String zipcode) {
        _findCustomerByIdInputPort.find(customer.getId());
        var address = _findAddressByZipCodeOutputPort.find(zipcode);
        customer.setAddress(address);
        _updateCustomerOutputPort.update(customer);


    }
}
