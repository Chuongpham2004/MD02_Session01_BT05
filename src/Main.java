import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap can nang: ");
        double canNang = scanner.nextDouble();
        System.out.print("Nhap chieu cao: ");

        double chieuCao = scanner.nextDouble();
        double chiSoBMI = canNang / (chieuCao * chieuCao);
        System.out.printf("Chi so BMI la: %.2f", chiSoBMI);
        scanner.close();
    }
}