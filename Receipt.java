import java.util.Scanner;

public class Receipt{
    public static void main(String[] args){
        Scanner SC = new Scanner(System.in);

        System.out.print("product #1 = ");
        String productName1 = SC.nextLine();
        System.out.print("product Price #1 = ");
        double productPrice1 = SC.nextDouble();
        SC.nextLine();

        System.out.print("product #2 = ");
        String productName2 = SC.nextLine();
        System.out.print("product Price #2 = ");
        double productPrice2 = SC.nextDouble();
        SC.nextLine();

        System.out.print("product #3 = ");
        String productName3 = SC.nextLine();
        System.out.print("product Price #3 = ");
        double productPrice3 = SC.nextDouble();
        SC.nextLine();

        System.out.print("customer Paid = ");
        double customerPaid = SC.nextDouble();
        double total = productPrice1 + productPrice2 + productPrice3;
        double vat = total*0.07;
        double net = total+vat;
        double change = customerPaid-net;
        System.out.println(productName1+" : "+productPrice1+" baht");
        System.out.println(productName2+" : "+productPrice2+" baht");
        System.out.println(productName3+" : "+productPrice3+" baht");
        System.out.println("Total price before tax : "+total+" baht");
        System.out.println("VAT : "+vat+" baht");
        System.out.println("Net price : "+net+" baht");
        System.out.println("Total paid : "+customerPaid+" baht");
        System.out.println("Change : "+change+" baht");
    
    }
}