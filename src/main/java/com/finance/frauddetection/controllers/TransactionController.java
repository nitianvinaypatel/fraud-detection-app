package com.finance.frauddetection.controllers;

import com.finance.frauddetection.model.Transaction;
import com.finance.frauddetection.services.FraudDetectionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    private  FraudDetectionService fraudDetectionService;

    public TransactionController(FraudDetectionService fraudDetectionService) {
        this.fraudDetectionService= fraudDetectionService;
    }

    @GetMapping()
    public List<Transaction> getAll(){
        return fraudDetectionService.getAllTransactions();
    }

    @GetMapping("/{id}")
    public Transaction getById(@PathVariable int id){
        return fraudDetectionService.getTransactionById(id);
    }

    @PostMapping()
    public Transaction saveTransaction(@RequestBody Transaction transaction){
        return fraudDetectionService.saveTransaction(transaction);
    }
    @PatchMapping()
    public void updateTransactionStatus(@RequestParam int id, @RequestParam String status){
        fraudDetectionService.updateTransactionStatus(id, status);
    }
}
