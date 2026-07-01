import java.util.Scanner;
public class HienThiSoNguyenTo {
    public static void main(String[] args) {
        int numbers;
        int count = 0;
        int N = 2;
        Scanner input = new Scanner(System.in);
        System.out.print("Nhập số lượng số nguyên tố muốn in: ");
        numbers = input.nextInt();
        while (count < numbers) {
            boolean isPrime = true;
            for (int i=2; i<N; i++) {
                if (N % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(N);
                count++;
            }
            N++;
        }
    }
}