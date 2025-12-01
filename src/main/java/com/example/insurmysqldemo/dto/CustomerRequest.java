package com.example.insurmysqldemo.dto;

import org.springframework.web.multipart.MultipartFile;

public class CustomerRequest {

    private String custId;
    private String custFname;
    private String custLname;
    private String custDob;

    @Override
    public String toString() {
        return "CustomerRequest{" +
                "custId='" + custId + '\'' +
                ", custFname='" + custFname + '\'' +
                ", custLname='" + custLname + '\'' +
                ", custDob=" + custDob +
                ", custGender='" + custGender + '\'' +
                ", custAddress='" + custAddress + '\'' +
                ", custMobNumber=" + custMobNumber +
                ", custEmail='" + custEmail + '\'' +
                ", custPassportNumber='" + custPassportNumber + '\'' +
                ", custMaritalStatus='" + custMaritalStatus + '\'' +

                '}';
    }

    private String custGender;
    private String custAddress;
    private Integer custMobNumber;
    private String custEmail;
    private String custPassportNumber;
    private String custMaritalStatus;


    public CustomerRequest(String custId, String custFname, String custLname, String custDob, String custGender, String custAddress, Integer custMobNumber, String custEmail, String custPassportNumber, String custMaritalStatus) {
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
        //this.custImage = custImage;
    }

    public CustomerRequest() {
    }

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

    public String getCustDob() {
        return custDob;
    }

    public void setCustDob(String custDob) {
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

   /* public MultipartFile getCustImage() {
        return custImage;
    }

    public void setCustImage(MultipartFile custImage) {
        this.custImage = custImage;
    }*/
}
