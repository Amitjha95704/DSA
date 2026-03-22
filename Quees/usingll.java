// question asking in java

package Quees;

import java.util.*;

public class usingll {
    static class Node{
    int data;
    Node next;

    Node(int data){
    this.data = data;
    this.next = null;
    }
    }

    static class queue{
    static Node head = null;
    static Node tail = null;

    public static boolean isEmpty(){
    return head == null && tail == null;
    }

    // add

    public static void add(int data){
    Node newNode = new Node(data);
    if(head == null){
    head = tail = newNode;
    return;
    }
    tail.next = newNode;
    tail = newNode;
    }
    // remove
    public static int remove(){
    if(isEmpty()){
    System.out.println("queue is empty");
    return -1;
    }

    int front = head.data;
    //single element
    if(head == tail){
    tail = head = null;
    } else {
    head = head.next;
    }
    return front;

    }
    // peek

    public static int peek(){
    if(isEmpty()){
    System.out.println("queue is empty");
    return -1;
    }
    return head.data;
    }

    }
    // public static void main(String[] args) {
    // queue q = new queue();
    // q.add(1);
    // q.add(2);
    // q.add(3);
    // System.out.println(q.remove());
    // q.add(4);
    // System.out.println(q.remove());
    // q.add(5);

    // while(!q.isEmpty()){
    // System.out.println(q.peek());
    // q.remove();
    // }
    // }

    public static void main(String[] args) {
        // Queue<Integer> q = new LinkedList<>();
        Queue<Integer> q = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }

}
