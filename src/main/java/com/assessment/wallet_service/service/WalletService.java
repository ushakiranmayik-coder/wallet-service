package com.assessment.wallet_service.service;


import com.assessment.wallet_service.dto.OperationType;
import com.assessment.wallet_service.dto.WalletRequest;
import com.assessment.wallet_service.entity.Wallet;
import com.assessment.wallet_service.exception.InsufficientBalanceException;
import com.assessment.wallet_service.exception.WalletNotFoundException;
import com.assessment.wallet_service.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional
    public BigDecimal updateBalance(WalletRequest request) {

        Wallet wallet = walletRepository.findByIdForUpdate(request.walletId())
                .orElseThrow(() ->
                        new WalletNotFoundException("Wallet not found"));

        if (request.operationType() == OperationType.DEPOSIT) {

            wallet.setBalance(
                    wallet.getBalance().add(request.amount())
            );

        } else {

            if (wallet.getBalance().compareTo(request.amount()) < 0) {

                throw new InsufficientBalanceException(
                        "Insufficient funds"
                );
            }

            wallet.setBalance(
                    wallet.getBalance().subtract(request.amount())
            );
        }

        walletRepository.save(wallet);

        return wallet.getBalance();
    }
    public BigDecimal getBalance(UUID walletId) {

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() ->
                        new WalletNotFoundException("Wallet not found"));

        return wallet.getBalance();
    }
}
