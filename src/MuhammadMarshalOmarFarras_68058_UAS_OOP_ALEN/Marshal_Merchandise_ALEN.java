package MuhammadMarshalOmarFarras_68058_UAS_OOP_ALEN;

public class Marshal_Merchandise_ALEN extends Marshal_Item_ALEN {
    private String type;
    
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    
    @Override
    public String printDetails() {
    return "[Merch] ID:" + getId() + " | " + getName() + " | Price:" + getPrice() + " | Stock:" + getStock() + " | Type:" + type;
    }
    }
