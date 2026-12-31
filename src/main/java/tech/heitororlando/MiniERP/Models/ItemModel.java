package tech.heitororlando.MiniERP.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long itemId;

    @Column(name = "item_name",nullable = false)
    private String itemName;

    @Column(name = "item_description",nullable = false)
    private String itemDescription;

    @Column(name = "item_price",nullable = false)
    private Double itemPrice;

    @Column(name = "item_quantity",nullable = false)
    private Integer itemQuantity;

}
