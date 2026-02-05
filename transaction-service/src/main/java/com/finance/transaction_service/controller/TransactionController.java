package com.finance.transaction_service.controller;

import com.finance.transaction_service.dto.TransactionRequest;
import com.finance.transaction_service.model.Transaction;
import com.finance.transaction_service.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createTransaction(@RequestBody TransactionRequest transactionRequest){
        transactionService.createTransaction(transactionRequest);
        return "Created successfully";
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Transaction getTransaction(@PathVariable long id){
        return transactionService.getTransaction(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<Transaction> getAllTransaction(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String start,
            @RequestParam(required = false) String end,
            @RequestParam(required = false) List<String> categories
            ){
        return transactionService.filterTransaction(page, size, start, end, categories);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public String updateTransaction(@PathVariable long id, @RequestBody TransactionRequest transactionRequest){
        transactionService.updateTransaction(transactionRequest, id);
        return "Transaction updated successfully";
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public String deleteTransaction(@PathVariable long id){
        transactionService.deleteTransaction(id);
        return "Transaction deleted successfully";
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAll(){
        transactionService.deleteAll();
    }
}
