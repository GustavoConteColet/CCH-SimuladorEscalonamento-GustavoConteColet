/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cch.so;

import java.util.concurrent.Semaphore;

/**
 *
 * @author gusta
 */
public class Nucleo {
    
    private Thread processoAtual;
    

    

    public synchronized boolean livre(){
        return processoAtual == null ||
               !processoAtual.isAlive();
    }

    public synchronized void executar(
            Processo processo, Semaphore semaforo) {

       Thread t = new Thread(() -> {

        processo.run();

        semaforo.release();

    });

    processoAtual = t;

    t.start();
    
}
}
