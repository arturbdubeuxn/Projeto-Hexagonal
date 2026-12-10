package com.dubeux.hexagonal.Application.Ports.Out;

public interface SendCpfForValidationOutputPort {

    void send(String cpf);
}
