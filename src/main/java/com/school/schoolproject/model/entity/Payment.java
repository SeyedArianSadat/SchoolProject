package com.school.schoolproject.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity(name = "paymentEntity")
@Table(name = "payments")
@NamedQueries({
        @NamedQuery(name = "Payment.findAll", query = "select p from paymentEntity p"),
        @NamedQuery(name = "Payment.findById", query = "select p from paymentEntity p where p.id= :paymentId"),
        @NamedQuery(name = "Payment.findByReceiptNumber", query = "select p from paymentEntity p where p.receiptNumber= :receiptNumber"),
        @NamedQuery(name = "Payment.findByStatus", query = "select p from paymentEntity p where p.isConfirmed= true")


})

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment extends Base {
    private static final String FIND_ALL = "Payment.findAll";
    private static final String FIND_BY_ID = "Payment.findById";
    private static final String FIND_BY_RECEIPTNUMBER = "Payment.findByReceiptNumber";
    private static final String FIND_BY_STATUS = "Payment.findByStatus";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long paymentId;

    @Column(name = "amount")
    @NotBlank
    private BigDecimal amount;

    @Column(name = "payment_date", nullable = false)
    private LocalDateTime paymentDateTime;

    @Column(name = "receipt_number", nullable = false, unique = true)
    private String receiptNumber;

    @Column(name = "isConfirmed")
    private Boolean isConfirmed;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
}
