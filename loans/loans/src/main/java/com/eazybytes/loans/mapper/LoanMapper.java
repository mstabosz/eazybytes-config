package com.eazybytes.loans.mapper;

import com.eazybytes.loans.dto.LoanDto;
import com.eazybytes.loans.entity.Loan;

public class LoanMapper {
    public static Loan mapToLoan(Loan loan, LoanDto loanDto){
        Loan mapped = new Loan();

        mapped.setLoanId(loanDto.getLoanId());
        mapped.setMobileNumber(loanDto.getMobileNumber());
        mapped.setLoanNumber(loanDto.getLoanNumber());
        mapped.setLoanType(loanDto.getLoanType());
        mapped.setTotalLoan(loanDto.getTotalLoan());
        mapped.setAmountPaid(loanDto.getAmountPaid());
        mapped.setOutstandingAmount(loanDto.getOutstandingAmount());

        return mapped;
    }

    public static LoanDto mapToLoanDto(Loan loan, LoanDto loanDto){
        LoanDto mapped = new LoanDto();

        mapped.setLoanId(loan.getLoanId());
        mapped.setMobileNumber(loan.getMobileNumber());
        mapped.setLoanNumber(loan.getLoanNumber());
        mapped.setLoanType(loan.getLoanType());
        mapped.setTotalLoan(loan.getTotalLoan());
        mapped.setAmountPaid(loan.getAmountPaid());
        mapped.setOutstandingAmount(loan.getOutstandingAmount());

        return mapped;
    }
}
