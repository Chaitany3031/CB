package com.dailycodework.Lec32;

public class LinkedList {
    //Nested class
    private class Node{
        int value;
        Node next;
        public Node(int value){
            this.value=value;
        }
    }

    private Node head;
    private Node tail;
    private int size;

//    O(1)
    public void addFirst(int item){
        Node nn = new Node(item);

        if(size==0){
            head=nn;
            tail=nn;
            size++;
        }else{
            nn.next=head;
            head=nn;
            size++;
        }
    }

//    O(N)
    public void display(){
        Node temp = head;
        while(temp!=null){
        System.out.print(temp.value+"->");
            temp=temp.next;
        }
        System.out.println(".");
    }

    //O(1)
    public void addLast(int item){
        if(size==0){
            addFirst(item);
        }else{
            Node nn = new Node(item);
            tail.next=nn;
            tail=nn;
            size++;
        }
    }

//    O(N)
    public void getAtIndex(int k){
        System.out.println(getNode(k).value);
    }

//    O(1)
    public void getFirst(){
        System.out.println(head.value);
    }

//    O(1)
    public void getLast(){
        System.out.println(tail.value);
    }

//    O(N)
    public void addAtIndex(int item, int k){
        if(k>size){
            throw new RuntimeException("Provide valid index");
        }
        if(k==0){
            addFirst(item);
        }else if(k==size){
            addLast(item);
        }else{
            Node prev = getNode(k-1);
            Node nn = new Node(item);
            nn.next=prev.next;
            prev.next=nn;
            size++;
        }
    }

//    O(N)
    private Node getNode(int k){
        Node temp = head;
        for(int i=0;i<k;i++){
            temp = temp.next;
        }
        return temp;
    }

//    O(1)
    public void removeFirst(){
        Node curr = head;
        if(size==1){
            head=null;
            tail=null;
        }else{
            head=head.next;
            curr.next = null;
        }
        size--;
        System.out.println(curr.value);
    }

//    O(N)
    public void removeLast(){
        if(size==1){
            removeFirst();
        }else{
            Node node = getNode(size-2);
            tail=node;
            tail.next=null;
            size--;
        }
    }

//    O(N)
    public void removeAtIndex(int k){
        if(k==1){
            removeFirst();
        }else if(k==size-1){
            removeLast();
        }else{
            Node prev = getNode(k-1);
            Node curr = getNode(k);//prev.next;
            prev.next=curr.next;
            curr.next=null;
            size--;
            System.out.println(curr.value);
        }
    }


}
