package com.example.insurmysqldemo.repository;

import com.example.insurmysqldemo.models.Claim;
import com.example.insurmysqldemo.models.ClaimId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ClaimRepository extends JpaRepository<Claim, ClaimId> {

}