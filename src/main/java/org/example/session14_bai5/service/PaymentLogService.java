package org.example.session14_bai5.service;

import org.example.session14_bai5.model.PaymentLog;
import org.example.session14_bai5.repository.PaymentLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class PaymentLogService {

    private final PaymentLogRepository paymentLogRepository;

    public PaymentLogService(PaymentLogRepository paymentLogRepository) {
        this.paymentLogRepository = paymentLogRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveLog(String status, String message) {
        PaymentLog log = new PaymentLog();
        log.setStatus(status);
        log.setMessage(message);
        log.setCreatedAt(LocalDateTime.now());
        paymentLogRepository.save(log);
    }
}