package com.example.PersonalFinanceTracker.Controller;

import com.example.PersonalFinanceTracker.Transaction;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

// JSON Example for adding a transaction:
//    {
//        "description": "Lunch",
//            "amount": 12.50,
//            "type": "expense"
//    }


    List<Transaction> transactions ;
    private int currentId = 1;
    public TransactionController() {
        transactions = new ArrayList<>();
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("income") ||
                        t.getType().equalsIgnoreCase("expense"))
                .collect(Collectors.toList());
    }


    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable int id) {
        return transactions.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Transaction addTransaction(@RequestBody Transaction transaction) {
        transaction.setId(currentId++);
        transactions.add(transaction);
        return transaction;
    }

    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable int id) {
        boolean removed = transactions.removeIf(t -> t.getId() == id);
        return removed ? "Transaction deleted" : "Transaction not found";
    }
}
