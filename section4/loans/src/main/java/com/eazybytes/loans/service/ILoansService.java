package com.eazybytes.loans.service;

import com.eazybytes.loans.dto.LoansDto;

public interface ILoansService {

    /**
     *
     * @param telephone - Mobile Number of the Customer
     */
    void createLoan(String telephone);

    /**
     *
     * @param telephone - Input mobile Number
     *  @return Loan Details based on a given telephone
     */
    LoansDto fetchLoan(String telephone);

    /**
     *
     * @param loansDto - LoansDto Object
     * @return boolean indicating if the update of card details is successful or not
     */
    boolean updateLoan(LoansDto loansDto);

    /**
     *
     * @param telephone - Input Mobile Number
     * @return boolean indicating if the delete of loan details is successful or not
     */
    boolean deleteLoan(String telephone);

}
