/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cch.so;


public class ContadorCritico {
    
    private int valor = 0;
    
    public synchronized int incrementarValor(){
        valor++;
        return valor;
    }
    
    public synchronized int getValor(){
        return this.valor;
    }
    
}
