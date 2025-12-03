package MuhammadMarshalOmarFarras_68058_UAS_OOP_ALEN;

public abstract class Marshal_Item_ALEN implements Marshal_Printable_ALEN, Marshal_Discountable_ALEN {
    private Integer id;
    private String name;
    private Double price;
    private Integer stock;
    private String category;
    
    
    public void setId(Integer id) { this.id = id; }
    public Integer getId() { return id; }
    
    
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    
    
    public void setPrice(Double price) { this.price = price; }
    public Double getPrice() { return price; }
    
    
    public void setStock(Integer stock) { this.stock = stock; }
    public Integer getStock() { return stock; }
    
    
    public void setCategory(String category) { this.category = category; }
    public String getCategory() { return category; }
    
    
    public void addToStock(Integer qty) { this.stock += qty; }
    public void minusStock(Integer qty) { this.stock -= qty; }
    
    
    @Override
    public double countDiscount(Integer quantity) { return 0; }
    
    
    @Override
    public abstract String printDetails();
    }
