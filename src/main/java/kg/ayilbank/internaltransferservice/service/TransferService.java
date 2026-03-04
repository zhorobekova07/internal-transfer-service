package kg.ayilbank.internaltransferservice.service;

import kg.ayilbank.internaltransferservice.dto.TransferRequestDTO;
import kg.ayilbank.internaltransferservice.dto.TransferResponseDTO;


public interface TransferService {
    TransferResponseDTO transfer(TransferRequestDTO requestDTO);
}
