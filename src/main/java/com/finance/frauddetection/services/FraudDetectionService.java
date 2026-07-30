package com.finance.frauddetection.services;

import com.finance.frauddetection.model.Customer;
import com.finance.frauddetection.model.Transaction;
import com.finance.frauddetection.repository.CustomerRepository;
import com.finance.frauddetection.repository.ITransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class FraudDetectionService {
    private ITransactionRepository transactionRepository;
    private CustomerRepository customerRepository;
    public FraudDetectionService(ITransactionRepository transactionRepository, CustomerRepository customerRepository) {
        this.transactionRepository = transactionRepository;
        this.customerRepository = customerRepository;
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(int id) {
        return transactionRepository.findById(id);
    }



    public Transaction saveTransaction(Transaction transaction) {
        int newGeneratedIdTxn = transactionRepository.save(transaction);
        transaction.setId(newGeneratedIdTxn);
        //FraudDetection

        List<String> reasons = new ArrayList<>();

        // Rule 1 -> High Amount Transaction
        // Rule 2 -> Odd Hours
        // Rule 3 -> Location Mismatch
        int riskScore = 0;
        if(transaction.getAmount().compareTo(new BigDecimal(10000)) > 0) {
            reasons.add("High Amount Transaction" + " (Amount: " + transaction.getAmount() + ")");
            riskScore+=40;
        }
        int hour = transaction.getTxnTimeStamp().getHour();
        if(hour >= 0 && hour <5) {
            reasons.add("Transaction at Odd Hours" + " (Hour: " + hour + ")");
            riskScore+=20;
        }
        Customer customer = customerRepository.getCustomerById(transaction.getCustomerId());
        if(customer != null && !customer.getRegisteredCountry().equalsIgnoreCase(transaction.getTxnCountry())) {
            reasons.add("Location Mismatch" + " (Customer Country: " + customer.getRegisteredCountry() + ", Transaction Country: " + transaction.getTxnCountry() + ")");
            riskScore+=30;
        }
        if(!reasons.isEmpty()){
            //update transaction  status as flagged
            transactionRepository.update(transaction.getId(), "FLAGGED");
        }else{
            transactionRepository.update(transaction.getId(), "SUCCESS");
        }
        return transaction;
    }

    public void updateTransactionStatus(int id, String status) {
        transactionRepository.update(id, status);
    }
}
