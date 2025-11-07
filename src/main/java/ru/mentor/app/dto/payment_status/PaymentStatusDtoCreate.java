package ru.mentor.app.dto.payment_status;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentStatusDtoCreate {

    private Integer userId;

    private Boolean status;

    private Double timeBalance;
}
