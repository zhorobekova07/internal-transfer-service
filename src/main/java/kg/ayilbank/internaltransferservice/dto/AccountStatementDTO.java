package kg.ayilbank.internaltransferservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class AccountStatementDTO {

    private LocalDateTime date;

    private String type;

    private BigDecimal amount;

    private BigDecimal balanceAfter;
}
