/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab6;

/**
 *
 * @author ntu-user
*/

class Shot2 extends Thread {
     
    @Override
    public void run()
    {
        for (int i = 0; i < 5; i++) {
            System.out.println("Shot");
            try {
                Thread.sleep(100);
            }
            catch (Exception e) {
            }
        }
    }
}
 
class Miss2 extends Thread {
 
    @Override
    public void run()
    {
        for (int i = 0; i < 5; i++) {
            System.out.println("Miss");
            try {
                Thread.sleep(100);
            }
            catch (Exception e) {
            }
        }
    }
}
 
public class Ex4 {
 
    public static void main(String[] args)
    {
        Shot2 s2 = new Shot2();
        s2.start();
        
        Miss2 m2 = new Miss2();
        m2.start();
    }
}
