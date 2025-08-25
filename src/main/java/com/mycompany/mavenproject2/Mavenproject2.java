/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;

/**
 *
 * @author alfre
 */
public class Mavenproject2 {

     public static void main(String[] args ){
    int [][] m= {
    {10,20,30},
        {40,50,60},
        {70,80,90}
    };
     m [1][2]=200;
     for (int i = 0; i < m.length; i++) { 
         for (int j = 0; j < m[i].length; j++) { 
         System.out.print(m[i][j] + (j == m[i].length - 1 ? "" : " "));
      }
     System.out.println();
    }

      }
}
