/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cch.so;

import static com.mycompany.cch.so.Estado.READY;
import static com.mycompany.cch.so.Estado.WAITING;
import static com.mycompany.cch.so.Estado.RUNNING;
import static com.mycompany.cch.so.Estado.FINISHED;

public class Processo implements Runnable{
    
    private final int p_id;
    private final int tempoChegada;
    private final int tempoExecucao;
    private int prioridade;
    private Estado estado;
    private ContadorCritico contador;
    private FilaProcessos filaEspera;
    private FilaProcessos filaFinalizados;
    
    public Processo(int id, int tempo_de_chegada, int tempo_de_execucao,
            int prioridade, ContadorCritico contador, FilaProcessos filaEspera, 
            FilaProcessos filaFinalizados){
        
        this.p_id = id;
        this.tempoChegada = tempo_de_chegada;
        this.tempoExecucao = tempo_de_execucao;
        this.prioridade = prioridade;
        this.estado = READY;
        this.contador = contador;
        this.filaEspera = filaEspera;
        this.filaFinalizados = filaFinalizados;
        
        
    }
    
    public int getPId(){
        return this.p_id;
    }
    
    public int getTempoChegada(){
        return this.tempoChegada;
    }
    
    public int getTempoExecucao(){
        return this.tempoExecucao;
    }
    
    public int getPrioridade(){
        return this.prioridade;
    }
    
    public void setPrioridade(int prioridade){
        this.prioridade = prioridade;
    }
    
    public Estado getEstado(){
        return this.estado;
    }
    
    public void setEstado(Estado estado){
        this.estado = estado;
    }

    @Override
    public void run() {
        
        this.estado = RUNNING;
        System.out.printf("P%d inciado.\n", this.p_id);
        
        for(int i = 0; i<this.tempoExecucao; i++){
            this.contador.incrementarValor();
        }
        
        try {
            Thread.sleep(this.tempoExecucao * 10);
        } catch (InterruptedException ex) {
            System.getLogger(Processo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        this.estado = FINISHED;
        try {
            
            this.filaFinalizados.inserir(this);
                                 
        } catch (InterruptedException ex) {
            System.getLogger(Processo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        System.out.printf("P%d encerrado apos %d iteracoes.\n", this.p_id, this.tempoExecucao);
        System.out.printf(
        "FINALIZADOS = %d\n",
        filaFinalizados.tam()
        );
    }
    
    
    
}
