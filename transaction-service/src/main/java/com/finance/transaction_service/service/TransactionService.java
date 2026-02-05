package com.finance.transaction_service.service;

import com.finance.transaction_service.config.RabbitConfig;
import com.finance.transaction_service.dto.TransactionRequest;
import com.finance.transaction_service.dto.WalletUpdateEvent;
import com.finance.transaction_service.model.Transaction;
import com.finance.transaction_service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.cglib.core.Local;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final RabbitTemplate rabbitTemplate;
    public void createTransaction(TransactionRequest transactionRequest){
         Transaction transaction = Transaction.builder()
                .amount(transactionRequest.getAmount())
                .description(transactionRequest.getDescription())
                .date(LocalDateTime.now())
                .build();
        transactionRepository.save(transaction);
        WalletUpdateEvent event = new WalletUpdateEvent(1L, transactionRequest.getAmount());
        rabbitTemplate.convertAndSend(RabbitConfig.QUEUE_NAME, event);
        System.out.println("Transaction Saved" + transaction.getId());
    }

    public Transaction getTransaction(long id){
        return transactionRepository.findById(id).orElseThrow(() -> new RuntimeException("Error"));
    }

    public Page<Transaction> filterTransaction(int page, int size, String startDate, String endDate, List<String> categories){
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());
        LocalDateTime end = (endDate!=null) ? LocalDateTime.parse(endDate) : LocalDateTime.now();
        LocalDateTime start = (startDate!=null) ? LocalDateTime.parse(startDate) : end.minusDays(30);
        if(categories!=null && !categories.isEmpty()){
            return transactionRepository.findByDateBetweenCategoryIn(start, end, pageable, categories);
        }
        else{
            return transactionRepository.findByDateBetween(start, end, pageable);
        }
    }

    public void updateTransaction(TransactionRequest transactionRequest, long id){
        Transaction existingTransaction = transactionRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Transaction not found"));

        existingTransaction.setAmount(transactionRequest.getAmount());
        existingTransaction.setDescription(transactionRequest.getDescription());

        transactionRepository.save(existingTransaction);
    }

    public void deleteTransaction(long id){
        transactionRepository.deleteById(id);
    }

    public void deleteAll(){
        transactionRepository.deleteAll();
    }
}
