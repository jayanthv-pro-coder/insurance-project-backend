package com.example.insurmysqldemo.dto;

import java.sql.Date;

public class ClaimResponse {

    private String claimId;
    private String custId;
    private String agreementId;
    private Integer claimAmount;
    private String incidentId;
    private String damageType;
    private Date dateOfClaim;
    private String claimStatus;

    // Getters and Setters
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

    public ClaimResponse() {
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

    public ClaimResponse(String claimId, String custId, String agreementId, Integer claimAmount, String incidentId, String damageType, Date dateOfClaim, String claimStatus) {
        this.claimId = claimId;
        this.custId = custId;
        this.agreementId = agreementId;
        this.claimAmount = claimAmount;
        this.incidentId = incidentId;
        this.damageType = damageType;
        this.dateOfClaim = dateOfClaim;
        this.claimStatus = claimStatus;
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