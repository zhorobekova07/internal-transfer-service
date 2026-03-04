package kg.ayilbank.internaltransferservice.repository;

import kg.ayilbank.internaltransferservice.entity.Transfer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface TransferRepository  extends JpaRepository<Transfer,Long> {

    @Query("""
           SELECT t FROM Transfer t 
           WHERE t.fromAccount = :accountNumber OR t.toAccount = :accountNumber
           AND t.createdAt BETWEEN :from AND :to
           ORDER BY t.createdAt DESC
           """)
    Page<Transfer> findByAccountAndDateRange(String accountNumber, LocalDateTime from, LocalDateTime to, Pageable pageable);
}
