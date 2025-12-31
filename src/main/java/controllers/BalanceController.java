package com.jpmc.midascore.controllers;

import com.jpmc.midascore.component.DatabaseConduit;
import com.jpmc.midascore.entity.UserRecord;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BalanceController {

    private final DatabaseConduit databaseConduit;

    public BalanceController(DatabaseConduit databaseConduit) {
        this.databaseConduit = databaseConduit;
    }

    @GetMapping("/balance")
    public float getBalance() {
        UserRecord wilbur = databaseConduit
                .getUserRecordRepository()
                .findByName("wilbur")
                .orElseThrow();

        return wilbur.getBalance();
    }
}
