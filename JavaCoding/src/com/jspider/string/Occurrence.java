package com.jspider.string;

public class Occurrence{

  public static void main(String[] args) {
    String str = "aabbbcca";
    StringBuilder str2 = new StringBuilder();

    for (int i = 0; i < str.length(); i++) {
      char currentChar = str.charAt(i);
      int count = 1;

      for (int j = i + 1; j < str.length(); j++) {
        if (str.charAt(j) == currentChar) {
          count++;
           i++;
        } else {
          break;
        }
      }

      str2.append(currentChar).append(count);
    }

    System.out.println(str2.toString());
  }
}
