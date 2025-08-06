import util.java.Scanner;

public class Addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the numbers:");
        int n = sc.nextInt();
        int even sum=0;
        int odd sum=0;
        while(n!=0)
        {
            int rem=n%10;
            if(rem%2==0)
                even sum+=rem;
                else
                odd sum+=rem;
                n/=10;
        }
        System.out.println(even sum+" "+ oddsum);
    }
}