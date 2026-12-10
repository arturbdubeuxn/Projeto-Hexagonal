package com.dubeux.hexagonal.Adapters.In.Consumer;

import com.dubeux.hexagonal.Adapters.In.Consumer.Mapper.CostumerMenssageMapper;
import com.dubeux.hexagonal.Adapters.In.Consumer.Massage.CustomerMessage;
import com.dubeux.hexagonal.Application.Ports.In.UpdateCustomerInputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ReceiveValidatedCpfConsumer {
    @Autowired
    private UpdateCustomerInputPort updateCustomerInputPort;

    @Autowired
    private CostumerMenssageMapper costumerMenssageMapper;

    @KafkaListener(topics = "tp-cpf-validated",groupId = "dubeux")
    public void receive(CustomerMessage customerMessage){
        var costumer = costumerMenssageMapper.toCustomer(customerMessage);
        updateCustomerInputPort.update(costumer,customerMessage.getZipCode());

    }
}
