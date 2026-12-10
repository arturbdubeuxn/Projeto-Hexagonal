package com.dubeux.hexagonal.Application.Core.Usecase;

import com.dubeux.hexagonal.Application.Ports.In.DeleteCustomerInputPort;
import com.dubeux.hexagonal.Application.Ports.In.FindCustomerByIdInputPort;
import com.dubeux.hexagonal.Application.Ports.Out.DeleteCustomerByIdOutputPort;

public class DeleteCustomerUseCase implements DeleteCustomerInputPort {
    private final FindCustomerByIdInputPort _findCustomerByIdInputPort;
    private final DeleteCustomerByIdOutputPort _deleteCustomerByIdOutputPort;

    public DeleteCustomerUseCase(FindCustomerByIdInputPort findCustomerByIdInputPort, DeleteCustomerByIdOutputPort deleteCustomerByIdOutputPort) {
        _findCustomerByIdInputPort = findCustomerByIdInputPort;
        _deleteCustomerByIdOutputPort = deleteCustomerByIdOutputPort;
    }

    @Override
    public void delete(String id) {
        _findCustomerByIdInputPort.find(id);
        _deleteCustomerByIdOutputPort.delete(id);

    }
}
