import javax.swing.plaf.synth.SynthOptionPaneUI;

public class LinkList {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }

    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data){//O(1)
         //Step 1- create new Node
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }

        //step 2- newnode.next =  head
        newNode.next = head;

        //step 3- head = newnode
        head = newNode;


    }

    public void addLast(int data){//O(1)
        //step 1 - create a new node
        Node newNode = new Node(data);
        size++;
        if(head == null){
              head =tail = newNode;
            return;
        }

        // step 2 - tail.next = newNode
        tail.next = newNode;

        //step 3 - tail = newNode
        tail = newNode;
    }

    public void print(){//O(n)
        if(head == null){
            System.out.println("ll is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data +" ->");
            temp = temp.next;
            

        }
        System.out.println("null");
    }
   

    public void add(int idx, int data){
        if(idx == 0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        //i = idx-1;  temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int removeFirst(){
        if(size == 0){
            System.err.println("ll is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size --;
        return val;
    }

    public int removeLast(){
        if(size == 0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
            
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size --;
            return val;

        }
        Node prev = head;
        for(int i = 0; i<size-2; i++){
            prev =  prev.next;

        }
        int val = prev.next.data;//tail.data
        prev.next = null;
      tail = prev;
      size --;
      return val;
    }
    
    public int itrSearch(int key){//O(n)
       Node temp = head;
        int i = 0;

        while(temp != null){
            if(temp.data == key){//key found
                return i;
            }
            temp = temp.next;
            i++;

        }
        //key not found
        return -1;
    }

    public int helper(Node head, int key ){//O(n)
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
        return idx + 1;

    }
    public int reSearch(int key){
        return helper(head, key);

    }

    public void reverse(){//O(n)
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

    public void deletenthForm(int n){
        //calculate data
        int sz = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            sz++;

        }
        if(n == sz){
            head = head.next;//removeFirst
            return;
        }
        //sz - n
        int i = 1;
        int iToFind = sz - n;
        Node prev = head;
        while(i < iToFind){
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }

    public Node findMid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;//+1
            fast = fast.next.next; // +2

        }
        return slow;//slow is my midNode
    }

    public boolean checkPalindrome(){
        if(head == null && head.next == null){
            return true;

        }
        //step1 = find mid
        Node midNode = findMid(head);

        //step2 = reverse 2nd half
        Node prev = null;
        Node curr = midNode;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }
        Node right = prev; //right half head
        Node left = head;

        //step3 = check left half & right half
        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;

    }

    /*Decet a loop/cycle in a ll
 * Floyd's cycle finding algorithm
 * 1. slow +1 
 * 2. fast +2
 * whenever they both meet (slow or fast) then they prove the cycle is exist in ll.
 *                  
 */             
    public static boolean isCycle(){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;//cycle exists
            }
        }
        return false;//cycle doesn't exists
    }

    public static void removeCycle(){
        //detect cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                cycle = true;
                break;
            }
            
         }
         if(cycle == false){
                return;
            }
             //find meeting point
             slow = head;
            Node prev = null;//last node
            while(slow != fast){
                prev = fast;
                slow = slow.next;
                fast = fast.next;

           
        }
         //remove cycle-> last.next = null
            prev.next = null;
    }

    private Node getMid(Node head){
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

        }
        return slow; //mid node

    }
    public Node merge(Node head1, Node head2){
        Node mergeLL = new Node(-1);
        Node temp = mergeLL;

        while(head1 != null && head2 != null){
            if(head1.data <= head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;

            }
        }

        while(head1 != null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;

        }

        while(head2 != null){
           temp.next = head2;
                head2 = head2.next;
                temp = temp.next; 
        }
        return mergeLL.next;
    }

    public Node margeSort(Node head){ //O(nlogn)
        if(head !=null || head.next == null){
            return head;
        }
        //find mid
        Node mid = getMid(head);

        //left & right MS
        Node rightHead = mid.next;
        mid.next = null;
        Node newleft = margeSort(head);
        Node newRight = margeSort(rightHead);

        //merge
        return merge(newleft, newRight);

    }

    public void zigZag(){
        //find mid
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

        }
        Node mid = slow;

        //reverse 2nd half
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
            Node nextL,nextR;

        //alternative merge - zigzag merge
        while(left != null && right != null){
            nextL = left.next;
            left.next = right;
        nextR = right.next;
        right.next = nextL;

        //update
         left = nextL;
        right = nextR;
       

        }

    }
    
    public static void main(String[] args) {
     LinkList ll = new LinkList();
     ll.addLast(1);
     ll.addLast(2);
     ll.addLast(3);
     ll.addLast(4);
     ll.addLast(5);
    
     
    ll.print();
   ll.zigZag();
   ll.print();


  
    

    }
}




