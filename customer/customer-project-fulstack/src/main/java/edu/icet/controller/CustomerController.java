package edu.icet.controller;

import edu.icet.dto.CustomerDto;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/add")
    public void addCustomer(@RequestBody CustomerDto customerDto){
        customerService.addCustomer(customerDto);
    }

    @GetMapping("/get-all")
    public List<CustomerDto> getAllCustomer(){
        return customerService.getAllCustomer();
    }

    @DeleteMapping("/deleteById/{id}")
    public void DeleteCustomerById(@PathVariable Integer id){
        customerService.deleteCustomerById(id);
    }

    @PutMapping("/updateById/{id}")
    public void updateCustomerById(@PathVariable Integer id, @RequestBody CustomerDto customerDto){
        customerService.updateCustomerById(id, customerDto);
    }

    @GetMapping("/getCustomerById/{id}")
    public CustomerDto SearchCustomerById(@PathVariable Integer id){
        return customerService.searchById(id);
    }

    @GetMapping("/getCustomerByName/{name}")
    public List<CustomerDto> SearchCustomerByName(@PathVariable String name){
        return customerService.SearchCustomerByName(name);
    }
}
