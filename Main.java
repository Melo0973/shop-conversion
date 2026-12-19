public class Main {
    public static void main(String[] args) {
        int price = 2000;
        double vat = price * Shop.vatRate;
        System.out.println("Price: " + price);
        System.out.println("VAT (double): " + vat);
        int roundedVat = (int) Math.round(vat);
        System.out.println("Rounded VAT (int): " + roundedVat);
        System.out.println("Total: " + (price + roundedVat));
    }
}
