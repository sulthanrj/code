package concept;

import linkedlist.LL;

public class practice {
   private Node head;
    private Node tail;
    private int size;
    public practice(){
        this.size=0;
    }
    public void delete(int index){
        if(index==0){
            deleteFirst();
            return;
        }
        if(index==size-1){
            deleteLast();
        }
        Node before=get(index-1);
        before.next=before.next.next;
    }
    public void deleteFirst(){
        head=head.next;
        if(head==null){
            tail=null;
        }

        size--;
    }
    public void deleteLast(){
        if(size<=1){
            deleteFirst();
            return;
        }
        Node secondLast=get(size-2);
        tail=secondLast;
    }
    public Node get(int index){
        Node temp=head;
        for (int i = 0; i <index; i++) {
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
        size++;
    }
    public void insertLast(int value){
        Node node=new Node(value);
        if(tail==null){
            insertFirst(value);
            return;
        }

        tail.next=node;
        tail=node;
        size++;
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.value+"->");
            temp=temp.next;
        }
        System.out.println();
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
