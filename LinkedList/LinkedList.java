package LinkedList;

public class LinkedList {  
    public static class Node {
        int data;
        Node next;

        public Node(int data) { 
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
        // step 1 create new node
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        // step -2 newNode.next = head
        newNode.next = head; // link

        // step 3 head = newnode

        head = newNode;

    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return; 
        }
        tail.next = newNode;
        tail = newNode;

    }

    public void print() {
        if (head == null) {
            System.out.println("empty");
            return;
        } 
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void add(int idx, int data) {
        if(idx == 0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }
        // i = idx-1 temp-prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int removefirst(){
        if(size == 0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE; 
        } else if(size == 1){
            int val = head.data;
            head = tail = null; 
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public int removelast(){
        if(size == 0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1){
            int val = head.data;
            head = tail = null; 
            size = 0; 
            return val;
        }


        // prev : i = size-2
        Node prev = head;
        for(int i=0; i<size-2; i++){
            prev = prev.next;
        }
        
        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    public int itrSearch(int key){
        Node temp = head;
        int i =0;

        while(temp != null){ 
            if(temp.data == key){ // key found
                return i;
            } 
            temp = temp.next;
            i++;
           
        }
        return -1;
    }


    // by using recursion 
    public int helper(Node head, int key){
        if(head == null){
            return -1;
        } 
        if(head.data == key){
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx+1;
    }
    public int recSearch(int key){
        return helper(head, key);
    }


    public void reverselink(){
        Node prev = null; 
        Node curr = tail = head;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }
        head = prev;
    }

    public void deletenodefromend(int n){
        int sz = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            sz++;
        }

        if(n == sz){
            head = head.next;  
            return;
        }

        // n-1
        int i=0;
        int iTofind = sz-n;   
        Node prev = head;
        while(i < iTofind){
            prev = prev.next;
            i++;
        }
        
        prev.next = prev.next.next;
        return;


    }
 
// for finding pallindrome
// slow-fast approach

public Node findmid(Node head){
    Node slow = head;
    Node fast = head; 

    while(fast != null && fast.next != null){
        slow = slow.next; //+1;
        fast = fast.next.next; //+2
    }        
    return slow;

}

public boolean checkpallindrome(){
    if(head == null && head.next == null){
        return true;
    }
    // step-1 find mid
    Node midNode = findmid(head);
    // step-2  reverse 2nd half
    Node prev = null; 
    Node curr = midNode;    
    Node next;

    while(curr != null){
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }

    Node right = prev; // right half head
    Node left = head;

    // step-3 check right half and left half
    while(right != null){
        if(left.data != right.data){
            return false;
        }
        left = left.next;
        right = right.next; 
    }
    return true;
}


public static boolean isCycle(){
    Node slow = head;
    Node fast = head;

    while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
        if(slow == fast){
            return true; // cycle exist
        }
    }
    return false; // cycle does not exist
}

public static void removecycle(){
    // detect cycle
    Node slow = head;
    Node fast = head;
    boolean cycle = false;

    while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
        

        if(slow == fast){
            cycle = true; // cycle exist
            break;
        }
    }

    if(cycle == false){
        return;
    }

    // meeting point

    slow = head;
    Node prev = null;
    while(slow != fast){
        prev = fast;
        slow = slow.next;
        fast = fast.next;
    }

    // remove cycle -> prev.next = null

    prev.next = null;
}


// for merge sort

private Node getMid(Node head) {
    Node slow = head;
    Node fast = head.next;

    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow; 
}

private Node merge(Node head1, Node head2) {
    Node mergedll = new Node(-1);
    Node temp = mergedll;
 
    while (head1 != null && head2 != null) {
        if (head1.data <= head2.data) {
            temp.next = head1;  
            head1 = head1.next;
            temp = temp.next;
        } else { 
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
    }

    while (head1 != null) {
        temp.next = head1;
        head1 = head1.next;
        temp = temp.next;
    }

    while (head2 != null) {
        temp.next = head2;
        head2 = head2.next; 
        temp = temp.next;
    }

    return mergedll.next;

}

public Node mergesort(Node head) {
    if(head == null || head.next == null){
        return head;
    }

    // find mid
    Node mid = getMid(head);

    // left and right ms
    Node righthead = mid.next;
    mid.next = null;
    Node newleft = mergesort(head);
    Node newright = mergesort(righthead);

    // merge
    return merge(newleft, newright);
}

// zig-zag problem

public void ZigZag(){
    // find mid
    Node slow = head;
    Node fast = head.next;
    while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
    }
    Node mid = slow; 


// reverse 2nd half
Node curr = mid.next;
mid.next = null;
Node prev = null;
Node next;

while(curr != null){
    next = curr.next;
    curr.next = prev;
    prev = curr; 
    curr = next;
}

Node left = head;
Node right = prev;
Node nextL, nextR; 


// alt merge - Zig zag merge
while(left != null && right != null){
nextL = left.next;
left.next = right;
nextR = right.next;
right.next = nextL;

left = nextL;
right = nextR;
}
}




    public static void main(String[] args) {
        LinkedList l1 = new LinkedList();
        l1.addFirst(2);
        l1.addFirst(1);
        l1.addLast(4);
        l1.addLast(5);
        l1.add(2, 3);
        l1.print();
        
        // System.out.println("size of linkedlist is : "+l1.size);
        // l1.removefirst();
        // l1.print();
        // l1.removelast();
        // l1.print();
        // System.out.println(l1.size);
        // System.out.println(l1.itrSearch(4));
        // System.out.println(l1.recSearch(4));
        // l1.reverselink();

        // for pallindrome
        // l1.addLast(1);
        // l1.addLast(2);
        // l1.addLast(2);
        // l1.addLast(1);
        // l1.deletenodefromend(4);
        // l1.print();
        // System.out.println(l1.checkpallindrome());

        // for checking cycle

        // head = new Node(1);
        // head.next = new Node(2);
        // head.next.next = new Node(3);
        // head.next.next.next = head;
        // // 1->2->3->1

        // for merge sort 

        // LinkedList l1 = new LinkedList();
        // l1.addFirst(1);
        // l1.addFirst(2);
        // l1.addFirst(3);
        // l1.addFirst(4);
        // l1.addFirst(5);

        // // for merge sort
        // l1.print();
        // l1.head = l1.mergesort(head);
        // l1.print();


        // for zigzag

        // LinkedList l1 = new LinkedList();
        // l1.addFirst(1);
        // l1.addFirst(2);
        // l1.addFirst(3);
        // l1.addFirst(4);
        // l1.addFirst(5);

        // l1.print();
        l1.ZigZag();
        l1.print();


    }

}
