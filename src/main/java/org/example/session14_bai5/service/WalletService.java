package org.example.session14_bai5.service;

import org.example.session14_bai5.model.Wallet;
import org.example.session14_bai5.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional
    public String deposit(double amount) {
        if (amount <= 0) {
            return "Số tiền nạp phải lớn hơn 0";
        }

        Wallet wallet = walletRepository.findById(1L).orElse(null);
        if (wallet == null) {
            return "Không tìm thấy ví khách hàng";
        }

        wallet.setBalance(wallet.getBalance() + amount);
        walletRepository.save(wallet);

        return "Nạp tiền thành công. Số dư mới: " + wallet.getBalance();
    }

    public void showWallet() {
        Wallet wallet = walletRepository.findById(1L).orElse(null);
        if (wallet == null) {
            System.out.println("Không tìm thấy ví khách hàng");
            return;
        }

        System.out.println("Số dư ví hiện tại: " + wallet.getBalance());
    }
}