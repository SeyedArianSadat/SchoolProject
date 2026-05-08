package com.school.schoolproject.dto.base;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDto extends BaseDto {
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

    private Long studentId;
}
