package Physicaldatastructures;

import com.sun.source.tree.Tree;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTrees {
   static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;

        }
    }
    static class BT{
        static int index = -1;
        public static Node buildTree(int nodes[])
        //returns root node ,represnts all node of tress
        {
            index++;
            if (nodes[index] == -1){
                return null;
            }
            Node newNode = new Node(nodes[index]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }
    }
    public static void preOrder(Node root){
       //traversal O(n)
       if(root == null){
           return;
       }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void inOrder(Node root){
       //O(n)
       if (root == null){
           return ;
       }
        inOrder(root.left);
        System.out.print(root.data + " ");
       inOrder(root.right);
    }

    public static void postOrder(Node root){
       //O(n)
       if (root == null){
           return;
       }
        postOrder(root.left);
       postOrder(root.right);
        System.out.print(root.data + " ");
    }
    //bfs
    public static void levelOrder(Node root) {
        if (root == null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);  // Level delimiter

        while (!q.isEmpty()) {
            Node currNode = q.remove();

            if (currNode == null) {
                System.out.println();  // End of current level

                if (!q.isEmpty()) {
                    q.add(null);  // Add delimiter for next level
                }
            } else {
                System.out.print(currNode.data + " ");

                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
    }

    //recursive

    public static int sumOfNodes(Node root){
       if(root == null){
           return 0;
       }
       int leftsum = sumOfNodes(root.left);
       int rightsum = sumOfNodes(root.right);
       return leftsum + rightsum + root.data;
    }
//recursive
   public static int countNodes(Node root){

       if(root == null){
           return 0;
       }
       int leftNode = countNodes(root.left);
       int rightNode = countNodes(root.right);

       return leftNode + rightNode + 1;

   }

   //recursive
    public static int height(Node root){
       if (root == null){
           return 0;
       }
       int leftHeight = height(root.left) ;//left subtree
        int rightHeight = height(root.right) ; //right subtree

        return  Math.max(leftHeight,rightHeight) + 1; //+1 for root

    }

    //diameter of tree ->O(n^2)
    public static int diameter(Node root){
       if(root == null){
           return 0;
       }
       int diam1 = diameter(root.left);
       int diam2 = diameter(root.right);
       int diam3 = height(root.left) + height(root.right)+1;

       int myHeight = Math.max(diam3,Math.max(diam1,diam2));
       return myHeight;
    }

    //diamter of tree ->O(n)
    static class TreeInfo{
       int ht;
       int diam;

       TreeInfo(int ht , int diam){
           this.ht = ht;
           this.diam = diam;
       }
    }

    //because we have to height and diam and we woukd make class for it
    public static TreeInfo diameter2(Node root){
       if (root == null){
           return new TreeInfo(0,0);
       }
       TreeInfo left = diameter2(root.left);
       TreeInfo right = diameter2(root.right);

       int myHeight = Math.max(left.ht,right.ht) + 1;

       int diam1 = left.diam;
       int diam2 = right.diam;
       int diam3 = left.ht + right.ht + 1;

       int mydiam = Math.max(diam3,Math.max(diam1,diam2));

       TreeInfo myTreeInfo = new TreeInfo(myHeight,mydiam);
       return myTreeInfo;
    }

    public static void main(String args[]){
        int nodes [] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BT tree = new BT();
        Node root = tree.buildTree(nodes);
        //System.out.println(root.data);
        //binary trees
        //preOrder(root); //root left right -> 1,2,3,5,3,6
        //inOrder(root); //left root right -> 4,2,5,1,3,6
        //postOrder(root); //left right root -> 4,5,2,3,6,1

        //level order =>breadth first search
        levelOrder(root);
        /*
        * 1
        * 2 3
        * 4 5 6*/

        //problems onwards
        System.out.println("number of nodes : " + countNodes(root));
        System.out.println("sum of nodes :" + sumOfNodes(root));

        //height of tree
        System.out.println("height of tree:" + height(root));

        //diamter = largest number of nodes in path 2cases either from root
        //or not from root

        System.out.println("diameter of tree:" + diameter(root));

        System.out.println("diameter of tree using O(n) :" + diameter2(root).diam);
    }
}
