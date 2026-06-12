/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cch.so;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author gusta
 */
public class CchSo {
    
    

    public static void main(String[] args) {
        
        //System.out.printf("Hello World!\n");
        
        System.out.printf("Este e um simulador de escalonamento de processos"
                + " que visa simular como o escalonador decide qual processo"
                + " executa em qual nucleo.\n"
                + " Os processos viram threads quando adentram o nucleo, simulando"
                + " paralelismo. \nTodos os processos tentam incrementar um"
                + " contador global de maneira quase que simultanea,"
                + " simulando concorrencia por zona critica\n"
                + " Os processos irao incrementar o contador de acordo com o tempo"
                + " de execucao que eles possuem.\n Esse tempo varia de 0 a 250 iteracoes.\n"
                + " Os processos passarao um tempo dormindo equivalente a seu"
                + " tempo de execucao, visando tornar a simulacao mais lenta e compreensivel a olhos humanos.\n"
                + " Para iniciar a simulacao, preciso que me informe:\n");
        
        Scanner scan = new Scanner(System.in);
        
        int quant_proc;
        int quant_nucleos;
        String tipoEscalonador = new String();
        
        ContadorCritico contador = new ContadorCritico(); // Representa a zona critica
        
        System.out.printf("Quantos processos voce deseja criar? Informe um valor inteiro positivo.\n");
        quant_proc = scan.nextInt();
        System.out.printf("Quantos nucleos voce deseja criar? Informe um valor inteiro positvo (informar 0 fara com que o simulador nunca termine.)\n");
        quant_nucleos = scan.nextInt();
        
        System.out.printf("Zona critica criada.\n");
        
        Random gerador = new Random();
        
        FilaProcessos filaPronto = new FilaProcessos();
        FilaProcessos filaEspera = new FilaProcessos();
        FilaProcessos filaFinalizados = new FilaProcessos();
        
        System.out.printf("Filas compartilhadas inicializadas.\n");
        
        Nucleo[] nucleos = new Nucleo[quant_nucleos];
        
        for(int i = 0; i<quant_nucleos; i++){
            nucleos[i] = new Nucleo();
        }
        
        System.out.printf("Nucleos inicializados.\n");
        
        scan.nextLine();
        
        System.out.printf("Que tipo de escalonador deve ser utilizado? Escolha"
                + " entre FIFO e SJF (Trabalho mais curto primeiro).\n");
        
        Escalonador escalonador;
        
        OUTER:
        while (true) {
            tipoEscalonador = scan.nextLine();
            tipoEscalonador = tipoEscalonador.toUpperCase();
            tipoEscalonador = tipoEscalonador.strip();
            switch (tipoEscalonador) {
                case "FIFO" -> {
                    escalonador = new EscalonadorFIFO(nucleos, filaPronto);
                    break OUTER;
                }
                case "SJF" -> {
                    escalonador = new EscalonadorSJF(nucleos, filaPronto);
                    break OUTER;
                }
                default -> System.out.printf("Tipo de escalonador invalido, Tente novamente.\n");
            }
        }
        
        Thread t_escalonador = new Thread(escalonador);
        t_escalonador.start();
        
        System.out.printf("Escalonador inicializado.\n");
        
        Processo[] p = new Processo[quant_proc];
        
        GeradorDeProcessos geradorProc = new GeradorDeProcessos(quant_proc, p, 
                filaPronto, filaEspera, filaFinalizados, contador);
        
        geradorProc.gerarProcessos();
        
        while(filaFinalizados.tam() < quant_proc){
            
        }
        
        escalonador.encerrar();
        try {
            t_escalonador.join();
        } catch (InterruptedException ex) {
            System.getLogger(CchSo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        
        System.out.printf("Resultado final do contador: %d\n", contador.getValor());
           
    }
}



