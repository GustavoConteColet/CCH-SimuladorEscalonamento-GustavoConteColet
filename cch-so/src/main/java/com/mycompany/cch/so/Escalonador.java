/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cch.so;

/**
 *
 * @author gusta
 */
public abstract class Escalonador implements Runnable {
    
    protected volatile boolean ativo = true;

    public void encerrar(){

        ativo = false;
    }
    
}
