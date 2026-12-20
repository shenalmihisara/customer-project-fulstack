package edu.icet.service.impl;

import edu.icet.dto.CustomerDto;
import edu.icet.entity.CustomerEntity;
import edu.icet.repository.CustomerRepository;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ObjectMapper mapper;

    @Override
    public void addCustomer(CustomerDto customerDto) {
        CustomerEntity customerEntity = mapper.convertValue(customerDto, CustomerEntity.class);
        customerRepository.save(customerEntity);
    }

    @Override
    public List<CustomerDto> getAllCustomer() {
        Iterable<CustomerEntity> allCustomer = customerRepository.findAll();
        List<CustomerDto> customerDtoList = new ArrayList<>();

        allCustomer.forEach(CustomerEntity ->
                customerDtoList.add(mapper.convertValue(CustomerEntity, CustomerDto.class)));

        return customerDtoList;
    }

    @Override
    public void deleteCustomerById(Integer id) {
        customerRepository.deleteById(id);
    }
}
