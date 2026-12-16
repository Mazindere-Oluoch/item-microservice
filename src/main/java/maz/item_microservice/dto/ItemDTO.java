package maz.item_microservice.dto;

import jakarta.validation.constraints.NotBlank;

public record ItemDTO(
        Long itemId,

        @NotBlank(message = "item name is required")
        String itemName,

        @NotBlank(message = "item description is required")
        String description
) {
}
