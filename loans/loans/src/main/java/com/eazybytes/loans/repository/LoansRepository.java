package com.eazybytes.loans.repository;

import com.eazybytes.loans.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoansRepository extends JpaRepository<Loan,Long> {
    public Optional<Loan> findByMobileNumber(String mobileNumber);
}
