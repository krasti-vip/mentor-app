package ru.mentor.app.dto.payment_status;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentStatusDto {

    private Integer id;

    private Integer userId;

    private Boolean status;

    private Double timeBalance;
}
