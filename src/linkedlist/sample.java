package linkedlist;

public class sample {
    private Node head;
    private Node tail;
    private int size;
    public sample(){
        this.size=0;
    }


    public void insert(int value,int index){
        if(index==0){
            insertFirst(value);
            return;
        }
        if(index==size){
            insertLast(value);
            return;
        }

        Node prev=getPrev(index-1);
        Node node=new Node(value,prev.next);
        prev.next=node;
        size++;

    }

    private Node getPrev(int index) {
        Node temp=head;
        for (int j = 1; j <=index; j++) {
            temp=temp.next;
        }
        return temp;
    }


    public void insertFirst(int value){
        Node node=new Node(value);
        node.next=head;
        head=node;
        if(tail==null){
            tail=head;
        }
        size+=1;
    }
    public void insertLast(int value){
        Node node=new Node(value);
        if(tail==null){
            insertFirst(value);
        }
        tail.next=node;
        tail=node;
        size+=1;
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.value+"->");
            temp=temp.next;
        }
        System.out.print("END");
        System.out.println();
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
        Node before=getPrev(size-2);
        int val=tail.value;
        tail=before;
        before.next=null;
        return val;
    }
    public int  delete(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        Node prev=getPrev(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        return val;

    }

    private class Node{
        private int value;
        private Node next;
          public Node(int value){
              this.value=value;
          }
          public Node(int value, Node next){
              this.value=value;
              this.next=next;
          }
    }
}
