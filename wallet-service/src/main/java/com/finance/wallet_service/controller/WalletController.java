package com.finance.wallet_service.controller;

import com.finance.wallet_service.model.Wallet;
import com.finance.wallet_service.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallets")
@RequiredArgsConstructor
public class WalletController {
    private final WalletService walletService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Wallet createWallet(@RequestBody Wallet wallet){
        return walletService.createWallet(wallet);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Wallet getWallet(@PathVariable long id){
        return walletService.getWallet(id);
    }
}
