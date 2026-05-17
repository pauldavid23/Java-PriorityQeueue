import java.util.*;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Integer> i = new PriorityQueue<>();
        i.add(4);
        i.add(5);
        i.add(3);
        i.add(2);
        i.add(10);
        i.add(30);
        i.forEach((x) -> System.out.println(x));
    }
}