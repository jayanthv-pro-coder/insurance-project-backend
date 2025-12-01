 package com.example.insurmysqldemo.service;

import com.example.insurmysqldemo.dto.ClaimResponse;
import com.example.insurmysqldemo.dto.CustomerRequest;
import com.example.insurmysqldemo.dto.CustomerResponse;
import com.example.insurmysqldemo.models.Customer;
import com.example.insurmysqldemo.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.Blob;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

 @Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public CustomerResponse getCustomerById(String id) {
        CustomerResponse customerDetails = new CustomerResponse();
        Set<ClaimResponse> claims = new HashSet<>(); // Initialize claims to null or an empty list if needed
        customerRepository.findById(id).map(customer -> {
            customerDetails.setCustId(customer.getCustId());
            customerDetails.setCustFname(customer.getCustFname());
            customerDetails.setCustLname(customer.getCustLname());
            customerDetails.setCustDob(customer.getCustDob());
            customerDetails.setCustGender(customer.getCustGender());
            customerDetails.setCustAddress(customer.getCustAddress());
            customerDetails.setCustMobNumber(customer.getCustMobNumber());
            customerDetails.setCustEmail(customer.getCustEmail());
            customerDetails.setCustPassportNumber(customer.getCustPassportNumber());
            customerDetails.setCustMaritalStatus(customer.getCustMaritalStatus());
            if(customer.getImage() != null) {

               /* try {
                    Blob imageBlob = new SerialBlob(customer.getImage());
                    customerDetails.setCustImage(imageBlob);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }*/
                String base64Image = Base64.getEncoder().encodeToString(customer.getImage());
                customerDetails.setCustImage(base64Image);

            }

            customer.getClaims().forEach(claim -> {
                ClaimResponse claimResponse = new ClaimResponse();
                claimResponse.setClaimId(claim.getClaimId().getClaimId());
                claimResponse.setCustId(claim.getClaimId().getCustId());
                claimResponse.setAgreementId(claim.getAgreementId());
                claimResponse.setClaimAmount(claim.getClaimAmount());
                claimResponse.setIncidentId(claim.getIncidentId());
                claimResponse.setDamageType(claim.getDamageType());
                claimResponse.setDateOfClaim(claim.getDateOfClaim());
                claimResponse.setClaimStatus(claim.getClaimStatus());
                claims.add(claimResponse);
            });
            customerDetails.setClaims(claims);
            return customerDetails;
        });
        return customerDetails;
    }

     public void addNewCustomer(CustomerRequest customerRequest) throws IOException, ParseException {
        Customer customer = new Customer();
        customer.setCustId(customerRequest.getCustId());
        customer.setCustFname(customerRequest.getCustFname());
        customer.setCustLname(customerRequest.getCustLname());
         SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        customer.setCustDob(dateFormat.parse(customerRequest.getCustDob()));

        customer.setCustGender(customerRequest.getCustGender());
        customer.setCustAddress(customerRequest.getCustAddress());
        customer.setCustMobNumber(customerRequest.getCustMobNumber());
        customer.setCustEmail(customerRequest.getCustEmail());
        customer.setCustPassportNumber(customerRequest.getCustPassportNumber());
        customer.setCustMaritalStatus(customerRequest.getCustMaritalStatus());
        //customer.setImage(customerRequest.getCustImage().getBytes());
        customerRepository.save(customer);
     }




    /*public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }*/

    /*public Optional<Customer> updateCustomer(String id, Customer customerDetails) {
        return customerRepository.findById(id).map(customer -> {
            customer.setCustFname(customerDetails.getCustFname());
            customer.setCustLname(customerDetails.getCustLname());
            customer.setCustDob(customerDetails.getCustDob());
            customer.setCustGender(customerDetails.getCustGender());
            customer.setCustAddress(customerDetails.getCustAddress());
            customer.setCustMobNumber(customerDetails.getCustMobNumber());
            customer.setCustEmail(customerDetails.getCustEmail());
            customer.setCustPassportNumber(customerDetails.getCustPassportNumber());
            customer.setCustMaritalStatus(customerDetails.getCustMaritalStatus());
            return customerRepository.save(customer);
        });*/
    }

