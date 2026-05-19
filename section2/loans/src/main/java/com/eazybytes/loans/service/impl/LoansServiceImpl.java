package com.eazybytes.loans.service.impl;
import com.eazybytes.loans.constants.LoansConstants;
import com.eazybytes.loans.dto.LoansDto;
import com.eazybytes.loans.entity.Loans;
import com.eazybytes.loans.exception.LoanAlreadyExistsException;
import com.eazybytes.loans.exception.ResourceNotFoundException;
import com.eazybytes.loans.mapper.LoansMapper;
import com.eazybytes.loans.repository.LoansRepository;
import com.eazybytes.loans.service.ILoansService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class LoansServiceImpl implements ILoansService {

    private LoansRepository loansRepository;

    /**
     * @param telephone - Mobile Number of the Customer
     */
    @Override
    public void createLoan(String telephone) {
        Optional<Loans> optionalLoans= loansRepository.findByTelephone(telephone);
        if(optionalLoans.isPresent()){
            throw new LoanAlreadyExistsException("Loan already registered with given telephone "+telephone);
        }
        loansRepository.save(createNewLoan(telephone));
    }

    /**
     * @param telephone - Mobile Number of the Customer
     * @return the new loan details
     */
    private Loans createNewLoan(String telephone) {
        Loans newLoan = new Loans();
        newLoan.setTelephone(telephone);
        newLoan.setLoanType(LoansConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        return newLoan;
    }

    /**
     *
     * @param telephone - Input mobile Number
     * @return Loan Details based on a given telephone
     */
    @Override
    public LoansDto fetchLoan(String telephone) {
        Loans loans = loansRepository.findByTelephone(telephone).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "telephone", telephone)
        );
        return LoansMapper.mapToLoansDto(loans, new LoansDto());
    }

    /**
     *
     * @param loansDto - LoansDto Object
     * @return boolean indicating if the update of loan details is successful or not
     */
    @Override
    public boolean updateLoan(LoansDto loansDto) {
        Loans loans = loansRepository.findById(loansDto.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "id", loansDto.getId().toString()));
        LoansMapper.mapToLoans(loansDto, loans);
        loansRepository.save(loans);
        return true;
    }

    /**
     * @param telephone - Input MobileNumber
     * @return boolean indicating if the delete of loan details is successful or not
     */
    @Override
    public boolean deleteLoan(String telephone) {
        Loans loans = loansRepository.findByTelephone(telephone).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "telephone", telephone)
        );
        loansRepository.deleteById(loans.getId());
        return true;
    }
}
