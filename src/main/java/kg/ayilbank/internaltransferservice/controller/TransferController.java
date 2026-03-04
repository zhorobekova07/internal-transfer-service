package kg.ayilbank.internaltransferservice.controller;

import jakarta.validation.Valid;
import kg.ayilbank.internaltransferservice.dto.TransferRequestDTO;
import kg.ayilbank.internaltransferservice.dto.TransferResponseDTO;
import kg.ayilbank.internaltransferservice.service.impl.TransferServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferServiceImpl transferService;

    @PostMapping
    public ResponseEntity<TransferResponseDTO> transfer(@Valid @RequestBody TransferRequestDTO requestDTO) {
        TransferResponseDTO response = transferService.transfer(requestDTO);
        return ResponseEntity.ok(response);
    }
}
