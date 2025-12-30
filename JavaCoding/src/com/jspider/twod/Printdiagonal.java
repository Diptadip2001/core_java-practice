package com.jspider.twod;

public class Printdiagonal {

    public static void main(String[] args) {
        
        int a[][] = {{2, 20, 30}, {40, 50, 60}, {70, 80, 90}};
        int psum = 0;
        int ssum = 0;

        
        for (int i = 0; i < a.length; i++) {
            
            for (int j = 0; j < a[i].length; j++) {
               
                if (i == j) {
                    psum += a[i][j];
                }
             
                if (i + j == a.length - 1) {
                    ssum += a[i][j];
                }
            }
        }

        
        System.out.print( psum + " " + ssum);
    }
}
