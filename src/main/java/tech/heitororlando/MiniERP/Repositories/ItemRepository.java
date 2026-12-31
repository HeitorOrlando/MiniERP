package tech.heitororlando.MiniERP.Repositories;

import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository {
    void getItensById(Long itemId);
    void getItensByName(String itemName);
    void updateItemQuantity(Long itemId, Integer itemQuantity);
    void deleteItemById(Long itemId);
    void updateItem(Long itemId, String itemName, String itemDescription, Double itemPrice, Integer itemQuantity);
    void createItem(String itemName, String itemDescription, Double itemPrice, Integer itemQuantity);
}
