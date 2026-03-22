package BinarySearchTree;

import java.util.ArrayList;

public class BST {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
        }
    }

    public static Node Insert(Node root, int val){
        if(root == null){
            root = new Node(val);
            return root; 
        }

        if(root.data > val){
            // left subtree
            root.left = Insert(root.left, val);
        } else{
            // right subtree
            root.right = Insert(root.right, val);
        }

        return root;

    }

    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data +" ");
        inorder(root.right);
    }

    public static boolean Search(Node root, int key){
        if(root == null){
            return false;
        }

        if(root.data == key){
            return true;
        }  
        
        if(root.data > key){   
            return Search(root.left, key);
        }

        else {
            return Search(root.right, key);
        }
    }


    public static Node Delete(Node root, int val){
        if(root.data < val){
            root.right = Delete(root.right, val);
        } 
        
        else if(root.data > val){
            root.left = Delete(root.left, val);
        } 

        else{ // voila
            // case 1 - leaf Node
            if(root.left == null && root.right == null){
                return null;
            }

            // case 2 - one children
            if(root.left == null){
                return root.right;
            } else 
            if(root.right == null){
                return root.left;
            } 

            // case 3 - both children

            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
            root.right = Delete(root.right, IS.data);
        }

        return root;

    }

    public static Node findInorderSuccessor(Node root){
            while(root.left != null){
                root = root.left;
            }
            return root;
    }


    // print in range

    public static void printinrange(Node root , int k1 , int k2){
        if(root == null){
            return;
        }

        if(root.data >= k1 && root.data <= k2){
            printinrange(root.left, k1, k2);
            System.out.print(root.data + " ");
            printinrange(root.right, k1, k2);
        } 

        else if(root.data < k1){
            printinrange(root.right, k1, k2);
        } else {
            printinrange(root.left, k1, k2);
        }
    }


    // print path to leaf

    public static void printPath(ArrayList<Integer> path){
        for(int i=0; i<path.size(); i++){
            System.out.print(path.get(i) + "->");
        }

        System.out.println("Null");
    }

    public static void printpath2leaf(Node root , ArrayList<Integer> path){

        if(root == null){
             return;
        }

        path.add(root.data);
        if(root.left == null && root.right == null){
            printPath(path);
        }

        printpath2leaf(root.left, path);
        printpath2leaf(root.right, path);

        path.remove(path.size()-1);

    }


    // is valid bst

    public static boolean isValitBST(Node root , Node min, Node max){
        if(root == null){
            return true;
        }
        
        if(min != null && root.data <= min.data){
            return false;
        } else if(max != null && root.data >= max.data){
            return false;
        }

        return isValitBST(root.left, min, root) && isValitBST(root.right, root, max);
    }



    public static void main(String[] args) {
        int values[] = {8,5,3,1,4,6,10,11,14};
        Node root = null;

        for(int i=0; i<values.length; i++){
            root = Insert(root, values[i]);
        }

        inorder(root);
        System.out.println();

        // for search

        // if(Search(root, 1)){
        //     System.out.println("found");
        // } else {
        //      System.out.println("not found");
        // }

        // for delete

        // Delete(root, 5);
        // System.out.println();
        // inorder(root);

        printinrange(root, 5, 12);

        printpath2leaf(root, new ArrayList<>() );

        // for isvalid

        if(isValitBST(root, null, null)){
            System.out.println("valid");
        } else { 
            System.out.println("not valid");
        }

    }
}
