package com.finance.wallet_service.listener;

import com.finance.wallet_service.dto.WalletUpdateEvent;
import com.finance.wallet_service.model.Wallet;
import com.finance.wallet_service.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WalletListener {
    private final WalletRepository walletRepository;
    private static final String QUEUE_NAME = "wallet-update-queue";

    @RabbitListener(queues = QUEUE_NAME)
    public void updateWallet(WalletUpdateEvent event){
        Wallet wallet = walletRepository.findById(event.getWalletId())
                .orElseThrow(()->new RuntimeException("Wallet not found"));

        wallet.setBalance(wallet.getBalance().subtract(event.getAmount()));
        walletRepository.save(wallet);
    }
}
