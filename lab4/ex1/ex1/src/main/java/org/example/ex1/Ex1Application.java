package org.example.ex1;

import org.example.ex1.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ex1Application implements CommandLineRunner {

    @Autowired
    private BankAccountService bankAccountService;
    public static void main(String[] args) {
        SpringApplication.run(Ex1Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        bankAccountService.addTenBankAccountsTransactional();
    }
}
