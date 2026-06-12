
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cch.so;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author gusta
 */
public class FilaProcessos {
    
    private BlockingQueue<Processo> fila = new LinkedBlockingQueue<>();
    
    public void inserir(Processo p)throws InterruptedException{
        fila.put(p);
    }
    
    public Processo remover()throws InterruptedException{
        return fila.poll(
            500,
            TimeUnit.MILLISECONDS);
    }
    
    public synchronized boolean vazia(){
        return fila.isEmpty();
    }
    
    public int tam(){
        return this.fila.size();
    }
    
    public synchronized Processo removerMenorTempoExecucao() {

        Processo menor = null;

        for(Processo p : fila) {

            if(menor == null) {

                menor = p;
                continue;
            }

            if(p.getTempoExecucao() <
               menor.getTempoExecucao()) {

                menor = p;
            }

            else if(
                (p.getTempoExecucao()== menor.getTempoExecucao())
                                    &&
                (p.getTempoChegada() < menor.getTempoChegada())
            ) {

                
                menor = p;
            }
        }

        if(menor != null) {

            fila.remove(menor);
        }

        return menor;
    }
    
}
