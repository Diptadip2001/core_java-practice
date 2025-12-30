package com.jspider.string;

import java.util.Arrays;
import java.util.stream.Collectors;

public class EachWordCapitalize {
    public static String capitalize(String str) {
        char ch[] = str.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (i == 0 || (ch[i - 1] == ' ' && ch[i] != ' ')) {
                if (ch[i] >= 'a' && ch[i] <= 'z') {
                    ch[i] = (char) (ch[i] - 'a' + 'A');
                }
            } else {
                if (ch[i] >= 'A' && ch[i] <= 'Z') {
                    ch[i] = (char) (ch[i] - 'A' + 'a');
                }
            } 
        }
        return new String(ch);
    }

    public static void main(String[] args) {
        String str = "Ram is good";
//        str=str.toLowerCase();
//        String result=Arrays.stream(str.split(" ")).map(word->word.substring(0,word.length()-1)+Character.toUpperCase(word.charAt(word.length()-1))).collect(Collectors.joining(" "));
//        System.out.println(result);
        System.out.println(capitalize(str)); 
    }
}
