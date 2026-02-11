import java.util.HashMap;
import java.util.Map;

public class Tabbed {
    public static void printTabbed(Map<String, Double> items){
        double total = 0.0;

        System.out.println("========================================");
        System.out.println(" STORE RECEIPT");
        System.out.println("========================================");
        System.out.printf("%-10s: $%s%n", "Item" , "price");
        System.out.println("----------------------------------------");



        for (Map.Entry<String, Double> entry : items.entrySet()){
            String item = entry.getKey();
            double price = entry.getValue();
            System.out.printf("%-10s: $%.2f%n", item, price);
            total += price;
        }

        System.out.println("----------------------------------------");
        System.out.printf(" Total:                         $%.2f%n", total);
        System.out.println("========================================");
    }
    public static void main( String[] args){

        Map<String, Double > items = new HashMap<>();
        items.put(" Apple" , 1.99);
        items.put(" Banana" , 0.50);
        items.put("Orange " , 0.88);

        printTabbed(items);

    }
}
