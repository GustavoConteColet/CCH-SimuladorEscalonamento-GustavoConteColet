/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cch.so;

import java.util.Random;

/**
 *
 * @author gusta
 */
public class GeradorDeProcessos {
    
    private int quant_proc;
    private Processo[] p;
    private FilaProcessos filaPronto;
    private FilaProcessos filaEspera;
    private FilaProcessos filaFinalizados;
    private ContadorCritico contador;
    Random gerador;
    
    public GeradorDeProcessos(int quant_proc, Processo[] p, FilaProcessos 
            filaPronto, FilaProcessos filaEspera, FilaProcessos filaFinalizados, 
            ContadorCritico contador){
        
        this.quant_proc = quant_proc;
        this.p = p;
        this.filaPronto = filaPronto;
        this.filaEspera = filaEspera;
        this.filaFinalizados = filaFinalizados;
        this.contador = contador;
        this.gerador = new Random();
        
    }
    
    public void gerarProcessos(){
        
        System.out.printf("Inicializando criacao de processos.\n");
        
        // O id do processo e seu tempo de chegada sao de acordo com a iteracao na qual eles foram criados.
        // O tempo de execucao e a prioridade deles sao definidos de forma aleatória.
        
        for(int i = 0; i<quant_proc; i++){
            p[i] = new Processo(i, i, (gerador.nextInt(50) + 1) * 5, gerador.nextInt(100), contador,
            filaEspera, filaFinalizados);
            try {
                filaPronto.inserir(p[i]);
            } catch (InterruptedException ex) {
                System.out.printf("ERRO!\n");
                System.getLogger(CchSo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        
        System.out.printf("Todos os processos foram criados.\n");
        
    }
    
  
    
}
