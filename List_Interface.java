import java.util.ArrayList;
import java.util.List;

public class List_Interface {
    public static void main(String[] args) {
        List<Integer>list=new ArrayList<>();
        list.add(5);
        list.add(10);
        list.add(15);
        for (Integer i : list) {
            System.out.println(i);
        }
            
    }
}
