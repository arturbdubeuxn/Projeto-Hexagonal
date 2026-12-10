package com.dubeux.hexagonal.Adapters.In.Controller.Mapper;

import com.dubeux.hexagonal.Adapters.In.Controller.Request.CustomerRequest;
import com.dubeux.hexagonal.Adapters.In.Controller.Response.CustomerResponse;
import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mapping(target = "id",ignore = true)
    @Mapping(target = "address",ignore = true)
    @Mapping(target = "isValidCpf",ignore = true)
    Customer toCustomer(CustomerRequest customerRequest);

    CustomerResponse toCustomerResponse (Customer customer);

}
