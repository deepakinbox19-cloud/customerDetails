package com.customer.rest.serviceImpl;

import com.customer.rest.dto.CustomerDto;
import com.customer.rest.entities.Customer;
import com.customer.rest.repository.CustomerRepository;
import com.customer.rest.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    @Override
    public CustomerDto insertCustomer(CustomerDto customerDto) {
        Customer customer = new Customer();
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setPassword(customerDto.getPassword());
        System.out.println(customer.getName() + " " + customer.getEmail() + " " + customer.getPassword());
        Customer customer1 = customerRepository.save(customer);
        customerDto.setRegNo(customer1.getRegNo());
        return customerDto;
    }

    @Override
    public List<CustomerDto> showAllCustomer(CustomerDto customerDto) {
        List<Customer> allcustomer = customerRepository.findAll();
        List<CustomerDto> allcust = new ArrayList<>();
        for (Customer cust : allcustomer) {
            CustomerDto custDto = new CustomerDto();
            custDto.setRegNo(cust.getRegNo());
            custDto.setName(cust.getName());
            custDto.setEmail(cust.getEmail());
            custDto.setPassword(cust.getPassword());
            allcust.add(custDto);
        }
        return allcust;
    }

    @Override
    public CustomerDto findCustomerById(Integer regNo) throws Exception {
        Customer cust = customerRepository.findById(regNo)
                .orElseThrow(() -> new Exception("Reg no not found: " + regNo));
        CustomerDto custDto = new CustomerDto();
        custDto.setRegNo(cust.getRegNo());
        custDto.setName(cust.getName());
        custDto.setEmail(cust.getEmail());
        custDto.setPassword(cust.getPassword());
        return custDto;
    }

    @Override
    public void deleteCustomerById(Integer regNo) throws Exception {
        Customer cust = customerRepository.findById(regNo)
                .orElseThrow(() -> new Exception("Reg no not found: " + regNo));
        customerRepository.delete(cust);
    }

    @Override
    public CustomerDto updateCustomer(CustomerDto customerDto){
        Customer cust = new Customer();
        cust.setRegNo(customerDto.getRegNo());
        cust.setName(customerDto.getName());
        cust.setEmail(customerDto.getEmail());
        cust.setPassword(customerDto.getPassword());
        customerRepository.save(cust);
        return customerDto;
    }
}
