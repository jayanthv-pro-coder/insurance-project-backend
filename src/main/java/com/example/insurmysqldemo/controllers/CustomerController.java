package com.example.insurmysqldemo.controllers;
import com.example.insurmysqldemo.dto.CustomerRequest;
import com.example.insurmysqldemo.dto.CustomerResponse;
import com.example.insurmysqldemo.models.Customer;
import com.example.insurmysqldemo.repository.CustomerRepository;
import com.example.insurmysqldemo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    CustomerService customerService;

    @GetMapping("/all")
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable String id) {

        CustomerResponse customerResponse = customerService.getCustomerById(id);
        if(customerResponse.getCustId() == null) {
            return new ResponseEntity<>( HttpStatus.NOT_FOUND);
        }
        else {
            return new ResponseEntity<>(customerResponse, HttpStatus.OK);
        }
    }



    /*@PostMapping(value = "/addNewCustomer")
    public void uploadImage(@RequestParam(name = "custId",required = false) String custId,
                            @RequestParam("custFname") String custFname,
                            @RequestParam("custLname") String custLname,
                            @RequestParam(name = "custDob",required = false) String custDob,
                            @RequestParam(name = "custGender",required = false) String custGender,
                            @RequestParam(name = "custAddress",required = false) String custAddress,
                            @RequestParam("custMobNumber") Integer custMobNumber,
                            @RequestParam("custEmail") String custEmail,
                            @RequestParam(name = "custPassportNumber",required = false) String custPassportNumber,
                            @RequestParam(name = "custMaritalStatus",required = false) String custMaritalStatus,
                            @RequestParam(name = "custImg", required = false) MultipartFile custImage) {
        CustomerRequest customerRequest = new CustomerRequest(custId, custFname, custLname, custDob, custGender, custAddress, custMobNumber, custEmail, custPassportNumber, custMaritalStatus, custImage);
        try {
            customerService.addNewCustomer(customerRequest);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }*/

    @PostMapping(value = "/addNewCustomer")
    public void uploadImage(@RequestBody CustomerRequest customerRequest,
                            @RequestParam(name = "custImg", required = false) MultipartFile custImage) {
        //CustomerRequest customerRequest = new CustomerRequest(custId, custFname, custLname, custDob, custGender, custAddress, custMobNumber, custEmail, custPassportNumber, custMaritalStatus, custImage);
        try {
            customerService.addNewCustomer(customerRequest);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }


}
