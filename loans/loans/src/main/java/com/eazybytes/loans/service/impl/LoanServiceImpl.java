package com.eazybytes.loans.service.impl;

import com.eazybytes.loans.constants.LoansConstants;
import com.eazybytes.loans.dto.LoanDto;
import com.eazybytes.loans.entity.Loan;
import com.eazybytes.loans.exception.LoanAlreadyExistsException;
import com.eazybytes.loans.exception.ResourceNotFoundException;
import com.eazybytes.loans.mapper.LoanMapper;
import com.eazybytes.loans.repository.LoansRepository;
import com.eazybytes.loans.service.LoanService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class LoanServiceImpl implements LoanService {
    LoansRepository loansRepository;

    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loan> loanCheck = loansRepository.findByMobileNumber(mobileNumber);
        if(loanCheck.isPresent()){
            throw new LoanAlreadyExistsException("Loan already exists for mobile number " +mobileNumber);
        }

        Loan newLoan = buildLoan(mobileNumber);
        loansRepository.save(newLoan);
    }

    @Override
    public LoanDto fetchLoan(String mobileNumber) {
        Optional<Loan> rlo = loansRepository.findByMobileNumber(mobileNumber);
        if(rlo.isEmpty()){
            throw new ResourceNotFoundException("Loan", "mobileNumber", mobileNumber);
        }

        Loan retrievedLoan = rlo.get();
        return LoanMapper.mapToLoanDto(retrievedLoan, new LoanDto());
    }

    @Override
    public boolean updateLoan(LoanDto loanDto) {
        Optional<Loan> elo = loansRepository.findByMobileNumber(loanDto.getMobileNumber());
        if(elo.isEmpty()){
            throw new ResourceNotFoundException("Loan","mobileNumber", loanDto.getMobileNumber());
        }
        loanDto.setLoanId(elo.get().getLoanId());
        Loan newValues = LoanMapper.mapToLoan(new Loan(), loanDto);
        loansRepository.save(newValues);

        return true;
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Optional<Loan> elo = loansRepository.findByMobileNumber(mobileNumber);
        if(elo.isEmpty()){
            throw new ResourceNotFoundException("Loan","mobileNumber", mobileNumber);
        }

        loansRepository.deleteById(elo.get().getLoanId());

        return true;
    }

    private Loan buildLoan(String mobileNumber){
        Loan dummyLoan = new Loan();
        Random loanRandomizer = new Random(System.currentTimeMillis());
        long total = loanRandomizer.nextLong(50l) * 1000;
        long amountPaid = loanRandomizer.nextLong(total);
        int loanTypeIndex = loanRandomizer.nextInt(LoansConstants.LOAN_TYPES.length);
        String loanType = LoansConstants.LOAN_TYPES[loanTypeIndex];

        dummyLoan.setMobileNumber(mobileNumber);
        dummyLoan.setLoanNumber(String.valueOf(loanRandomizer.nextLong(99999999l)));
        dummyLoan.setLoanType(loanType);
        dummyLoan.setTotalLoan(total);
        dummyLoan.setAmountPaid(amountPaid);
        dummyLoan.setOutstandingAmount(total - amountPaid);

        return dummyLoan;
    }
}
