package MuhammadMarshalOmarFarras_68058_UAS_OOP_ALEN;

public class Marshal_Recording_ALEN extends Marshal_Item_ALEN {
    private Integer durationInMinutes;
    
    
    public Integer getDurationInMinutes() { return durationInMinutes; }
    public void setDurationInMinutes(Integer duration) { this.durationInMinutes = duration; }
    
    
    @Override
    public String printDetails() {
    return "[Recording] ID:" + getId() + " | " + getName() + " | Price:" + getPrice() + " | Stock:" + getStock() + " | Duration:" + durationInMinutes + " mins";
    }
    }