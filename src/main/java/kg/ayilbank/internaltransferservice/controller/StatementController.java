package kg.ayilbank.internaltransferservice.controller;

import kg.ayilbank.internaltransferservice.dto.AccountStatementDTO;
import kg.ayilbank.internaltransferservice.service.StatementService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class StatementController {

    public final StatementService statementService;

    @GetMapping("/{accountNumber}/statement")
    public Page<AccountStatementDTO> getStatement(
            @PathVariable String accountNumber,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size

    ) {
        return statementService.getAccountStatement(accountNumber, from, to, page, size);
    }
}
