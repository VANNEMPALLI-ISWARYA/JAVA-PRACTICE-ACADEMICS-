import java.util.Scanner;

public class Main {
    public static float add(float x, float y) {
        float z = x + y;
        return z;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter two values:");
        float a = sc.nextFloat();
        float b = sc.nextFloat();
        float res = add(a, b);
        System.out.println("msg from the main");

    }
}