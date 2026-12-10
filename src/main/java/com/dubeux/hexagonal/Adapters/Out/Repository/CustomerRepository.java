package com.dubeux.hexagonal.Adapters.Out.Repository;

import com.dubeux.hexagonal.Adapters.Out.Repository.Entity.CustomerEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository<CustomerEntity,String> {
}
