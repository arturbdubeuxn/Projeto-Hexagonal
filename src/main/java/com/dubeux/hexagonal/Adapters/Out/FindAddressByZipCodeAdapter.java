package com.dubeux.hexagonal.Adapters.Out;

import com.dubeux.hexagonal.Adapters.Out.Client.FindAddressByZipCodeClient;
import com.dubeux.hexagonal.Adapters.Out.Client.Mapper.AddressResponseMapper;
import com.dubeux.hexagonal.Application.Core.Domain.Address;
import com.dubeux.hexagonal.Application.Ports.Out.FindAddressByZipCoudeOutPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FindAddressByZipCodeAdapter implements FindAddressByZipCoudeOutPort {
    @Autowired
    private FindAddressByZipCodeClient _findAddressByZipCodeClient;
    @Autowired
    private AddressResponseMapper _addressResponseMapper;
    @Override
    public Address find(String zipCode) {
        var addressResponse = _findAddressByZipCodeClient.find(zipCode);
        return _addressResponseMapper.toAddress(addressResponse);
    }
}
