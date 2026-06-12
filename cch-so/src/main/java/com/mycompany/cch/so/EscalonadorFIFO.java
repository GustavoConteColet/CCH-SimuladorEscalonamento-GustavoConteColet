/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cch.so;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

/**
 *
 * @author gusta
 */
public class EscalonadorFIFO extends Escalonador {
    
    private FilaProcessos filaProntos;
    
    //private volatile boolean ativo = true;

    private Nucleo[] nucleos;

    private Semaphore nucleosLivres;
    
    //private int escalonados = 0;

    public EscalonadorFIFO(
            Nucleo[] nucleos,
            FilaProcessos filaProntos){

        this.nucleos = nucleos;
        this.filaProntos = filaProntos;

        nucleosLivres =
            new Semaphore(nucleos.length);
    }

    

    
    //@Override
    //public void encerrar(){
        //this.ativo = false;
    //}

    @Override
    public void run() {
        
        while(ativo) {

        try {

            Processo p = filaProntos.remover();

            if(p == null) {
                continue;
            }

            // Espera até existir um núcleo livre
            nucleosLivres.acquire();
            
            

            // Procura um núcleo disponível
            Nucleo nucleoLivre = null;
            
            while(nucleoLivre == null){

            for(Nucleo n : nucleos) {

                if(n.livre()) {

                    nucleoLivre = n;
                    break;
                }
            }
            
            
            if(nucleoLivre == null){

                Thread.sleep(1);        
            }
            }    

            //escalonados++;

            //System.out.printf(
                //"Escalonados = %d\n",
                //escalonados
            //);

            nucleoLivre.executar(
                p,
                nucleosLivres
            );

        } catch(InterruptedException e) {

            return;
        }
    }
        
    }
    
}
