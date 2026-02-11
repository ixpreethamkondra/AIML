import java.util.*;
import java.io.*;

class Node
{
    int data;
    List<Node> child;
    Node(int data)
    {
        this.data=data;
        child =new ArrayList<Node> ();   
    }
}
public class trees {

    public static void main(String args[])
    {
        System.out.println("TREES");
        Node root=new Node(5);
        Node child1=new Node(4);
        Node child2=new Node(6);
        Node child3=new Node(7);
        Node child4=new Node(8);
        root.child.add(child1);
        root.child.add(child2);
        root.child.add(child3);
        child1.child.add(child4);
        root.child.get(0).child.get(0).child.add(new Node (9));
         System.out.println(insert(root,7,12));
        // System.out.println(root.data);
        dfs(root);
        System.out.println();
        bfs(root);
        System.out.println();
        if(root!=null)System.out.println("Null --> " + root.data);
        pc(root);
       
    }
    static void  dfs(Node n)
    {
        if(n==null) return;
            System.out.print(n.data+"-->");
        for(Node n1:n.child)
        {
            dfs(n1);
        }
    }
    static void bfs(Node n)
    {
        LinkedList<Node> l=new LinkedList<Node>();
        l.add(n);
        while(!l.isEmpty())
        {
            Node cur=l.poll();
            System.out.print(cur.data+"-->");
            for(Node c:cur.child)
            {
                l.add(c);
            }
        }
    }
    static void pc(Node n)
    {
        if(n==null) return;        
        for(Node n1:n.child)
        {
           System.out.println(n.data+"-->"+n1.data);
           if(n1.child.size()==0)
           {
                System.out.println(n1.data+"-->Null");
           }
           pc(n1);
        } 
    }
    static boolean insert(Node n,int parent,int c)
    {
        if(n==null)
            return false;
        if(n.data==parent)
        {
            n.child.add(new Node(c));
            return true;
        }
        
        for(Node n1:n.child)
        {
            if(insert(n1,parent,c))
                return true;
        }
        return false;
    }
       
    
}
