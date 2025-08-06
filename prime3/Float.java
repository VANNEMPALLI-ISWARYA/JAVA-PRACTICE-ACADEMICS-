import java.util.Scanner;

public class Float {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter the values:");
        int max = 0;
        {
            for (int i = 0; i < n; i++) {
                if (arr[i] > max)
                    System.out.println(max);
            }
        }
    }
}