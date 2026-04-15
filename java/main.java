import java.util.*;

public class main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(40);
        int a = list.get(2);

        System.err.println(list);
        System.out.println(list.get(4));
        System.out.println(list.get(3));
        System.out.println(list.get(2));
        System.out.println(a);

    }
}