package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist= new SinglyLinkedList<String>();
        slist.addFirst("a");
        slist.addFirst("b");
        slist.addLast("m");
        slist.addLast("z");
        slist.removeFirst();
        System.out.println(slist.getFirst());
        slist.display();
    }}



