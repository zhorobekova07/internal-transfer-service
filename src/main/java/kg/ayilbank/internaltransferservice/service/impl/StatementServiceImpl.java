package kg.ayilbank.internaltransferservice.service.impl;

import kg.ayilbank.internaltransferservice.dto.AccountStatementDTO;
import kg.ayilbank.internaltransferservice.entity.Transfer;
import kg.ayilbank.internaltransferservice.repository.TransferRepository;
import kg.ayilbank.internaltransferservice.service.StatementService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatementServiceImpl implements StatementService {

    private final TransferRepository transferRepository;
    private static final Logger log = LoggerFactory.getLogger(StatementServiceImpl.class);

    @Override
    public Page<AccountStatementDTO> getAccountStatement(String accountNumber, LocalDateTime from, LocalDateTime to, int page, int size) {

        log.info("Получение выписки по счету {} с {} по {}, страница={}, размер страницы={}",
                accountNumber, from, to, page, size);

        Page<Transfer> transfers = transferRepository.findByAccountAndDateRange(accountNumber, from, to, PageRequest.of(page, size));

        log.info("Найдено {} транзакций для счета {}",
                transfers.getTotalElements(),
                accountNumber);

        List<AccountStatementDTO> dtos = transfers.stream()
                .map(t -> {
                    String type = t.getFromAccount().equals(accountNumber) ? "TRANSFER_OUT" : "TRANSFER_IN";
                    BigDecimal balance = t.getFromAccount().equals(accountNumber)
                            ? t.getAmount().negate().add(t.getAmount()) : t.getAmount();
                    return new AccountStatementDTO(t.getCreatedAt(), type, t.getAmount(), balance);
                }).collect(Collectors.toList());
        return new PageImpl<>(dtos, transfers.getPageable(), transfers.getTotalPages());
    }
}
