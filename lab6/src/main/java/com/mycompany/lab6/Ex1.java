/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.lab6;

/**
 *
 * @author ntu-user
 */
class MyThread1 extends Thread {
    public void run()
    {
        System.out.println("Thread1 is running");
    }
    
}
 
class MyThread2 extends Thread {

    public void run()
    {

        System.out.println("Thread2 is running");
    }
}

public class Ex1 {

    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        t1.start();
        
        MyThread2 t2 = new MyThread2();
        t2.start();
    }
}
