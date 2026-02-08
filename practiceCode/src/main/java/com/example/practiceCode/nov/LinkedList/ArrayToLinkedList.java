package com.example.practiceCode.nov.LinkedList;


class Node1{
    int data;
    Node1 next;

    Node1(int data1 , Node1 next1){
        this.data=data1;
        this.next=next1;
    }
    Node1(int data1){
        this.data=data1;
        this.next=null;
    }
   static Node1 arrayToLinkedList(int[] arr){
        Node1 head = new Node1(arr[0]);
        Node1 mover=head;

        for(int i=1;i<arr.length;i++){
            Node1 temp= new Node1(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }
    static int lengthOfLinkedList(Node1 head){
        int count=0;
        Node1 temp=head;
        while(temp!=null){
            temp=temp.next;
            count++;
        }
        return count;
    }
    static boolean searchElementInLinkedList(Node1 head,int num){

        Node1 temp=head;
        while (temp!=null){
            if(temp.data==num){
                System.out.println("found");
                return true;
            }
            temp=temp.next;

        }
        return false;

    }
    static Node1 deleteHeadFromLinkedList(Node1 head){
        if(head==null) return head;
      //  Node1 temp=head;  //automatic garbage collection and free up memory
        head=head.next;

       return head;
    }

    static Node1 deleteLastElementFromLinkedList(Node1 head){
        if(head==null || head.next==null){
            return head;
        }
        Node1 temp=head;
        while (temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;

        return head;
    }
    static Node1 deleteKthElementFromLinkedList(Node1 head,int k){
        if(k==1){
            Node1 temp=head;
            temp=temp.next;
            return temp;
        }
        //we need to do prev.next= k.next

        int count=0;
        Node1 temp=head;
        Node1 prev=null;

        while (temp!=null){
            count++;
            if(k==count){
                prev.next=prev.next.next;
                break;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;

    }
}
public class ArrayToLinkedList {
    public static void main(String[] args) {
        int[] arr={1,3,4,20};
       Node1 head= Node1.arrayToLinkedList(arr);
        System.out.println(head.data);

        Node1 temp= head;
        while (temp!=null){
            System.out.print(temp.data+"  ");
            temp=temp.next;
        }

        int i = Node1.lengthOfLinkedList(head);
        System.out.println("Length is "+ i);

        boolean b = Node1.searchElementInLinkedList(head, 3);
        System.out.println(b);

        boolean b1 = Node1.searchElementInLinkedList(head, 8);
        System.out.println(b1);

        Node1 node1 = Node1.deleteHeadFromLinkedList(head);
        Node1 temp2=node1;
        while (temp2!=null){
            System.out.print(" "+temp2.data);
            temp2=temp2.next;
        }
        System.out.println("\nDeleted Last node\n");
        Node1 node2 = Node1.deleteLastElementFromLinkedList(head);
        Node1 temp3=node2;
        while (temp3!=null){
            System.out.print(" "+temp3.data);
            temp3=temp3.next;
        }
        System.out.println("\nDeleteKthElement\n");
        Node1 node3 = Node1.deleteKthElementFromLinkedList(head, 1);
        Node1 temp4=node3;
        while (temp4!=null){
            System.out.print(" "+temp4.data);
            temp4=temp4.next;

        }
    }
}
