package com.example.practiceCode.apr;

public class StringInternDemo {


        public static void main(String[] args) {
            String a = new String("java");
            String b = "java";
            String c = a.intern();

            System.out.println(a == b); // false — different references
            System.out.println(b == c); // true — both point to pool
            System.out.println(a==b);
            System.out.println(a==c);
        }


}
