import java.util.*;

class Node1 {

    int data;
    Node1 left;
    Node1 right;

    Node1(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

public class binaryt {

    public static void main(String[] args) {

        Node1 root = new Node1(5);
        System.out.println(root.data);

        root.right = new Node1(6);
        root.left = new Node1(4);
        root.right.right = new Node1(7);

        dfs(root);
        System.out.println();
        bfs(root);
        
        int hei=ht(root);
        System.out.println("xcvbnm");
        System.out.println(hei+" height");
    }

    public static void dfs(Node1 n) {

        if (n == null) return;

        dfs(n.left);
        System.out.print(n.data + "-->");
        dfs(n.right);
    }

    public static void bfs(Node1 n) {

        if (n == null) return;

        LinkedList<Node1> l = new LinkedList<>();
        l.add(n);

        while (!l.isEmpty()) {

            Node1 curr = l.poll();

            if (curr.left != null)
                l.add(curr.left);

            if (curr.right != null)
                l.add(curr.right);

            System.out.print(curr.data + "-->");
        }
    }
    public static int ht(Node1 root)
    {
        if(root==null) return 0;
        int left=ht(root.left);
        int right=ht(root.right);
        int max=1+Math.max(left,right);
        return max;
    }
}
