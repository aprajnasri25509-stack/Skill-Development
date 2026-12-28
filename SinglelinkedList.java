import java.util.*;
class SinglelinkedList
{
    static class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    Node head;
    public void addFirst(int data)
    {
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
    }
    public void addLast(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
            return;
        }
        Node current=head;
        while(current.next!=null)
        {
            current=current.next;
        }
        current.next=newNode;
    }
    public void reverse()
    {
        Node prev=null;
        Node current=head;
        Node next=null;
        while(current!=null)
        {
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        head=prev;
    }
    public void printList()
    {
        Node current=head;
        while(current!=null)
        {
            System.out.print(current.data+"->");
            current=current.next;
        }
        System.out.println("null");
    }
    public static void main(String args[])
    {
        SinglelinkedList list=new SinglelinkedList();
        list.addLast(3);
        list.addLast(4);
        list.addLast(7);
        list.addFirst(8);
        list.addLast(9);
        System.out.print("Original: ");
        list.printList();
        list.reverse();
        System.out.print("Reversed: ");
        list.printList();
    }
    
}