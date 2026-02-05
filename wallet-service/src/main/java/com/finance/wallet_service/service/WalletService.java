package com.finance.wallet_service.service;

import com.finance.wallet_service.model.Wallet;
import com.finance.wallet_service.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WalletService {
    private final WalletRepository walletRepository;

    public Wallet createWallet(Wallet wallet){
        return walletRepository.save(wallet);
    }

    public Wallet getWallet(long id){
        return walletRepository.findById(id).orElseThrow(() -> new RuntimeException("Wallet not found"));
    }
}
