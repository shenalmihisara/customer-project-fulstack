package edu.icet.service;

import edu.icet.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    void addCustomer(CustomerDto customerDto);

    List<CustomerDto> getAllCustomer();

    void deleteCustomerById(Integer id);

    void updateCustomerById(Integer id, CustomerDto customerDto);

    CustomerDto searchById(Integer id);

    List<CustomerDto> SearchCustomerByName(String name);
}
