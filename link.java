import java.util.*;
class Node2
{
    int data;
    Node2 next;

    Node2(int data)
    {
        this.data=data;
        this.next=null;
    }
    
    // public void start(int k)
}
class LinkedList{
    Node2 head;
    public  void insert(int k)
    {
        Node2 newNode=new Node2(k);
        if(head==null)
        {
            head=newNode;
            return;
        }
        else
        {
            Node2 temp=head;
            while(temp.next!=null)
            {
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }
    public void first(int k)
    {
        Node2 newNode=new Node2(k);
        newNode.next=head;
        head=newNode;
    }
    
    public void display()
    {
        Node2 temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data+"-->");
            temp=temp.next;
        }
    }
}
public class link {
    public static void main(String[] args) {
       LinkedList l=new LinkedList();
       l.insert(5);
       l.insert(8);
       l.insert(22);
        l.first(33);
       l.display();
      
    }
    
}
