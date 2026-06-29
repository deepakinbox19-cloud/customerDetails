package com.customer.rest.service;

import com.customer.rest.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    public CustomerDto insertCustomer(CustomerDto customerDto);
    public List<CustomerDto> showAllCustomer(CustomerDto customerDto);
    public CustomerDto findCustomerById(Integer regNo) throws Exception;
    public void deleteCustomerById(Integer regNo) throws Exception;
    public CustomerDto updateCustomer(CustomerDto customerDto);
}
