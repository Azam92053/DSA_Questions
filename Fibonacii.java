import java.util.Scanner;

public class Fibonacii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fib(n);
        sc.close();
    }

    public static int fib(int n) {
        if (n == 0) {
           
            return 0;
        }
        if (n == 1) {
            
            return 1;
        }
        fib(n - 1);
        int result = fib(n - 1) + fib(n - 2);
        System.out.print(result + " ");
        return result;
    }

}
