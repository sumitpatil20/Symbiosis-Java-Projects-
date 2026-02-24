package com.sbi.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.sbi.dto.TransactionResponse;
import com.sbi.dto.TransferAccount;
import com.sbi.entity.Account;
import com.sbi.repository.AccountRepository;

@Service
public class AccountService {
    @Autowired
    private AccountRepository repository;
    @Autowired
    private TransactionResponse transactionResponse;
	public Account addAccount(Account account) {
		// TODO Auto-generated method stub		
		return repository.save(account);
	}
	public List<Account> getAccount() {
		// TODO Auto-generated method stub		
		return repository.findAll();
	}
	public Account getAccountById(int accountNumber) {
		// TODO Auto-generated method stub
		return repository.findById(accountNumber).get();
	}
	public Account getAccountByName(String name) {
		// TODO Auto-generated method stub
		
		return repository.findByaccountHolder(name);
	}
	public TransactionResponse deposit(TransferAccount transferAccount) {
		// TODO Auto-generated method stub
		Account senderAccount = repository.findByaccountHolder(transferAccount.getName());
		Account receiverAccount = repository.findById(transferAccount.getReceiverAccountNumber()).get();
		if(senderAccount.getBalance() >= transferAccount.getFees()) {
			double paidAmount = receiverAccount.getBalance()+transferAccount.getFees();
			receiverAccount.setBalance(paidAmount);
			Account accountResponse = repository.save(receiverAccount);
			if(accountResponse != null) {
				double amt = senderAccount.getBalance()-transferAccount.getFees();
				senderAccount.setBalance(amt);
				Account response = repository.save(receiverAccount);
				if(response != null) {				
				transactionResponse.setReceiverAccountNumber(transferAccount.getReceiverAccountNumber());
				transactionResponse.setSenderAccountNumber(senderAccount.getAccountNumber());
				transactionResponse.setStatus("SUCCESS");
				transactionResponse.setTransactionDateTime(LocalDateTime.now());
				String trid="SBIBANKTRAN-"+LocalDate.now().getMonthValue();
				Random rad= new Random(1000000);
				transactionResponse.setTransactionId( trid+rad.nextInt());
			}
			else {
				transactionResponse.setStatus("Amount no deduct from your account please contact your bank");
			}
		}
	} else {
				transactionResponse.setSenderAccountNumber(transferAccount.getSenderAccountNumber());
				transactionResponse.setStatus("Insufficient Balance");
				transactionResponse.setTransactionDateTime(LocalDateTime.now());
			}
		return transactionResponse;
}
	
	
//	public Account update(String accountHolder, Account account2) {
//		// TODO Auto-generated method stub
//		 Account account = repository.findByaccountHolder(accountHolder);
//			if(account!=null) {
//				if(account2.getAccountHolder() !=null)
//					account.setAccountHolder(account2.getAccountHolder());
//				if(account2.getType() != null)
//					account.setType(account2.getType());
//			}
//			setResponse(account2,account);
//			return account;
//	}
//	
//	private void setResponse(Account account2,Account ac) {
//		Account acc = repository.save(ac);
//		if(account2 !=null) {
//			
//			transactionResponse.setStatus("SUCCESS");
//		}
//		else {
//			transactionResponse.setStatus("FAIL");
//		}
//	}
	public Account updateAccount(int accountNumber, Account updatedAccountDetails) {
		// TODO Auto-generated method stub
		Account existingAccount = repository.findById(accountNumber).get();
		
		existingAccount.setAccountHolder(updatedAccountDetails.getAccountHolder());
		existingAccount.setType(updatedAccountDetails.getType());
		
		return repository.save(existingAccount);
	}
}	


