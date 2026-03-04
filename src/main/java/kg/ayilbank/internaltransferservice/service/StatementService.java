package kg.ayilbank.internaltransferservice.service;

import kg.ayilbank.internaltransferservice.dto.AccountStatementDTO;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface StatementService {
    Page<AccountStatementDTO> getAccountStatement(String accountNumber, LocalDateTime from, LocalDateTime to, int page, int size);
}
