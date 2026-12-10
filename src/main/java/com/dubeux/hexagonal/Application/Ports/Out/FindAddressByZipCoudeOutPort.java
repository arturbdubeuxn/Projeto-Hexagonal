package com.dubeux.hexagonal.Application.Ports.Out;

import com.dubeux.hexagonal.Application.Core.Domain.Address;

public interface FindAddressByZipCoudeOutPort {

    Address find(String zipCode);
}
