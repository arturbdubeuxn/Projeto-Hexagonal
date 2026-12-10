package com.dubeux.hexagonal.Adapters.In.Controller.Response;

import com.dubeux.hexagonal.Application.Core.Domain.Address;
import lombok.Data;

@Data
public class CustomerResponse {
    private String name;
    private Address address;
    private String cpf;
    private boolean isValidCpf;
}
