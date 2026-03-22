

package BinaryTrees;
import java.util.*;
import java.util.HashMap;



public class heightoftree {
        static class Node {
           int data;
           Node left;
           Node right;
   
           Node(int data){
               this.data = data;
               this.left = null;
               this.right = null;
           }
       }

       public static int height(Node root){
        if(root == null){
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);
        return Math.max(lh, rh)+1;
        
       } 


       public static int countNode(Node root){
        if(root == null){
            return 0;
        }
        int leftCount = countNode(root.left);
        int rightCount = countNode(root.right);
        return leftCount+rightCount + 1;

       }

       public static int SumofNode(Node root){
        if(root == null){
            return 0;
        }

        int leftSum = SumofNode(root.left);
        int rightSum = SumofNode(root.right);
        return leftSum+rightSum+root.data;
       }
 

    //    approach 1
       public static int diameter(Node root){
        if(root == null){
            return 0;
        }

        int rightDiam = diameter(root.right);
        int leftDiam = diameter(root.left);
        int rightht = height(root.right);
        int leftht = height(root.left);

        int selfDiam = leftht + rightht + 1;

        return Math.max(selfDiam, Math.max(leftDiam, rightDiam));
       }


    //    approach 2

    static class Info{
        int diam;
        int ht;

        public Info(int diam, int ht){
            this.diam = diam;
            this.ht = ht;
        }
    }

    public static Info diameter2(Node root){
 
        if(root == null){
            return new Info(0, 0);
        }
        Info leftInfo = diameter2(root.left);
        Info rightInfo = diameter2(root.right);

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht+rightInfo.ht +1);
        int ht = Math.max(leftInfo.ht,rightInfo.ht) +1;

        return new Info(diam, ht);
    }


    public static boolean isIdentical(Node node, Node subRoot){
        if(node == null && subRoot == null){
            return true;
        }
        else if(node == null || subRoot == null || node.data != subRoot.data ){
            return false; 
        }
        if(!isIdentical(node.left, subRoot.left)){
            return false;
        }
        if(!isIdentical(node.right, subRoot.right)){
            return false;
        }
        return true;
    }



    public static boolean isSubtree(Node root, Node subRoot){
       if(root == null){
        return false;
       }
       
        if(root.data == subRoot.data){
            if(isIdentical(root,subRoot)){
                return true;
            }
        }

        // boolean leftAns = isSubtree(root.left, subRoot);
        // boolean rightAns = isSubtree(root.right, subRoot);

        // return leftAns || rightAns;
       return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);

    }


    // top view of tree

    static class Info1{
        Node node;
        int hd;
        public Info1(Node node, int hd){
            this.node = node;
            this.hd = hd;
        }
    }

    public static void topview(Node root){
        // level order

        Queue<Info1> q = new LinkedList<>();
       HashMap<Integer, Node> map = new HashMap<>();

       int min = 0, max = 0;
       q.add(new Info1(root, 0));
       q.add(null);

       while(!q.isEmpty()){
        Info1 curr = q.remove();
        if(curr == null){
            if(q.isEmpty()){
                break;
            } else {
                q.add(null);
            }
        } 

        else{
            if(!map.containsKey(curr.hd)){
                map.put(curr.hd, curr.node);
            }
    
            if(curr.node.left != null){
                q.add(new Info1(curr.node.left, curr.hd-1));
                min = Math.min(min, curr.hd-1);
            } 
    
            if(curr.node.right != null){
                q.add(new Info1(curr.node.right, curr.hd+1));
                max = Math.max(max, curr.hd+1);
            }
 
        }

       }

       for(int i=min; i<=max; i++){
        System.out.println(map.get(i).data);
       }
       System.out.println();
    }



// kth level of tree

public static void Klevel(Node root, int level, int k){
    if(root == null){
        return;
    }
    
    if(level == k){
        System.out.println(root.data);
        return;
    } 


    Klevel(root.left, level+1, k);
    Klevel(root.right, level+1, k);

}


// lowest commen ancecctors
// approach 1

