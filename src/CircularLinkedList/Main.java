package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<>(Integer);
        clist.addFirst(1);
        clist.addFirst(3);
        clist.addFirst(2);
        clist.addFirst(5);
        clist.addLast(5);
        clist.addLast(9);
        clist.addLast(8);
        clist.removeFirst();
        clist.removeFirst();
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());
        clist.display();
        clist.rotate();
        clist.display();



    }
}
