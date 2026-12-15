package maz.item_microservice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import maz.item_microservice.dto.ItemDTO;
import maz.item_microservice.exceptions.ConflictException;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemService {
    private final ItemRepository itemRepository;

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Optional<Item> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    @Transactional
    public ItemDTO insertNewItem(ItemDTO itemDto) {
        String itemName = itemDto.itemName().trim();
        if (itemRepository.existsByItemNameIgnoreCase(itemName)) {
            throw new ConflictException("item '" + itemName + "' already exists");
        }

        Item item = toEntity(itemDto);
        Item savedItem = itemRepository.save(item);
        log.info("item saved of id: {}", savedItem.getItemId());
        return toDTO(savedItem);
    }

    //convert  request itemDTO to item entity for saving
    private Item toEntity(ItemDTO dto) {
        Item item = new Item();
        item.setItemName(dto.itemName().trim());
        item.setDescription(dto.description().trim());
        return item;
    }

    //converting Item entity to a response DTO
    private ItemDTO toDTO(Item item) {
        return new ItemDTO(item.getItemId(),
                item.getItemName(),
                item.getDescription());
    }

    public Item updateItem(Item updatedItem) {
        //record to be updated has to exist first
        Item item = itemRepository.findById(updatedItem.getItemId()).orElseThrow(
                () -> new RuntimeException("Item not found"));
        BeanUtils.copyProperties(updatedItem, item);


        return itemRepository.save(item);
    }


    public void deleteItemById(Long id) {
        itemRepository.deleteById(id);

    }
}
