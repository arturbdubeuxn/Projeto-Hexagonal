package com.dubeux.hexagonal.Application.Core.Usecase;

import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import com.dubeux.hexagonal.Application.Ports.In.InsertCustomerInputPort;
import com.dubeux.hexagonal.Application.Ports.Out.FindAddressByZipCoudeOutPort;
import com.dubeux.hexagonal.Application.Ports.Out.InsertCustomerOutputPort;
import com.dubeux.hexagonal.Application.Ports.Out.SendCpfForValidationOutputPort;

public class InsertCustomerUseCase implements InsertCustomerInputPort {
    private final FindAddressByZipCoudeOutPort _findAddressByZipCodeOutPort;
    private final InsertCustomerOutputPort _insertCustomerOutputPort;
    private final SendCpfForValidationOutputPort sendCpfForValidationOutputPort;


    public InsertCustomerUseCase(FindAddressByZipCoudeOutPort findAddressByZipCodeOutPort, InsertCustomerOutputPort insertCustomerOutputPort, SendCpfForValidationOutputPort sendCpfForValidationOutputPort) {
        _findAddressByZipCodeOutPort = findAddressByZipCodeOutPort;
        _insertCustomerOutputPort = insertCustomerOutputPort;
        this.sendCpfForValidationOutputPort = sendCpfForValidationOutputPort;
    }
    @Override
    public void insert(Customer customer, String zipCode){
        var address = _findAddressByZipCodeOutPort.find(zipCode);
        customer.setAddress(address);
        _insertCustomerOutputPort.insert(customer);
        sendCpfForValidationOutputPort.send(customer.getCpf());
    }

}
