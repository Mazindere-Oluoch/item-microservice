package maz.item_microservice.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateItemRequestDTO( //no id during new item creation
        @NotBlank(message = "item name is required")
        String itemName,

        @NotBlank(message = "item description is required")
        String description
) {
}
