package org.example.session08.bai03.dto;

import jakarta.validation.constraints.NotNull;
import org.example.session08.bai03.validator.MultipleOfTenThousand;

public class WithdrawDto {

    @NotNull(message = "Số tiền không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}