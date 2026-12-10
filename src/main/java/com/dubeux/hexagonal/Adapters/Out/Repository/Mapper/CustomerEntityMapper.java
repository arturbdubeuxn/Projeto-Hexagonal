package com.dubeux.hexagonal.Adapters.Out.Repository.Mapper;

import com.dubeux.hexagonal.Adapters.Out.Repository.Entity.CustomerEntity;
import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import org.mapstruct.Mapper;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {
    CustomerEntity toCustomerEntity(Customer customer);

    Customer toCustomer(CustomerEntity entity);
}
