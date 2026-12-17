package maz.item_microservice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import maz.item_microservice.dto.ItemResponseDTO;
import maz.item_microservice.dto.CreateItemRequestDTO;
import maz.item_microservice.dto.UpdateItemRequestDTO;
import maz.item_microservice.exceptions.ConflictException;
import maz.item_microservice.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemService {
    private final ItemRepository itemRepository;

    public List<ItemResponseDTO> getAllItems() {
        return itemRepository.findAll() //retrieves from DB as list
                .stream()//allows processing of each item
                .map(this::toDTO) //converts each entity to DTO
                .toList();//collects the converted DTOs into a list
    } //todo learn deeply abt Stream API

    private Item getItemEntityById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Item not found with id: " + id
                ));
    }

    public ItemResponseDTO getItemById(Long id) {
        return toDTO(getItemEntityById(id));

    }

    @Transactional
    public ItemResponseDTO insertNewItem(CreateItemRequestDTO requestDTO) {
        String itemName = requestDTO.itemName().trim();
        if (itemRepository.existsByItemNameIgnoreCase(itemName)) {
            throw new ConflictException("item '" + itemName + "' already exists");
        }

        Item item = toEntity(requestDTO);
        Item savedItem = itemRepository.save(item);
        log.info("item saved of id: {}", savedItem.getItemId());
        return toDTO(savedItem);
    }

    //convert  request itemDTO to item entity for saving
    private Item toEntity(CreateItemRequestDTO dto) {
        Item item = new Item();
        item.setItemName(dto.itemName().trim());
        item.setDescription(dto.description().trim());
        return item;
    }

    // modify existing entity
    private void updateEntity(UpdateItemRequestDTO dto, Item item){
        item.setItemName(dto.itemName().trim());
        item.setDescription(dto.description().trim());
    }

    //converting Item entity to a response DTO
    private ItemResponseDTO toDTO(Item item) {
        return new ItemResponseDTO(item.getItemId(),
                item.getItemName(),
                item.getDescription());
    }

    @Transactional
    public ItemResponseDTO updateItem(Long id, UpdateItemRequestDTO requestDTO) {
        Item item = getItemEntityById(id); //check whether the record exists
        String itemName = requestDTO.itemName().trim();
        if (itemRepository.existsByItemNameIgnoreCaseAndItemIdNot(itemName, id)){
            throw new ConflictException("Item '" + itemName + "' already exists");
        }

        updateEntity(requestDTO, item);
        Item updatedItem = itemRepository.save(item);
        return toDTO(updatedItem);

    }


    @Transactional
    public void deleteItemById(Long id) {
        Item item = getItemEntityById(id);
        itemRepository.delete(item);

    }
}
