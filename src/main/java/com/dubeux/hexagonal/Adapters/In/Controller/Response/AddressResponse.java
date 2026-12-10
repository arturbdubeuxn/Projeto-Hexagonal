package com.dubeux.hexagonal.Adapters.In.Controller.Response;

import lombok.Data;

@Data
public class AddressResponse {
    private String street;
    private String city;
    private String state;
}
