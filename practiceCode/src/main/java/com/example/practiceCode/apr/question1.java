package com.example.practiceCode.apr;

import java.util.ArrayList;

public class question1 {
    public static void main(String[] args) {
        String s1 = "2000";
        Integer num = 2000;
        String s2 = num.toString();
        System.out.println(s1==s2);
        System.out.println(s1.equals(s2));


        ArrayList<String> myList = new ArrayList<>();
        myList.add("kiwi");
        myList.add("apple");
        myList.add("banana");
   /*     for (String ele: myList)
        {
            System.out.println(ele);
            if(ele.equals("apple"))
            {
                myList.add("pineapple");
                System.out.println("inside if");
            }
        }
        */

        for(int i=0;i<myList.size();i++){
            System.out.println(myList.get(i));
            if(myList.get(i).equals("apple"))
            {
                myList.add("pineapple");
                System.out.println("inside if");
            }
        }
    }

    //kiwi apple inside if banana pineapple


}
