package com.example.insurmysqldemo.models;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ClaimId implements Serializable {


    @Column(name = "Claim_Id", nullable = false)
    private String claimId;


    @Column(name = "Cust_Id", nullable = false)
    private String custId;

   /*  @ManyToOne
    @JoinColumn(name = "cust_id", nullable = false)
    private Customer customer;

    public ClaimId(String claimId, String custId, Customer customer) {
        this.claimId = claimId;
        this.custId = custId;
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }*/

    public ClaimId() {
    }

    public ClaimId(String claimId, String custId) {
        this.claimId = claimId;
        this.custId = custId;
    }

    public String getClaimId() {
        return claimId;
    }

    public void setClaimId(String claimId) {
        this.claimId = claimId;
    }

    public String getCustId() {
        return custId;
    }

    public void setCustId(String custId) {
        this.custId = custId;
    }

    /*@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ClaimId claimId1 = (ClaimId) o;
        return Objects.equals(claimId, claimId1.claimId) &&
               Objects.equals(custId, claimId1.custId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(claimId, custId);
    }*/

    @Override
    public String toString() {
        return "ClaimId{" +
                "claimId='" + claimId + '\'' +
                ", custId='" + custId + '\'' +
                '}';
    }
}
