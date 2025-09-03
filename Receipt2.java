import java.util.Scanner;

public class Receipt2{
    public static void main(String[] args){
        Scanner SC = new Scanner(System.in);

        System.out.print("product #1 = ");
        String productName1 = SC.nextLine();
        System.out.print("quantity #1 = ");
        Double quantity1 = SC.nextDouble();
        System.out.print("product Price #1 = ");
        double productPrice1 = SC.nextDouble();
        SC.nextLine();

        System.out.print("product #2 = ");
        String productName2 = SC.nextLine();
        System.out.print("quantity #2 = ");
        Double quantity2 = SC.nextDouble();
        System.out.print("product Price #2 = ");
        double productPrice2 = SC.nextDouble();
        SC.nextLine();

        System.out.print("product #3 = ");
        String productName3 = SC.nextLine();
        System.out.print("quantity #3 = ");
        Double quantity3 = SC.nextDouble();
        System.out.print("product Price #3 = ");
        double productPrice3 = SC.nextDouble();
        SC.nextLine();

        System.out.print("customer Paid = ");
        double customerPaid = SC.nextDouble();
        double total1 = quantity1 * productPrice1;
        double total2 = quantity2 * productPrice2;
        double total3 = quantity3 * productPrice3;
        double total = total1 + total2 + total3;
        double vat = total*0.07;
        double net = total+vat;
        double change = customerPaid-net;

        System.out.println(productName1+" : "+productPrice1+" x "+quantity1+" baht");
        System.out.println(productName2+" : "+productPrice2+" x "+quantity2+" baht");
        System.out.println(productName3+" : "+productPrice3+" x "+quantity3+" baht");
        System.out.println("Total price before tax : "+total+" baht");
        System.out.println("VAT : "+vat+" baht");
        System.out.println("Net price : "+net+" baht");
        System.out.println("Total paid : "+customerPaid+" baht");
        System.out.println("Change : "+change+" baht");
    
    }
}