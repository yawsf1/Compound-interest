import java.util.Scanner;

public class Compound {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrer the principal: ");
        double P = scanner.nextDouble();

        System.out.print("Entrer the annual interest rate:(in %): ");
        double r = scanner.nextDouble();

        System.out.print("Entrer the amount of times the interest is compounded: ");
        int n = scanner.nextInt();

        System.out.print("Entrer the amount of times (in years) that the money is saved,invested or borrowed: ");
        double t = scanner.nextDouble();

        double per = r/100;

        double A = P*(Math.pow( (1+per/n), n*t ));

        System.out.printf("The final amount is: %.2f", A);
        scanner.close();
    }
}
