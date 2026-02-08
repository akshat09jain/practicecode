package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Stack;

public class ValidParenthesis {
    public static void main(String[] args) {
        String s= "(]";
        Stack<Character> stack = new Stack<Character>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='{' ||s.charAt(i)=='(' ||s.charAt(i)=='['){
                stack.push(s.charAt(i));
            }
            else {
                if (stack.isEmpty()) {
                    System.out.println("stack is empty");
                } else {
                    int pop = stack.pop();

                    if (pop == '{' && s.charAt(i) == '}' || pop == '[' && s.charAt(i) == ']'
                            || pop == '(' && s.charAt(i) == ')') {
                      //  stack.pop();
                    }
                    else {
                        System.out.println("not matching");
                    }
                }
            }
        }

        System.out.println(stack.isEmpty());
    }
}
