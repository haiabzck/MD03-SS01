package Exercise4;

public class Exercise4 {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        int sum = a + b;          // Tính tổng
        int difference = a - b;   // Tính hiệu
        int product = a * b;      // Tính tích
        int quotient = a / b;     // Tính thương
        int remainder = a % b;    // Tính phần dư

        System.out.printf("Giá trị a = %d và b =%d%n", a,b);
        System.out.printf("Tổng của a+b= %d%n", sum);
        System.out.printf("Hiệu của a-b= %d%n", difference);
        System.out.printf("Tích của a*b= %d%n", product);
        System.out.printf("Thương của a/b= %d%n", quotient);
        System.out.printf("Phần dư khi chia a cho b= %d%n", remainder);
    }
}