public static boolean getPath(Node root, int n, ArrayList<Node> path){
    if(root == null){
        return false;
    }
    path.add(root);

    if(root.data == n){
        return true;
    }
 
    boolean foundLeft = getPath(root.left, n, path);
    boolean foundRight = getPath(root.right, n, path);

    if(foundLeft || foundRight) {
        return true;
    }
   

    path.remove(path.size()-1);
    return false;
}

public static Node lca(Node root, int n1, int n2){
    ArrayList<Node> path1 = new ArrayList<>();
    ArrayList<Node> path2 = new ArrayList<>();

    getPath(root, n1, path1);
    getPath(root, n2, path2);

    // last common ancecctors

    int i=0;
    for(; i<path1.size() && i<path2.size(); i++){
        if(path1.get(i) != path2.get(i)){
            break;
        }
    }

    // last equal node

    Node lca = path1.get(i-1);
    return lca;
}

// approach 2
public static Node lca2(Node root, int n1, int n2){
    if(root == null || root.data == n1 || root.data == n2){
        return root;
    }

    Node leftlca = lca2(root.left, n1, n2);
    Node rightlca = lca2(root.right, n1, n2);

    if(rightlca == null){
        return leftlca;
    }
    if(leftlca == null){
        return rightlca;
    }
    return root;
}


// find distace of ancecctors

public static int lcaDict(Node root , int n){
    if(root == null){
        return -1;
    }

    if(root.data == n){
        return 0;
    }

    int leftDict = lcaDict(root.left, n);
    int rightDict = lcaDict(root.right, n);


    if(leftDict == -1 && rightDict == -1){
        return -1;
    } else if(leftDict == -1){
        return rightDict + 1;
    } else {
        return leftDict + 1;
    }
}

public static int minDist(Node root, int n1, int n2){
    Node lca = lca2(root, n1, n2);
    int Dict1 = lcaDict(root, n1);
    int Dict2 = lcaDict(root, n2);

    return Dict1 + Dict2;
}


// kth ancecctors of node 

public static int knsectors(Node root, int n , int k){
    if(root == null){
        return -1;
    }
    if(root.data == n){
        return 0;
    }

    int leftDist = knsectors(root.left, n, k);
    int rightDist = knsectors(root.right, n, k);

    if(leftDist == -1 && rightDist == -1){
        return -1;
    }
    
    int max = Math.max(leftDist, rightDist);

    if(max+1 == k){
        System.out.println(root.data);
    }
    return max+1;
}


// transform

public static int transform(Node root){
    if(root == null){
        return 0;
    }

    int leftchild = transform(root.left);
    int rightchild = transform(root.right);

    int data = root.data;

    int newleft = root.left == null ? 0 : root.left.data;
    int newright = root.right == null ? 0 : root.right.data;

    root.data = newleft + leftchild + newright + rightchild;
    
    return data;
}

public static void preorder(Node root){
    if(root == null){
        return;
    }

    System.out.print(root.data +" ");
    preorder(root.left);
    preorder(root.right);
}

       public static void main(String[] args) {
        Node root = new Node(1);
         root.left = new Node(2);
         root.right = new Node(3);
         root.left.left = new Node(4);
         root.left.right = new Node(5); 
         root.right.left = new Node(6); 
         root.right.right = new Node(7); 

        // subtree

        Node subtree = new Node(2);
        subtree.left = new Node(4);
        subtree.right = new Node(5); 


        //  System.out.println(diameter2(root).diam);
        //  System.out.println(diameter2(root).ht);
    //    System.out.println(isSubtree(root , subtree));

    //  topview(root); 

    // int k = 3;
    // Klevel(root, 1, k);

    // int n1 =6, n2 = 7;
    // System.out.println(lca2(root, n1, n2).data);

    // int n1 = 4, n2 = 3;
    // System.out.println(minDist(root, n1, n2));

    // for knsectors
    // int n = 5, k = 1;
    // knsectors(root, n, k);
    
    // for transform

    transform(root);
    preorder(root);

       }
       
}
