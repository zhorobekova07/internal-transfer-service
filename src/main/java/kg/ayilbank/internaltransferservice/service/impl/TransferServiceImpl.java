package kg.ayilbank.internaltransferservice.service.impl;

import kg.ayilbank.internaltransferservice.dto.TransferRequestDTO;
import kg.ayilbank.internaltransferservice.dto.TransferResponseDTO;
import kg.ayilbank.internaltransferservice.entity.Account;
import kg.ayilbank.internaltransferservice.entity.Transfer;
import kg.ayilbank.internaltransferservice.enums.TransferStatus;
import kg.ayilbank.internaltransferservice.exception.AccountNotFoundException;
import kg.ayilbank.internaltransferservice.exception.IllegalTransferException;
import kg.ayilbank.internaltransferservice.exception.InsufficientBalanceException;
import kg.ayilbank.internaltransferservice.repository.AccountRepository;
import kg.ayilbank.internaltransferservice.repository.TransferRepository;
import kg.ayilbank.internaltransferservice.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;
    private static final Logger log = LoggerFactory.getLogger(TransferServiceImpl.class);

    @Override
    @Transactional
    public TransferResponseDTO transfer(TransferRequestDTO request) {

        log.info("Начинается перевод с {} на {} сумма {}",
                request.getFromAccount(),
                request.getToAccount(),
                request.getAmount());

        Transfer transfer = new Transfer();
        transfer.setFromAccount(request.getFromAccount());
        transfer.setToAccount(request.getToAccount());
        transfer.setAmount(request.getAmount());
        transfer.setCreatedAt(LocalDateTime.now());

        try {

            Account from = accountRepository.findByAccountNumber(request.getFromAccount())
                    .orElseThrow(() -> new AccountNotFoundException("Счет отправителя не найден"));

            Account to = accountRepository.findByAccountNumber(request.getToAccount())
                    .orElseThrow(() -> new AccountNotFoundException("Счет получателя не найден"));

            if (from.getAccountNumber().equals(to.getAccountNumber())) {
                throw new IllegalTransferException("Нельзя перевести на тот же счет");
            }

            if (from.getStatus().name().equals("BLOCKED") ||
                    to.getStatus().name().equals("BLOCKED")) {
                throw new IllegalTransferException("Один из счетов заблокирован");
            }

            if (from.getBalance().compareTo(request.getAmount()) < 0) {
                throw new InsufficientBalanceException("Недостаточно средств на счете");
            }

            from.setBalance(from.getBalance().subtract(request.getAmount()));
            to.setBalance(to.getBalance().add(request.getAmount()));

            accountRepository.save(from);
            accountRepository.save(to);

            transfer.setStatus(TransferStatus.SUCCESS);
            transferRepository.save(transfer);

            log.info("Перевод УСПЕШНО выполнен с {} на {} сумма {}",
                    request.getFromAccount(),
                    request.getToAccount(),
                    request.getAmount());

            return new TransferResponseDTO("SUCCESS", "Перевод успешно выполнен");

        } catch (RuntimeException e) {

            transfer.setStatus(TransferStatus.FAILED);
            transferRepository.save(transfer);

            log.error("Перевод НЕ ВЫПОЛНЕН с {} на {}: {}",
                    request.getFromAccount(),
                    request.getToAccount(),
                    e.getMessage());

            return new TransferResponseDTO("FAILED", e.getMessage());
        }
    }
}