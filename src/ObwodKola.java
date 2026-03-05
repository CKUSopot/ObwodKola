import java.util.Scanner;
/**
 * Program do obliczania obwodu koła
 * ze wzoru promiń * 2 * Pi
 */
public class ObwodKola {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Podaj promiń koła: ");
        double promin = scan.nextFloat();
        double obwod = promin * 2 * Math.PI;
        System.out.printf("Koło o promieniu %.2f ma obwód %.2f", promin, obwod);
//        Math.pow()
    }
}