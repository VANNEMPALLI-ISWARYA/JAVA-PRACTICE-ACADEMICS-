// Online Java Compiler
public class Pro {
    public static String digitword(int n) {
        switch (n) {
            case 0: return "zero";
            case 1: return "one";
            case 2: return "two";
            case 3: return "three";
            case 4: return "four";
            case 5: return "five";
            case 6: return "six";
            case 7: return "seven";
            case 8: return "eight";
            case 9: return "nine";
            default: return "";
        }
    }
    public static int number(int n){
        int zero;
        if(n==0){
            return"zero";
        }
        if(n<10){
            return digitword(n);
        }
        return number(n/10)+" "+number(n%10);
    }
    public static void main(String[] args){
        System.out.println(number(200500));
    }
}