package MuhammadMarshalOmarFarras_68058_UAS_OOP_ALEN;

import java.time.LocalDate;

public class Marshal_Invoice_ALEN {
private Marshal_Item_ALEN item;
private Integer quantity;
private Double totalAmount;
private LocalDate purchaseDate;


public Marshal_Invoice_ALEN(Marshal_Item_ALEN item, Integer quantity, Double totalAmount, LocalDate purchaseDate) {
this.item = item;
this.quantity = quantity;
this.totalAmount = totalAmount;
this.purchaseDate = purchaseDate;
}


public Marshal_Item_ALEN getItem() { return item; }
public Integer getQuantity() { return quantity; }
public Double getTotalAmount() { return totalAmount; }
public LocalDate getPurchaseDate() { return purchaseDate; }


public String printDetails() {
return "Invoice | Item:" + item.getName() + " | Qty:" + quantity + " | Total:" + totalAmount + " | Date:" + purchaseDate;
}
}
