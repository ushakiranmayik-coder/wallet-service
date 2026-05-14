package com.assessment.wallet_service.controller;



import com.assessment.wallet_service.dto.WalletRequest;
import com.assessment.wallet_service.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet")
    public ResponseEntity<?> updateWallet(
            @Valid @RequestBody WalletRequest request
    ) {

        BigDecimal updatedBalance =
                walletService.updateBalance(request);

        return ResponseEntity.ok(
                Map.of(
                        "balance", updatedBalance
                )
        );
    }

    @GetMapping("/wallets/{walletId}")
    public ResponseEntity<?> getBalance(
            @PathVariable UUID walletId
    ) {

        BigDecimal balance =
                walletService.getBalance(walletId);

        return ResponseEntity.ok(
                Map.of(
                        "balance", balance
                )
        );
    }
}