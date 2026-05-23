
import java.util.ArrayList;


public class BST {

    static class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }

        if (root.data > val) {
            root.left = insert(root.left, val); // left subtree
        } else {
            root.right = insert(root.right, val); // right subtree 
        }
        return root;
    }

    static void Inorder(Node root) {
        if (root == null) {
            return;
        }
        Inorder(root.left);
        System.out.print(root.data + " ");
        Inorder(root.right);
    }

    static boolean search(Node root, int key) {  //O(H)

        if (root == null) {
            return false;
        }
        if (root.data > key) { //left subtree
            return search(root.left, key);
        } else if (root.data == key) {
            return true;
        } else { // right subtree
            return search(root.left, key);
        }
    }

    static Node delete(Node root, int val) {
        if (root.data > val) {
            root.left = delete(root.left, val);
        } else if (root.data < val) {
            root.right = delete(root.right, val);
        } else { //root.data == val
            //case1
            if (root.left == null && root.right == null) {
                return null;
            }

            //case 2
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // case 3 
            Node IS = inorderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);
        }
        return root;
    }

    static Node inorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    /*Range node */
    static void printinrange(Node root, int x, int y){
        if(root == null){
            return;
        }

        if(root.data >= x && root.data<= y){
            printinrange(root.left, x, y);
            System.out.print(root.data+" ");
            printinrange(root.right, x, y);
        }

        else if(root.data >= y){
            printinrange(root.left, x, y);
        }
        else{
            printinrange(root.right, x, y);
        }
    }

    /*Root to Leafnode print */
    static void printpath(ArrayList<Integer> path){
         for(int i=0; i<path.size(); i++){
            System.out.print(path.get(i)+"->");
         }
         System.out.println();
    }
    static void printRoot2leaf(Node root, ArrayList<Integer> path) {
        if(root == null){
            return;
        }

        path.add(root.data);
        if(root.left == null && root.right == null){
            printpath(path);
        }
        else{ //non-leaf
            printRoot2leaf(root.left, path);
            printRoot2leaf(root.right, path);
        }
        path.remove(path.size()-1);
    }
    public static void main(String[] args) {
        int valuse[] = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;

        for (int i = 0; i < valuse.length; i++) {
            root = insert(root, valuse[i]);
        }
        Inorder(root);
        System.out.println();

        //    if(search(root, 1)){
        //     System.out.println("Found");
        //    }
        //    else{
        //     System.out.println("Not Found");
        //    }
        // delete(root, 5);
        // Inorder(root);

        // printinrange(root, 3, 12);
        printRoot2leaf(root, new ArrayList<>());
    }
}
