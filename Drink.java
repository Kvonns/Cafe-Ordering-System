public class Drink extends MenuItem {
    public static final double LARGE_EXTRA = 0.75;

    private String size;
    Drink(String name, double price, String size){
        super(name, price);
        if(size.equals("S") || size.equals("M") || size.equals("L")){
            this.size = size;
        }else{
            this.size = "M";
        }

    }
    Drink(String name, double price){
        this(name, price , "M");
    }
    @Override
    public double finalPrice(){
        if(size.equals("L")){
            return super.finalPrice() + LARGE_EXTRA;
        }else {
            return super.finalPrice();
        }
    }
    @Override
    public String toString(){
        return super.toString() + "("+ size +")";
    }

    public String getSize() {
        return size;
    }
}
