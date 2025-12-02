import java.util.Scanner;
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Nhap can nang (kg): ");
    double canNang = scanner.nextDouble();
    System.out.print("Nhap chieu cao (m): ");
    double chieuCao = scanner.nextDouble();
    double bmi = canNang / (chieuCao * chieuCao);
    System.out.printf("Chi so BMI = %.2f\n", bmi);
    scanner.close();
}
