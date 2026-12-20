public class MenuItem {
    public static final double MIN_PRICE = 0.50;
    public static int itemCount;

    private String code;
    private String name;
    private double price;

    MenuItem(String name, double price){
        itemCount++;
        this.code = String.format("M%02d", itemCount);
        this.name = name;
        setPrice(price);
    }
    public void setPrice(double price){
        if(price < MIN_PRICE){
            this.price = MIN_PRICE;
        }else{
            this.price = price;
        }
    }
    public double finalPrice(){
        return price;
    }

    public static int getItemCount() {
        return itemCount;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString(){
        return String.format("%s %s $%.2f", code, name, finalPrice());
    }
}
