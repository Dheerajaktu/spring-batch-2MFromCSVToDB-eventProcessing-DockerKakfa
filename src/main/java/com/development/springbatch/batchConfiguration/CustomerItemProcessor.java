package com.development.springbatch.batchConfiguration;
import com.development.springbatch.entity.CustomerEntity;
import org.springframework.batch.item.ItemProcessor;

public class CustomerItemProcessor implements ItemProcessor<CustomerEntity, CustomerEntity> {

    @Override
    public CustomerEntity process(CustomerEntity customer) throws Exception {
        return customer;
    }
}
