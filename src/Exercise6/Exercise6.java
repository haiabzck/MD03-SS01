package Exercise6;

import java.util.Scanner;

public class Exercise6 {
    public static void main(String[] args) {
        float width;
        float height;

        float area;
        float circumference;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhập chiều dài của hình chữ nhật : ");
        width = scanner.nextFloat();
        System.out.println("Nhập chiều rộng của hình chữ nhật : ");
        height = scanner.nextFloat();

        area = width * height ;
        circumference = 2 * (width + height) ;

        System.out.println("diện tích hình chữ nhật có chiều dài " + width + " và chiều rộng "+ height +" là :" + area);
        System.out.println("chu vi hình chữ nhật có chiều dài " + width + " và chiều rộng "+ height +" là :" + circumference);

        scanner.close();
    }
}
