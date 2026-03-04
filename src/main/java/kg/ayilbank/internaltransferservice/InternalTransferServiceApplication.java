package kg.ayilbank.internaltransferservice;

import kg.ayilbank.internaltransferservice.entity.Account;
import kg.ayilbank.internaltransferservice.enums.AccountStatus;
import kg.ayilbank.internaltransferservice.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@SpringBootApplication
public class InternalTransferServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InternalTransferServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner initAccounts(AccountRepository accountRepository) {
		return args -> {
			if (accountRepository.count() == 0) {
				accountRepository.save(Account.builder()
						.accountNumber("123456")
						.balance(new BigDecimal("1000.00"))
						.status(AccountStatus.ACTIVE)
						.createdAt(LocalDateTime.now())
						.build());

				accountRepository.save(Account.builder()
						.accountNumber("654321")
						.balance(new BigDecimal("500.00"))
						.status(AccountStatus.ACTIVE)
						.createdAt(LocalDateTime.now())
						.build());
			}
		};
	}
}
