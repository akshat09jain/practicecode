package com.example.practiceCode.apr.StudentApp.code;

import java.util.Stack;

public class StackUsingArray {
    int top=-1;
    int size=10;
    int arr[]= new int[size];

    public static void main(String[] args) {

        StackUsingArray stack = new StackUsingArray();
        stack.peek();

        stack.push(1);
        stack.push(9);
        stack.peek();
        stack.display();

        stack.push(3);
        stack.push(8);
        stack.display();


        stack.peek();

        stack.pop();
        stack.peek();
        stack.display();

    }

    private void display() {

        for(int i=0;i<=top;i++){
            System.out.print(" "+arr[i]);
        }
        System.out.println();
    }

    private void pop() {
        if(top==-1){
            System.out.println("Stack is empty");
        }
        else {
            top--;
        }
    }

    private void peek() {
        if(top==-1){
            System.out.println("Stack is empty");
        }
        else{
            System.out.println(arr[top]);
        }
    }

    private void push(int i) {
        if(top==size-1){
            System.out.println("Stack overflow");
        }
        else {
            top++;
            arr[top] = i;
        }
    }

}
