package maz.item_microservice.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateItemRequestDTO( //no itemId cz it comes from the URL(path variable) not req body
                                    @NotBlank(message = "item name is required")
                                    String itemName,

                                    @NotBlank(message = "item description is required")
                                    String description
) {
}
