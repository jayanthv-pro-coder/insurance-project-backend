package com.example.insurmysqldemo.dto;

import com.example.insurmysqldemo.models.Claim;

import java.sql.Blob;
import java.util.Date;
import java.util.Set;

public class CustomerResponse {

    private String custId;
    private String custFname;
    private String custLname;
    private Date custDob;
    private String custGender;
    private String custAddress;
    private Integer custMobNumber;
    private String custEmail;
    private String custPassportNumber;
    private String custMaritalStatus;
    private Set<ClaimResponse> claims;
    String custImage;

    public String getCustImage() {
        return custImage;
    }

    public void setCustImage(String custImage) {
        this.custImage = custImage;
    }

    public Set<ClaimResponse> getClaims() {
        return claims;
    }

    public CustomerResponse(String custId, String custFname, String custLname, Date custDob, String custGender, String custAddress, Integer custMobNumber, String custEmail, String custPassportNumber, String custMaritalStatus, Set<ClaimResponse> claims) {
        this.custId = custId;
        this.custFname = custFname;
        this.custLname = custLname;
        this.custDob = custDob;
        this.custGender = custGender;
        this.custAddress = custAddress;
        this.custMobNumber = custMobNumber;
        this.custEmail = custEmail;
        this.custPassportNumber = custPassportNumber;
        this.custMaritalStatus = custMaritalStatus;
        this.claims = claims;
    }

    public CustomerResponse() {
    }

    public void setClaims(Set<ClaimResponse> claims) {
        this.claims = claims;
    }

    // Getters and Setters
    public String getCustId() {
        return custId;
    }

    public void setCustId(String custId) {
        this.custId = custId;
    }

    public String getCustFname() {
        return custFname;
    }

    public void setCustFname(String custFname) {
        this.custFname = custFname;
    }

    public String getCustLname() {
        return custLname;
    }

    public void setCustLname(String custLname) {
        this.custLname = custLname;
    }

    public Date getCustDob() {
        return custDob;
    }

    public void setCustDob(Date custDob) {
        this.custDob = custDob;
    }

    public String getCustGender() {
        return custGender;
    }

    public void setCustGender(String custGender) {
        this.custGender = custGender;
    }

    public String getCustAddress() {
        return custAddress;
    }

    public void setCustAddress(String custAddress) {
        this.custAddress = custAddress;
    }

    public Integer getCustMobNumber() {
        return custMobNumber;
    }

    public void setCustMobNumber(Integer custMobNumber) {
        this.custMobNumber = custMobNumber;
    }

    public String getCustEmail() {
        return custEmail;
    }

    public void setCustEmail(String custEmail) {
        this.custEmail = custEmail;
    }

    public String getCustPassportNumber() {
        return custPassportNumber;
    }

    public void setCustPassportNumber(String custPassportNumber) {
        this.custPassportNumber = custPassportNumber;
    }

    public String getCustMaritalStatus() {
        return custMaritalStatus;
    }

    public void setCustMaritalStatus(String custMaritalStatus) {
        this.custMaritalStatus = custMaritalStatus;
    }
}
