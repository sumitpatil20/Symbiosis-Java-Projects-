package com.sbi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


import com.sbi.dto.TransactionResponse;
import com.sbi.dto.TransferAccount;
import com.sbi.entity.Account;
import com.sbi.service.AccountService;

@RestController
@RequestMapping("/sbi")
public class AccountController {
	@Autowired
	private AccountService service;
	
	@GetMapping("/")
	public String welcome() {
		return "Welcome to SBI Bank Application";
	}
	@RequestMapping(value="/addAccount", method = RequestMethod.POST,produces="application/json",consumes="application/json")
	public ResponseEntity<Account> addAccount(@RequestBody Account account){
		Account accountResponse = service.addAccount(account);
		return new ResponseEntity<Account>(accountResponse,HttpStatus.CREATED);
	}
	@RequestMapping(value="/getAccount", method = RequestMethod.GET,produces="application/json")
	public ResponseEntity<List<Account>> getAccount(){
		List<Account> accounts = service.getAccount();
		return new ResponseEntity<List<Account>>(accounts,HttpStatus.OK);
	}
	@RequestMapping(value="/getAccount/{accountNumber}", method = RequestMethod.GET,produces="application/json")
	public ResponseEntity<Account> getAccountById(@PathVariable int accountNumber){
		Account accounts = service.getAccountById(accountNumber);
		return new ResponseEntity<Account>(accounts,HttpStatus.OK);
	}
	@RequestMapping(value="/getAccountByName/{accountHolder}", method = RequestMethod.GET,produces="application/json")
	public ResponseEntity<Account> getAccountByName(@PathVariable String accountHolder){
		Account accounts = service.getAccountByName(accountHolder);
		return new ResponseEntity<Account>(accounts,HttpStatus.OK);
	}
	@RequestMapping(value="/fees", method = RequestMethod.POST,produces="application/json",consumes="application/json")
	public ResponseEntity<TransactionResponse> getAccountDeposit(@RequestBody TransferAccount transferAccount){
		return new ResponseEntity<TransactionResponse>(service.deposit(transferAccount),HttpStatus.OK);
	}
//	@PutMapping("/update/{accountHolder}")
//	public ResponseEntity<Account> 	update(@PathVariable String accountHolder,@RequestBody Account account){
//		Account acc = service.update((String) accountHolder,account);
//		return new ResponseEntity<Account>(account,HttpStatus.CREATED);
//	}
	


}
