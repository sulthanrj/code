package linkedlist;

public class LL {
    private Node head;
    private Node tail;
    private int size;
    public LL(){
        this.size=0;
    }
    public void insertFirst(int value){
        Node node=new Node(value);
        if(tail==null){
            tail=head;
        }
        node.next=head;
        head=node;
        size++;
    }

   public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.value+"->");
            temp=temp.next;
        }
   }

   public void insert(int index,int value){
        if(index==0){
            insertFirst(value);
            return;
        }
        if(index==size){
            insertLast(value);
            return;
        }
        Node temp=head;
       for (int i = 1; i <index; i++) {
           temp=temp.next;
       }
       Node node=new Node(value,temp.next);
       temp.next=node;
       size++;

   }

    public void insertLast(int value){
        if(tail==null){
            insertFirst(value);
            return;
        }
        Node node=new Node(value);
        tail.next=node;
        tail=node;
        size++;

    }
    public int deleteFirst(){
        int val=head.value;
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return val;
    }
    public int deleteLast(){
        if(size<=1){
            return deleteFirst();
        }
        Node secondLast=get(size-2);
        int val=tail.value;
        tail=secondLast;
        return val;
    }
    public Node find(int value){
        Node node=head;
        while(node!=null){
            if(node.value==value){
                return node;
            }
            node=node.next;

        }
        return null;
    }
    public int delete(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        return val;
    }
    public Node get(int index){
        Node node=head;
        for (int i = 0; i <index; i++) {
            node=node.next;
        }
        return node;
    }
    public void insertRec(int value,int index) {
        head=insertRec(value,index,head);
    }private Node insertRec(int value,int index,Node node){
        if(index==0){
            Node temp=new Node(value,node);
            size++;
            return temp;

        }
        node.next=insertRec(value,index--,node.next);
        return node;
    }
    // remove duplicate question 83
    public void removeDuplicates(LL list){
       Node node=head;
       while(node.next!=null){
           if(node.value==node.next.value){
               node=node.next.next;
               size--;
           }else{
               node=node.next;
           }

       }
       tail=node;
       tail.next=null;
    }
    // merge
  public LL merge(LL first ,LL second){
        Node f=first.head;
        Node s=second.head;
        LL ans=new LL();
        while(f!=null && s!=null){
            if(f.value<s.value){
                ans.insertLast(f.value);
                f=f.next;
            }else{
                ans.insertLast(s.value);
                s=s.next;
            }

        }
        while(f!=null){
            ans.insertLast(f.value);
            f=f.next;
        }
        while(s!=null){
            ans.insertLast(s.value);
            s=s.next;
        }
        return ans;
  }
    // revere a linked list
    private void reverse(Node node){
        if(node==tail){
            head=tail;
            return ;
        }
        reverse(node.next);
        tail.next=node;
        tail=node;
        tail.next=null;
    }
    // iterative
    private void reverse2(Node node){
        if(size<2){
            return;
        }
        Node prev=null;
        Node present=head;
        Node next=present.next;
        while(present!=null){
            present.next=prev;
            prev=present;
            present=next;
            if(next!=null){
                next=next.next;
            }
        }
        head=prev;
    }
//    private ListNode reverseList(ListNode head){
//       if(head==null){
//           return head;
//       }
//        ListNode prev=null;
//        ListNode present=head;
//        ListNode next=present.next;
//        while(present!=null){
//            present.next=prev;
//            prev=present;
//            present=next;
//            if(next!=null){
//                next=next.next;
//            }
//        }
//        return prev;
//    }
//    public void find(){
//        Node fast=head;
//        Node slow=head;
//        while(fast!=null && fast.next!=null){
//            fast=fast.next.next;
//            slow=slow.next;
//            if(fast==slow){
//                do{
//                    slow=slow.next;
//                    size++;
//                }while(slow!=fast);
//            }
//        }
//    }
    // get mid
    private Node getMid(){
        Node fast=head;
        Node slow=head;
        while( fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }
    public void remove(){
        Node node =head;
        while(node.next!=null){
            if(node.value==node.next.value){
                node.next=node.next.next;
                size--;
            }else{
                node=node.next;
            }
            tail=node;
            tail.next=null;
        }

    }



    public boolean detectCycle(){
        Node fast=head;
        Node slow=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                return true;

            }
           
        }
        return false;
    }
    // cycle length
    
    public int CycleLength(){
        Node fast=head;
        Node slow=head;
        int length=0;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                do{
                    slow=slow.next;
                    length++;
                }while(slow!=fast);

            }

        }
        return length;
    }

    private class Node{
        private int value;
         private Node next;

        public Node(int value){
            this.value=value;

        }
        public Node(int value,Node next){
            this.value=value;
            this.next=next;

        }
    }
    //happy number
    public boolean happyNumber(int n){
        int fast=n;
        int slow=n;
        do{
            fast=square(square(fast));
            slow=square(slow);
        }while(slow!=fast);
        if(slow==1){
            return true;
        }
        return false;


    }

    public int square(int num){
        int res=0;

        while(num>0){
            int rem=num%10;
            res+=rem*rem;
            num/=10;
        }
        return res;
    }



}
