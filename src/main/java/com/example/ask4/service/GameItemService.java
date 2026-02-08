package com.example.ask4.service;

import com.example.ask4.model.dto.GameItemDTO;
import java.util.List;

public interface GameItemService {
    GameItemDTO create(GameItemDTO dto);
    GameItemDTO getById(Long id);
    List<GameItemDTO> getAll();
    GameItemDTO update(Long id, GameItemDTO dto);
    void delete(Long id);
}