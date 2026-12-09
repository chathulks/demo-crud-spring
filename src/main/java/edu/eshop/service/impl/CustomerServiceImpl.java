package edu.eshop.service.impl;

import edu.eshop.dto.Customer;
import edu.eshop.entity.CustomerEntity;
import edu.eshop.repository.CustomerRepository;
import edu.eshop.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    final CustomerRepository repository;

    @Override
    public void newCustomer(Customer customer) {
        ModelMapper modelMapper = new ModelMapper();
        CustomerEntity customerEntity = modelMapper.map(customer,CustomerEntity.class);
        repository.save(customerEntity);
    }

    @Override
    public ArrayList<Customer> getAll(String address) {

        List<CustomerEntity> list;

        if(address != null){
            list = repository.findAllByAddress(address);
        }else {
            list = repository.findAll();
        }

        ArrayList<Customer> customerArrayList = new ArrayList<>();
        list.forEach(customerEntity -> customerArrayList.add(new ModelMapper().map(customerEntity,Customer.class)));

        return customerArrayList;
    }
}
