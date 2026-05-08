package com.school.schoolproject.mapper;

import com.school.schoolproject.dto.base.PaymentDto;
import com.school.schoolproject.model.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel ="cdi")
public interface PaymentMapper {
    @Mapping(source = "student.id",target = "studentId")
    PaymentDto PaymentToDto(Payment payment);
    @Mapping(target = "student",ignore = true)
    Payment PaymentToEntity(PaymentDto paymentDto);
}
