import java.util.Scanner;

public class ProfitOrLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Selling price: ");
        int sellingPrice = sc.nextInt();
        System.out.print("Cost price: ");
        int costPrice = sc.nextInt();
        if (sellingPrice > costPrice) System.out.println("Profit: " + (sellingPrice - costPrice));
        else if (sellingPrice < costPrice) System.out.println("Loss: " + (costPrice - sellingPrice));
        else System.out.println("No profit, no loss");
        sc.close();
    }
}
