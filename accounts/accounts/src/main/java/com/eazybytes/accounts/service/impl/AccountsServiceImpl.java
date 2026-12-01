package com.eazybytes.accounts.service.impl;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.entity.Customer;
import com.eazybytes.accounts.exception.CustomerAlreadyExistsException;
import com.eazybytes.accounts.exception.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountsMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repository.AccountsRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import com.eazybytes.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.ReadOnlyFileSystemException;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;
    /**
     *
     * @param customerDto Customer Data object
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto,new Customer());
        Optional<Customer> opt = customerRepository.findByMobileNumber(customerDto.getMobileNumber());

        if(opt.isPresent()){
            throw new CustomerAlreadyExistsException("Customer already registered with mobile number "
            +customerDto.getMobileNumber());
        }

        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("mstabosz");

        Customer savedCustomer = customerRepository.save(customer);
        accountsRepository.save(createNewAccount(savedCustomer));
    }

    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow( () -> new ResourceNotFoundException(
                "Customer", "mobileNumber", mobileNumber
        ));

        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customer ID", String.valueOf(customer.getCustomerId())
                ));

        CustomerDto cdt = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        cdt.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));

        return cdt;
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean updateSuccessful = false;

        AccountsDto ad = customerDto.getAccountsDto();
        if(ad != null){
            long accountNumber = ad.getAccountNumber();
            Accounts account = accountsRepository.findById(accountNumber).orElseThrow(
            () -> new ResourceNotFoundException("Account", "accountNumber",String.valueOf(accountNumber)));

            AccountsMapper.mapToAccounts(ad, account);

            account = accountsRepository.save(account);

            long customerId = account.getCustomerId();
            Customer customer = customerRepository.findById(customerId).orElseThrow(
                    () -> new ResourceNotFoundException("Customer", "accountNumber", String.valueOf(customerId)));

            CustomerMapper.mapToCustomer(customerDto,customer);
            customerRepository.save(customer);
            updateSuccessful = true;
        }

        return updateSuccessful;
    }

    private Accounts createNewAccount(Customer customer){
        Accounts newAccount = new Accounts();


        newAccount.setCustomerId(customer.getCustomerId());
        long accountNumber = 1000000000L + new Random().nextInt(900000000);
        newAccount.setAccountNumber(accountNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);

        return newAccount;
    }

    public boolean deleteAccount(String mobileNumber){
        boolean deleteSuccessful = false;

        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );

        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());

        deleteSuccessful = true;

        return deleteSuccessful;
    }


}
