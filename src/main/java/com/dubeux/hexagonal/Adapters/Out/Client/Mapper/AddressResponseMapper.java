package com.dubeux.hexagonal.Adapters.Out.Client.Mapper;

import com.dubeux.hexagonal.Adapters.Out.Client.Response.AddressResponse;
import com.dubeux.hexagonal.Application.Core.Domain.Address;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressResponseMapper {

    Address toAddress(AddressResponse addressResponse);
}
