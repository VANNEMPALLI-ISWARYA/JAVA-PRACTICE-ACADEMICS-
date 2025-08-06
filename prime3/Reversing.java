import java.util.Scanner;

public class Reversing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size = sc.nextInt();
        int[] brr = new int[size];
        for (int i = 0; i < size; i++) {
            brr[i] = sc.nextInt();
        }
    }System.out.println("reversing");for(int i=size-1;i>=0;i--)
    {
        System.out.println(brr[i] + " ");
    }

}
