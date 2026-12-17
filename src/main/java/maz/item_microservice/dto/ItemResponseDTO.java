package maz.item_microservice.dto;

public record ItemResponseDTO(
        Long itemId,
        String itemName,
        String description
) {
}
