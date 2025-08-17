import java.util.Scanner;

public class Main {
    public static int findMax(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }

    public static int[] takeInput() {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[3];
        System.out.print("Enter first number: ");
        nums[0] = sc.nextInt();
        System.out.print("Enter second number: ");
        nums[1] = sc.nextInt();
        System.out.print("Enter third number: ");
        nums[2] = sc.nextInt();
        return nums;
    }

    public static void main(String[] args) {
        int[] numbers = takeInput();
        int max = findMax(numbers[0], numbers[1], numbers[2]);
        System.out.println("Maximum number is: " + max);
    }
}
