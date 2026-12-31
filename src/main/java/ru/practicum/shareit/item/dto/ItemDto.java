package ru.practicum.shareit.item.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ItemDto {
    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    @Size(max = 2000)
    private String description;
    @NotNull
    private Boolean available;

}
