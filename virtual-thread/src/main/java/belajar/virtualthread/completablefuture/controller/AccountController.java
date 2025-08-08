package belajar.virtualthread.completablefuture.controller;


import belajar.virtualthread.completablefuture.dto.Information;
import belajar.virtualthread.completablefuture.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping
    public Information getInformationV1() {
        return accountService.getInformationV1();
    }
}
