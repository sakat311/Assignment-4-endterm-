package com.example.ask4.service.impl;

import com.example.ask4.model.dto.GameItemDTO;
import com.example.ask4.model.entity.GameItem;
import com.example.ask4.repository.GameItemRepository;
import com.example.ask4.service.GameItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GameItemServiceImpl implements GameItemService {

    private final GameItemRepository repository;

    @Override
    public GameItemDTO create(GameItemDTO dto) {

        GameItem item = GameItem.builder()
                .name(dto.getName())
                .type(dto.getType())
                .rarity(dto.getRarity())
                .damage(dto.getDamage())
                .isEnchanted(dto.isEnchanted())
                .build();

        item = repository.save(item);
        return mapToDTO(item);
    }

    @Override
    public GameItemDTO getById(Long id) {
        GameItem item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found!"));
        return mapToDTO(item);
    }

    @Override
    public List<GameItemDTO> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    @Override
    public GameItemDTO update(Long id, GameItemDTO dto) {
        GameItem item = repository.findById(id).orElseThrow();
        item.setName(dto.getName());
        item.setType(dto.getType());
        item.setDamage(dto.getDamage());

        return mapToDTO(repository.save(item));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }


    private GameItemDTO mapToDTO(GameItem item) {
        return GameItemDTO.builder()
                .id(item.getId())
                .name(item.getName())
                .type(item.getType())
                .rarity(item.getRarity())
                .damage(item.getDamage())
                .isEnchanted(item.isEnchanted())
                .build();
    }
}