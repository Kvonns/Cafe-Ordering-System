public class Demo {
    public static void main(String[] args) {
        System.out.println("Items: " + MenuItem.getItemCount());
        MenuItem bread = new MenuItem("Num Pang", 2.50);
        MenuItem water = new MenuItem("Water", 0.20);
        Drink coffee = new Drink("Iced Coffee", 1.75, "L");
        Drink tea = new Drink("Green Tea", 1.50);
        Drink juice = new Drink("Mango Juice", 2.00, "XL");
        System.out.println(water);
        System.out.println(coffee);
        System.out.println(juice);
        MenuItem alias = bread;
        alias.setPrice(3.00);
        System.out.println(bread.getName() + " now costs " + bread.getPrice());
        Order order = new Order("Dara", 4);
        System.out.println(order.addItem(bread) + " " + order.addItem(coffee) + " " +
                order.addItem(null));
        System.out.println("Added: " + order.addItem(tea, 3));
        System.out.println(order.addItem(water));
        System.out.println(order.receipt());
        System.out.println("Items: " + MenuItem.getItemCount() + ", in order: " + order.getCount());
    }
}