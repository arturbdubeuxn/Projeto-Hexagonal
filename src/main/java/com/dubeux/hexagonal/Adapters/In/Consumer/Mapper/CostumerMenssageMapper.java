package com.dubeux.hexagonal.Adapters.In.Consumer.Mapper;

import com.dubeux.hexagonal.Adapters.In.Consumer.Massage.CustomerMessage;
import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CostumerMenssageMapper {
    @Mapping(target = "address", ignore = true)
    Customer toCustomer(CustomerMessage customerMessage);

}
