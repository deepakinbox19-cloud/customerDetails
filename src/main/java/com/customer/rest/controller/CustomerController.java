package com.customer.rest.controller;

import com.customer.rest.Exception.ResponseMsg;
import com.customer.rest.dto.CustomerDto;
import com.customer.rest.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/xyz")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/newCustomer")
    public ResponseEntity<CustomerDto> addCustomer(@RequestBody CustomerDto customerDto) {
        CustomerDto customer = customerService.insertCustomer(customerDto);
        return new ResponseEntity<CustomerDto>(customer, HttpStatus.CREATED);
    }

    @GetMapping("/showAllCustomer")
    public ResponseEntity<List<CustomerDto>> dispAllCustomer(CustomerDto customerDto) {
        List<CustomerDto> allCustomer = customerService.showAllCustomer(customerDto);
        return new ResponseEntity<List<CustomerDto>>(allCustomer, HttpStatus.OK);

    }

    @GetMapping("/findCustomer/{id}")
    public ResponseEntity<?> findCustomer(@PathVariable("id") Integer regNo) throws Exception {
        try {
            CustomerDto customer = customerService.findCustomerById(regNo);
            return new ResponseEntity<CustomerDto>(customer, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
        }
    }

    @DeleteMapping("/deleteCustomer/{id}")
    public ResponseEntity<?> removeCustomerById(@PathVariable("id") Integer regNo) throws Exception {
        try {
            customerService.deleteCustomerById(regNo);
            return ResponseEntity.ok(new ResponseMsg("Deleted Successfully id: " + regNo));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
        }


    }
    @PutMapping("/updateCustomer")
    public ResponseEntity<CustomerDto> updateCustomer(@RequestBody CustomerDto customerDto) {

            CustomerDto customer = customerService.updateCustomer(customerDto);
            return new ResponseEntity<CustomerDto>(customer, HttpStatus.CREATED);
    }
}
