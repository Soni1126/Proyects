/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package edu.ec.espoch.mavenproject1;
public class Mavenproject1 {

    public static void main(String[] args) {
        //int[] califi;
        //instaciar vector//
        //int[] calificaciones = {5,2,3,2,2};
       /* califi = new int[5];
        califi[0] = 10;
        califi[4]= 8;
        califi[3] =7;
        int[] sopi = new int[5];
        for(int i =0; i < califi.length; i++){ 
            System.out.println("elemtos"+ i +":"+ califi[i]);
        }
        */
       int[][]califica;
       califica = new int[2][3];
       califica[0][0]= 8;
       califica[0][1]= 6;
       for(int i = 0; i < 2; i++){
           for(int j= 0; i < 3; j++){
               System.out.println("elemento "+ "["+ i+"]"+"["+ j +"]"+":"+ califica);
           }
       }  
    }
}
