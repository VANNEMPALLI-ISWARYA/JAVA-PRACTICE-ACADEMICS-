import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size = sc.nextInt();
        int[] brr = new int[size];
        for (int i = 0; i < size; i++) {
            brr[i] = sc.nextInt();
        }
    }System.out.println("enter elements to count ");

    int x = sc.nextInt();

   int c=0;

    for(
    int i = 0;i<size;i++)
    {
        if (brr[i] == x) {
            c++;
        }
    }
}