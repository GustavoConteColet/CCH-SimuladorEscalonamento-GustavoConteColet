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
public class EscalonadorSJF extends Escalonador{
    
    private FilaProcessos filaProntos;

    private Nucleo[] nucleos;

    private Semaphore nucleosLivres;

    //private volatile boolean ativo = true;

    public EscalonadorSJF(
            Nucleo[] nucleos,
            FilaProcessos filaProntos){

        this.nucleos = nucleos;
        this.filaProntos = filaProntos;

        nucleosLivres =
            new Semaphore(
                nucleos.length
            );
    }

    //@Override
    //public void encerrar(){
//
       // ativo = false;
    //}

    @Override
    public void run(){

        while(ativo){

            try{

                Processo p =
                    filaProntos
                        .removerMenorTempoExecucao();

                if(p == null){

                    Thread.sleep(50);
                    continue;
                }

                nucleosLivres.acquire();

                Nucleo livre = null;

                while(livre == null){

                    for(Nucleo n : nucleos){

                        if(n.livre()){

                            livre = n;
                            break;
                        }
                    }

                    if(livre == null){

                        Thread.sleep(1);
                    }
                }

                livre.executar(
                    p,
                    nucleosLivres
                );

            }
            catch(
                InterruptedException e
            ){

                return;
            }
        }
    }
    
}
