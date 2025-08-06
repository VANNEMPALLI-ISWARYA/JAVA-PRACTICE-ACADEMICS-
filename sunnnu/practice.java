import java.util.*;

public class practice {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            arr.add(sc.next());
        }
        System.out.println(arr);
        int mid = arr.size() / 2;
        System.out.println("remove: " + arr.get(mid));
        arr.remove(mid);
        System.out.println("updated Cart: " + arr);

    }
}