/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab6;

/**
 *
 * @author ntu-user
 */

import java.util.Random;

class Shot3 extends Thread {
    Random rand = new Random();
 
    @Override
    public void run()
    {
        for (int i = 0; i < 5; i++) {
            int rand_int = rand.nextInt(50,200);
            System.out.println("Shot");
            try {
                Thread.sleep(rand_int);
            }
            catch (InterruptedException e) {
            }
        }
    }
}
 
class Miss3 extends Thread {
    Random rand2 = new Random();
 
    @Override
    public void run()
    {
        for (int i = 0; i < 5; i++) {
            int rand_int2 = rand2.nextInt(50,200);
            System.out.println("Miss");
            try {
                Thread.sleep(rand_int2);
            }
            catch (InterruptedException e) {
            }
        }
    }
}
 
public class Ex5 {
 
    public static void main(String[] args)
    {
        Shot3 s2 = new Shot3();
        s2.start();
        
        Miss3 m2 = new Miss3();
        m2.start();
    }
}
