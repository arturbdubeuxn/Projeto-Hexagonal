package com.dubeux.hexagonal.Adapters.In.Controller;

import com.dubeux.hexagonal.Adapters.In.Controller.Mapper.CustomerMapper;
import com.dubeux.hexagonal.Adapters.In.Controller.Request.CustomerRequest;
import com.dubeux.hexagonal.Adapters.In.Controller.Response.CustomerResponse;
import com.dubeux.hexagonal.Application.Core.Domain.Customer;
import com.dubeux.hexagonal.Application.Ports.In.DeleteCustomerInputPort;
import com.dubeux.hexagonal.Application.Ports.In.FindCustomerByIdInputPort;
import com.dubeux.hexagonal.Application.Ports.In.InsertCustomerInputPort;
import com.dubeux.hexagonal.Application.Ports.In.UpdateCustomerInputPort;
import com.dubeux.hexagonal.Application.Ports.Out.FindCustomerByIdOutputPort;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    @Autowired
    InsertCustomerInputPort _insertCustomerInputPort;
    @Autowired
    private CustomerMapper _customerMapper;
    @Autowired
    private FindCustomerByIdInputPort _findCustomerByIdInPut;
    @Autowired
    private UpdateCustomerInputPort _updateCustomerInputPort;
    @Autowired
    private DeleteCustomerInputPort _deleteCustomerInputPort;

    @PostMapping
    public ResponseEntity<Void> insert( @Valid @RequestBody CustomerRequest request){
        var model =_customerMapper.toCustomer(request);
        _insertCustomerInputPort.insert(model,request.getZipCode());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse>findById(@PathVariable final String id){
        var customer = _findCustomerByIdInPut.find(id);
        return ResponseEntity.ok(_customerMapper.toCustomerResponse(customer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void>update(@PathVariable final String id, @RequestBody CustomerRequest request){
        Customer customer  = _customerMapper.toCustomer(request);
        customer.setId(id);
        _updateCustomerInputPort.update(customer,request.getZipCode());
        return ResponseEntity.noContent().build();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>delete(@PathVariable final String id){
        _deleteCustomerInputPort.delete(id);
        return  ResponseEntity.noContent().build();
    }



}
