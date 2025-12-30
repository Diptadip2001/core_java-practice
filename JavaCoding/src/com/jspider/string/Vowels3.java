package com.jspider.string;

public class Vowels3 {
    // Method to count vowels in a string
    public static int countVowels(String str) {
        int count = 0;
        for (char ch : str.toCharArray()) {
            if ("aeiouAEIOU".indexOf(ch) != -1) { 
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String str = "Ram is good";
        char ch[] = str.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            String word = ""; 
          
            while (i < ch.length && ch[i] != ' ') {
                word = word + ch[i];
                i++;
            }
            int count = countVowels(word); 
            System.out.println(word + " - " + count);
        }
    }
}
