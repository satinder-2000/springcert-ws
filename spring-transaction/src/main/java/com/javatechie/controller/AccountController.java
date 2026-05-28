package com.javatechie.controller;

import com.javatechie.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    
    

    @PostMapping("/transfer")
    public String transfer(@RequestParam Integer from,
                           @RequestParam Integer to,
                           @RequestParam double amount) {
        accountService.transfer(from, to, amount);
        return "Transfer successful!";
    }
}
