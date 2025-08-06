import java.util.Scanner;

public class Bucket {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int w=sc.nextInt();
        int x=sc.nextInt();
        int y=sc.nextInt();
        int z=sc.nextInt();
        int total=y*z;
        int extact total=total+w;
        if(extact total>x)
        {
            System.out.println("overflow");
        }
        elseif(extact total<x){
            System.out.println("underflow");
        }
        else{
            System.out.println("filled");
        }
    }

}