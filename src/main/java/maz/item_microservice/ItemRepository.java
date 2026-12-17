package maz.item_microservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    boolean existsByItemNameIgnoreCase(String itemName);
    boolean existsByItemNameIgnoreCaseAndItemIdNot(String itemName, Long id);
}
