package MuhammadMarshalOmarFarras_68058_UAS_OOP_ALEN;

import java.time.LocalDate;
public class Marshal_Ticket_ALEN extends Marshal_Item_ALEN {
private LocalDate validUntil;


public LocalDate getValidUntil() { return validUntil; }
public void setValidUntil(LocalDate validUntil) { this.validUntil = validUntil; }


@Override
public double countDiscount(Integer quantity) {
if (quantity > 3) return getPrice() * quantity * 0.10;
return 0;
}


@Override
public String printDetails() {
return "[Ticket] ID:" + getId() + " | " + getName() + " | Price:" + getPrice() + " | Stock:" + getStock() + " | ValidUntil:" + validUntil;
}
}