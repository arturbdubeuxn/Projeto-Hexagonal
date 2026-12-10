package com.dubeux.hexagonal.Adapters.Out.Repository.Entity;

import lombok.Data;

@Data
public class AddressEntity {
    private String street;
    private String city;
    private String state;
}
