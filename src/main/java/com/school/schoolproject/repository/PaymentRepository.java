package com.school.schoolproject.repository;



import com.school.schoolproject.model.entity.Payment;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PaymentRepository {
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public Payment save(Payment payment) {
        if (payment == null) {
            em.persist(payment);
            return payment;
        } else {
            return em.merge(payment);
        }
    }
//    public Payment update(Long paymentId, Payment payment) {
//        Payment paymentToUpdate = em.find(Payment.class, paymentId);
//        if (paymentToUpdate != null) {
//            em.merge(payment);
//            return payment;
//        }else throw new EntityNotFoundException("Payment not found");
//    }

    public void deleteById(Long id) {
        Payment payment = em.find(Payment.class, id);
        if (payment != null) {
            em.remove(payment);
        }
    }

    public Optional<Payment> findByPaymentId(Long paymentId) {
        TypedQuery<Payment> query = em.createNamedQuery(Payment.FIND_BY_ID, Payment.class);
        query.setParameter("paymentId", paymentId);
        List<Payment> paymentIds = query.getResultList();
        return Optional.ofNullable(paymentIds.get(0));
    }

    public List<Payment> findAllPayments() {
        TypedQuery<Payment> query = em.createNamedQuery(Payment.FIND_ALL, Payment.class);
        return query.getResultList();
    }

    public Optional<Payment> findByReceiptNumber(String receiptNumber) {
        TypedQuery<Payment> query = em.createNamedQuery(Payment.FIND_BY_RECEIPT_NUMBER, Payment.class);
        query.setParameter("receiptNumber", receiptNumber);
        List<Payment> paymentReceiptNumbers = query.getResultList();
        return Optional.ofNullable(paymentReceiptNumbers.get(0));
    }
}
