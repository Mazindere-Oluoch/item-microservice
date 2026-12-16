package maz.item_microservice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import maz.item_microservice.dto.ItemDTO;
import maz.item_microservice.exceptions.ConflictException;
import maz.item_microservice.exceptions.ResourceNotFoundException;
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

    public List<ItemDTO> getAllItems() {
        return itemRepository.findAll() //retrieves from DB as list
                .stream()//allows processing of each item
                .map(this::toDTO) //converts each entity to DTO
                .toList();//collects the converted DTOs into a list
    } //todo learn deeply abt Stream API

    public ItemDTO getItemById(Long id) {
        Item item = itemRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException(
                        "Item not found of id: " + id
                ));
        return toDTO(item);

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


    @Transactional
    public void deleteItemById(Long id) {
        Item item = itemRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException(
                        "Item not found of id: " + id
                ));
        itemRepository.delete(item);

    }
}
