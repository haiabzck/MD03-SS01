package Exercise3;

import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        double radius;
        double area;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập bán kính hình tròn :");
        radius = scanner.nextDouble();

        area = Math.PI * radius *radius;

        System.out.printf("Diện tích hình tròn có bán kinh %.2f là : %.2f",radius,area);

        scanner.close();
    }
}
