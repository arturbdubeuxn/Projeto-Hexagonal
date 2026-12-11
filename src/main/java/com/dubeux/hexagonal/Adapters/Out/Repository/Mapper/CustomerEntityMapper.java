package com.dubeux.hexagonal.Adapters.Out.Repository.Mapper;

import com.dubeux.hexagonal.Adapters.Out.Repository.Entity.CustomerEntity;
import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {
    @Mapping(source = "validCpf", target = "isValidCpf")
    CustomerEntity toCustomerEntity(Customer customer);

    @Mapping(source = "isValidCpf", target = "validCpf")
    Customer toCustomer(CustomerEntity entity);
}
