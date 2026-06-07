package Exercise5;

import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args) {
        int a;
        int b;
        int c;
        int d;

        int tuso ;
        int mauso;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhập tử số của phân số 1 :");
        a = scanner.nextInt();
        System.out.println("Nhập mẫu số của phân số 1 :");
        b = scanner.nextInt();
        System.out.println("Nhập tử số của phân số 2 :");
        c = scanner.nextInt();
        System.out.println("Nhập mẫu số của phân số 2 :");
        d = scanner.nextInt();

        tuso = (a*d) + (b*c);
        mauso = b*d;

        System.out.printf("Phân số 1 %d/%d , Phân số 2 %d/%d%n",a,b,c,d);
        System.out.printf("Tổng 2 phân số là  %d/%d%n",tuso,mauso);
        scanner.close();
    }
}
