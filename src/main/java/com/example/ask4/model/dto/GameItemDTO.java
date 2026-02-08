package com.example.ask4.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameItemDTO {
    private Long id;
    private String name;
    private String type;
    private int rarity;
    private double damage;
    private boolean isEnchanted;
}