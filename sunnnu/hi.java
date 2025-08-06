import java.util.*;

public class hi {
  public static void main(String[] args) {
    LinkedList<Integer> cars = new LinkedList<Integer>();
    cars.addFirst(11);
    cars.addFirst(22);
    cars.addFirst(33);

    System.out.println(cars);
    cars.addAll(3, cars);
    System.out.println(cars);

  }
}