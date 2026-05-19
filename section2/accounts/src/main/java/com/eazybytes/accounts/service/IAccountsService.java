package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDto;

public interface IAccountsService {

    /**
     *
     * @param customerDto-CustomerDto Objet
     */
    void createAccount(CustomerDto customerDto);

    /**
     *
     * @param telephone - Input telephone
     * @return Accounts Details based on a given telephone
     */
    CustomerDto fetchAccount(String telephone);

    /**
     *
     * @param customerDto -CustomerDto Objet
     * @return boolean indicing if the update of Account details is successful or not
     */
    boolean updateAccount(CustomerDto customerDto);

    /**
     *
     * @param telephone - Input telephone
     * @return boolean indicating if the delete of Account details is successful or not
     */
    boolean deleteAccount(String telephone);
}
