import java.util.*;
class DoubleLinkedList
{
    public static void main(String args[])
    {
        LinkedList<Integer> val=new LinkedList<>();
        val.add(3);
        val.add(4);
        val.add(7);
        val.addFirst(8);
        val.addLast(9);
        System.out.println(val);
        Collections.reverse(val);
        System.out.println("reversed:"+val);
    }
}