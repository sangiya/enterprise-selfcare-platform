package com.sangiya.selfcare.account;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AccountService {

    private static final Logger log = LoggerFactory.getLogger(AccountService.class);

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional(readOnly = true)
    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + id));
    }

    @Transactional(readOnly = true)
    public Account getAccountByNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }

    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account createAccount(Account account) {
        if (accountRepository.existsByAccountNumber(account.getAccountNumber())) {
            throw new DuplicateAccountException("Account number already exists: " + account.getAccountNumber());
        }
        if (accountRepository.existsByEmail(account.getEmail())) {
            throw new DuplicateAccountException("Email already registered: " + account.getEmail());
        }
        Account saved = accountRepository.save(account);
        log.info("Created account: {}", saved.getAccountNumber());
        return saved;
    }

    public Account updateAccount(Long id, AccountUpdateRequest request) {
        Account account = getAccount(id);
        account.setFullName(request.getFullName());
        account.setBillingAddress(request.getBillingAddress());
        account.setPhoneNumber(request.getPhoneNumber());
        Account saved = accountRepository.save(account);
        log.info("Updated account: {}", saved.getAccountNumber());
        return saved;
    }

    public void updatePlan(Long id, String newPlan) {
        Account account = getAccount(id);
        String previousPlan = account.getPlan();
        account.setPlan(newPlan);
        accountRepository.save(account);
        log.info("Plan changed for account {}: {} -> {}", account.getAccountNumber(), previousPlan, newPlan);
    }

    public static class AccountNotFoundException extends RuntimeException {
        public AccountNotFoundException(String message) {
            super(message);
        }
    }

    public static class DuplicateAccountException extends RuntimeException {
        public DuplicateAccountException(String message) {
            super(message);
        }
    }
}
