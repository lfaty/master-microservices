package com.eazybytes.accounts.service;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.entity.Customer;
import com.eazybytes.accounts.exception.CustomerAlreadyExistsException;
import com.eazybytes.accounts.exception.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountsMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repository.AccountRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService{

    private AccountRepository accountRepository;
    private CustomerRepository customerRepository;

    /**
     * @param customerDto-CustomerDto Objet
     *
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        Optional<Customer> optionalCustomer =customerRepository.findByTelephone(customerDto.getTelephone());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Customer already registered with given telephone"
                    +customerDto.getTelephone());
        }
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Customer savedCustomer = customerRepository.save(customer);
        accountRepository.save(createNewAccount(savedCustomer));
    }

    /**
     * @param customer-Customer Objet
     * @return the new account details
     */

    private Accounts createNewAccount(Customer customer){
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getId());
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress((AccountsConstants.ADDRESS));

        return newAccount;
    }

    /**
     *
     * @param telephone - Input telephone
     * @return Accounts Details based on a given telephone
     */
    @Override
    public CustomerDto fetchAccount(String telephone) {
        Customer customer = customerRepository.findByTelephone(telephone).orElseThrow(
                ()->new ResourceNotFoundException("Customer","telephone",telephone)
        );

        Accounts accounts = accountRepository.findByCustomerId(customer.getId()).orElseThrow(
                ()->new ResourceNotFoundException("Account","customerId",customer.getId().toString())
        );

        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        customerDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));

        return customerDto;
    }

    /**
     *
     * @param customerDto -CustomerDto Objet
     * @return boolean indicing if the update of Account details is successful or not
     */
    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto =customerDto.getAccountsDto();
        if(accountsDto != null){
            Accounts accounts = accountRepository.findById(accountsDto.getId()).orElseThrow(
                    ()-> new ResourceNotFoundException("Account", "Id", accountsDto.getId().toString())
            );

            AccountsMapper.mapToAccounts(accountsDto, accounts);
            accounts = accountRepository.save(accounts);

            Long customerId = accounts.getCustomerId();
            Customer customer = customerRepository.findById(customerId).orElseThrow(
                    ()-> new ResourceNotFoundException("Customer", "CustomerId", customerId.toString())
            );

            CustomerMapper.mapToCustomer(customerDto, customer);
            customerRepository.save(customer);
            isUpdated = true;
        }
        return isUpdated;
    }

    /**
     *
     * @param telephone - Input telephone
     * @return boolean indicating if the delete of Account details is successful or not
     */
    @Override
    public boolean deleteAccount(String telephone) {
        Customer customer = customerRepository.findByTelephone(telephone).orElseThrow(
                ()->new ResourceNotFoundException("Customer","telephone",telephone)
        );
        accountRepository.deleteByCustomerId(customer.getId());
        customerRepository.deleteById(customer.getId());
        return true;
    }

}
