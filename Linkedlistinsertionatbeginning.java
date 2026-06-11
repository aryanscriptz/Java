import java.util.LinkedList;
public class Linkedlistinsertionatbeginning {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(4);
        list.addFirst(5);
        System.out.println("List after insertion at the beginning: " + list);
    }
    
}
