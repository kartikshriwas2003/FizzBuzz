package Object.FizzBuzz;
import java.util.Scanner;
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Method fb = new Method();
        System.out.print("Enter Number: ");
        int n = sc.nextInt();
        System.out.println();
        fb.fizzBuzz(n);
    }
}
