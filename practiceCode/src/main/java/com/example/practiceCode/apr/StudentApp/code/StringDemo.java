package com.example.practiceCode.apr.StudentApp.code;

import java.util.List;

public class StringDemo {
    public static void main(String[] args) {

      /*  String s ="A man, a plan, a canal: Panama";

        String lowerCase = s.replace(" ", "").replace(":", "").replace(",", "").toLowerCase();
        System.out.println(lowerCase);
        StringBuilder sb = new StringBuilder(lowerCase);
        sb.reverse();
        System.out.println(sb.toString().equals(lowerCase));
        int [] arr ={1,2};
       // arr.length()
        System.out.println(9/2);*/

        String s ="leetcode";
        String news =s;
        List<String> wordDict =List.of("leet","code");

        for(int i=0;i<wordDict.size();i++){

            if(s.contains(wordDict.get(i))){
                news = news.replace(wordDict.get(i), "");
            }
        }
        System.out.println(news);
        if(news.length()==0)
            System.out.println(true);
        else
            System.out.println(false);

    }
    }
