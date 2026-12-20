public class Order {
    private String customer;
    private int maxItems;
    private int count;
    private double total;
    private String lines = "";

    Order(String customer, int maxItems){
        this.customer = customer;
        this.maxItems = maxItems;

    }
    public boolean addItem(MenuItem item){
        if (item == null || count == maxItems){
            return false;
        }else{
            count++;
            total += item.finalPrice();
            lines += " " + item + "\n";
            return true;
        }


    }
    public int addItem(MenuItem item, int quantity){
        int times =0 ;
        for(int i = 0; i < quantity; i++){
            if(addItem(item)){
                times++;
            }
        }
        return times;
    }

    public String receipt(){
        return "Order for " + customer + "\n" + lines + "Total: " + String.format("$%.2f", total);
    }

    public int getCount() {
        return count;
    }

    public double getTotal() {
        return total;
    }
}
