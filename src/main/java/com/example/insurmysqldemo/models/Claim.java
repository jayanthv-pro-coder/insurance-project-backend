package com.example.insurmysqldemo.models;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.sql.Date;


@Entity
@Table(name = "claim")
public class Claim implements Serializable {

    private static final long serialVersionUID = 1L;

  /*  @Id
    @Column(name = "Claim_Id", nullable = false)
    private String claimId;

    @Id
    @Column(name = "Cust_Id", nullable = false)
    private String custId;*/

    @EmbeddedId
    ClaimId claimId;

    @Column(name = "Agreement_Id", nullable = false)
    private String agreementId;

    @Column(name = "Claim_Amount", nullable = false)
    private Integer claimAmount;

    @Column(name = "Incident_Id", nullable = false)
    private String incidentId;

    @Column(name = "Damage_Type", nullable = false)
    private String damageType;

    @Column(name = "Date_Of_Claim", nullable = false)
    private Date dateOfClaim;

    @Column(name = "Claim_Status", nullable = false)
    private String claimStatus;

    @ManyToOne
    @JoinColumn(name = "cust_id", nullable = false, insertable=false, updatable=false)
    private Customer customer;

    public Customer getCustomer() {
        return customer;
    }

    public Claim(ClaimId claimId, String agreementId, Integer claimAmount, String incidentId, String damageType, Date dateOfClaim, String claimStatus, Customer customer) {
        this.claimId = claimId;
        this.agreementId = agreementId;
        this.claimAmount = claimAmount;
        this.incidentId = incidentId;
        this.damageType = damageType;
        this.dateOfClaim = dateOfClaim;
        this.claimStatus = claimStatus;
        this.customer = customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

   /* public Claim(ClaimId claimId, String agreementId, Integer claimAmount, String incidentId, String damageType, Date dateOfClaim, String claimStatus) {
        this.claimId = claimId;
        this.agreementId = agreementId;
        this.claimAmount = claimAmount;
        this.incidentId = incidentId;
        this.damageType = damageType;
        this.dateOfClaim = dateOfClaim;
        this.claimStatus = claimStatus;
    }*/

    public Claim() {
    }

    public ClaimId getClaimId() {
        return claimId;
    }

    public void setClaimId(ClaimId claimId) {
        this.claimId = claimId;
    }

    public String getAgreementId() {
        return agreementId;
    }

    public void setAgreementId(String agreementId) {
        this.agreementId = agreementId;
    }

    public Integer getClaimAmount() {
        return claimAmount;
    }

    public void setClaimAmount(Integer claimAmount) {
        this.claimAmount = claimAmount;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
    }

    public String getDamageType() {
        return damageType;
    }

    public void setDamageType(String damageType) {
        this.damageType = damageType;
    }

    public Date getDateOfClaim() {
        return dateOfClaim;
    }

    public void setDateOfClaim(Date dateOfClaim) {
        this.dateOfClaim = dateOfClaim;
    }

    public String getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus;
    }
}
