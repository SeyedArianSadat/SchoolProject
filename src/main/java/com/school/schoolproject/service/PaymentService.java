package com.school.schoolproject.service;

import com.school.schoolproject.dto.base.PaymentDto;
import com.school.schoolproject.mapper.PaymentMapper;
import com.school.schoolproject.model.entity.Payment;
import com.school.schoolproject.repository.PaymentRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class PaymentService {
    @Inject
    PaymentRepository paymentRepository;
    @Inject
    PaymentMapper paymentMapper;

    @Transactional
    public Payment save(PaymentDto paymentDto) {
        log.info("saving payment", paymentDto);
        paymentRepository.save(paymentMapper.PaymentToEntity(paymentDto));
        log.info("saved payment", paymentDto);
        return paymentMapper.PaymentToEntity(paymentDto);
    }

//    @Transactional
//    public Payment update(Long paymentId, PaymentDto paymentDto) {
//        log.info("updating Payment", paymentDto);
//        Optional<Payment> payment = paymentRepository.findByPaymentId(paymentId);
//        if (payment.isPresent()) {
//            return paymentRepository.update(paymentId, paymentMapper.PaymentToEntity(paymentDto));
//        } else throw new EntityNotFoundException("Payment not found");
//    }

    public void deleteById(Long id) {
        log.info("deleting payment", id);
        paymentRepository.deleteById(id);
    }

    @Transactional
    public Optional<PaymentDto> findByPaymentId(Long paymentId) {
        log.info("finding payment", paymentId);
        return paymentRepository.findByPaymentId(paymentId).map(paymentMapper::PaymentToDto);
    }

    @Transactional
    public List<PaymentDto> findAllPayments() {
        log.info("finding all payments");
        return paymentRepository.findAllPayments()
                .stream()
                .map(paymentMapper::PaymentToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public Optional<PaymentDto> findByReceiptNumber(String receiptNumber) {
        log.info("finding payment", receiptNumber);
        return paymentRepository.findByReceiptNumber(receiptNumber).map(paymentMapper::PaymentToDto);
    }
}
