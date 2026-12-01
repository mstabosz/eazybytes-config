package com.eazybytes.loans.service;

import com.eazybytes.loans.dto.LoanDto;

public interface LoanService {
    public void createLoan(String mobileNumber);
    public LoanDto fetchLoan(String mobileNumber);
    public boolean updateLoan(LoanDto loan);
    public boolean deleteLoan(String mobileNumber);
}
