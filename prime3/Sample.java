import java.util.Scanner;

public class Sample {
    public static void main(String[] args) {
        int[] array =  int[5];
        array[0] = 2;
        array[1] = 4;
        array[2] = 6;
        array[3] = 8;
        array[4] = 10;
        for (int i = 0; i < 10; i++) {
            System.out.println(i + " ->" + array[i]);
        }
    }
}