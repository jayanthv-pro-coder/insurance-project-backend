package com.example.insurmysqldemo.models;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

//@Data

@Entity
@Table(name = "customer")
public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
   // @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Cust_Id", nullable = false)
    private String custId;

    @Column(name = "Cust_FName", nullable = false)
    private String custFname;



    @Column(name = "Cust_LName", nullable = false)
    private String custLname;

    @Column(name = "Cust_DOB", nullable = false)
    private Date custDob;

    @Column(name = "Cust_Gender", nullable = false)
    private String custGender;

    @Column(name = "Cust_Address", nullable = false)
    private String custAddress;

    @Column(name = "Cust_MOB_Number", nullable = false)
    private Integer custMobNumber;

    @Column(name = "Cust_Email")
    private String custEmail;

    @Column(name = "Cust_Passport_Number")
    private String custPassportNumber;

    @Lob
    @Column(name = "Image", nullable = true)
    private byte[] image;

    // Getters and setters
    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return "Customer{" +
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
                ", claims=" + claims +
                '}';
    }

    @Column(name = "Cust_Marital_Status")
    private String custMaritalStatus;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Set<Claim> claims;

    public Set<Claim> getClaims() {
        return claims;
    }

    public void setClaims(Set<Claim> claims) {
        this.claims = claims;
    }

    public Customer() {
    }

    public Customer(String custId, String custFname, String custLname, Date custDob, String custGender, String custAddress, Integer custMobNumber, String custEmail, String custPassportNumber, String custMaritalStatus, Set<Claim> claims) {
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
