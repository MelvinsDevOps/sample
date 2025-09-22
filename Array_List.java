import java.util.*;
public class Array_List {
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
        list.add(5);
        list.add(10);
        list.add(15);
        list.add(20);
        list.add(25);
        for (Integer integer : list) {
            System.out.println(integer);
        }
    }
}
