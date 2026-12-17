package maz.item_microservice;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import maz.item_microservice.dto.ItemResponseDTO;
import maz.item_microservice.dto.CreateItemRequestDTO;
import maz.item_microservice.dto.UpdateItemRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/item")
@RequiredArgsConstructor
public class ItemController {
    private final ItemService itemService;

    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> getItemById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.getItemById(id));
    }

    @PostMapping
    public ResponseEntity<ItemResponseDTO> insertNewItem(
            @Valid
            @RequestBody CreateItemRequestDTO reqDTO) {
        ItemResponseDTO response = itemService.insertNewItem(reqDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> updateItem(
            @PathVariable Long id,
            @Valid
            @RequestBody UpdateItemRequestDTO requestDTO) {
        return ResponseEntity.ok(itemService.updateItem(id, requestDTO));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        itemService.deleteItemById(id);
        return ResponseEntity.noContent()
                .build();
    }
}
