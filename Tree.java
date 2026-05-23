public class Tree {

    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
       static int index = -1;
       static Node buildTree(int nodes[]){
           index ++;
           if(nodes[index] == -1){
            return null;
           }

           Node newnode = new Node(nodes[index]);
           newnode.left =  buildTree(nodes);
           newnode.right = buildTree(nodes);

           return newnode;
        }
    }

    //Preorder Traversal
    //  static void Preorder(Node root){

    //     if(root == null){
    //         return;
    //     }
    //    System.out.print(root.data+" ");
    //    Preorder(root.left);
    //    Preorder(root.right);
    // }

    //Inorder Traversal
    // static void Inorder(Node root){
    //     if(root == null){
    //         return;
    //     }
    //     Inorder(root.left);
    //     System.out.print(root.data+" ");
    //     Inorder(root.right);
    // }

    //Postorder Traversal O(n)
    // static void Postorder(Node root){
    //     if(root == null){
    //         return;
    //     }

    //     Postorder(root.left);
    //     Postorder(root.right);
    //     System.out.print(root.data+" ");
    // }

    //Level order Traversalo(n)

    // static void Leveloredr(Node root){

    //     if(root == null){
    //         return;
    //     }
    //     Queue<Node> q = new LinkedList<>();
    //     q.add(root);
    //     q.add(null);

    //     while(!q.isEmpty()){
    //         Node currNode = q.remove();

    //         if(currNode == null){
    //             System.out.println();
    //             if(q.isEmpty()){
    //                 break;
    //             }
    //             else{
    //                q.add(null); 
    //             }
    //         }
    //         else{
    //             System.out.print(currNode.data+" ");
    //             if(currNode.left != null){
    //                 q.add(currNode.left);
    //             }
    //             if(currNode.right != null){
    //                 q.add(currNode.right);
    //             }
    //         }
    //     }
    // }

    /* Count of Node O(n) */
    // static int countnode(Node root){

    //     if(root == null){
    //         return 0;
    //     }
    //     int leftNodes = countnode(root.left);
    //     int rightNodes = countnode(root.right);

    //     return leftNodes + rightNodes + 1;
    // }

    // /* Sum of Node O(n)*/
    // static int sumnode(Node root){
    //     if(root == null){
    //         return 0;
    //     }
    //     int leftsum = sumnode(root.left);
    //     int rightsum = sumnode(root.right);

    //     return leftsum + rightsum + root.data;
    // }

    /* Height of Tree O(n)*/
    // static int heightTree(Node root){
    //     if(root == null){
    //         return 0;
    //     }
    //     int leftheight = hightTree(root.left);
    //     int rightheight = hightTree(root.right);
        
    //     int myHight = Math.max(leftheight, rightheight) + 1;

    //     return myHeight;
    // }

    /* Diameter of node O(n^2) */
    // static int Diameter(Node root){
    //     if(root == null){
    //         return 0;
    //     }

    //     int daim1 = Diameter(root.left);
    //     int daim2 = Diameter(root.right);
    //     int daim3 = hightTree(root.left) + hightTree(root.right) + 1;

    //     return Math.max(daim3, Math.max(daim1, daim2));
    // }

 /* Diameter of node O(n) */
    static class TreeInfo {
    int height;
    int diam;

    TreeInfo(int height, int diameter) {
        this.height = height;
        this.diam = diameter;
    }

    static TreeInfo diameter(Node root) {

        if (root == null) {
            return new TreeInfo(0, 0);   
        }

        TreeInfo left = diameter(root.left);
        TreeInfo right = diameter(root.right);

        int myHeight = Math.max(left.height, right.height) + 1;

        int d1 = left.diam;
        int d2 = right.diam;
        int d3 = left.height + right.height + 1;

        int myDiam = Math.max(Math.max(d1, d2), d3);

        return new TreeInfo(myHeight, myDiam);
      }   
  }

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        //System.out.println(root.data);
        //Preorder(root);
        //Inorder(root);
        //Postorder(root);
        //Leveloredr(root);

        // System.out.println(countnode(root));
        // System.out.println(sumnode(root));
        // System.out.println(hightTree(root));
        //System.out.println(Diameter(root));
        System.out.println(TreeInfo.diameter(root).diam); // ✅ fix
}
    
}
