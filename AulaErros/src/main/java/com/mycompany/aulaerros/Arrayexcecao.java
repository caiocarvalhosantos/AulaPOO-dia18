/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aulaerros;

/**
 *
 * @author Aluno
 */
public class Arrayexcecao {
    int [] algarismos = {1,1 , 3, 4, 5};
    
    public void retorno() {
        
        try {
            System.out.println(algarismos[6]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ESSE VALOR ESTA FORA DOS LIMITES DO ARRAY");
        }
        finally {
            System.out.println("TESTE DE EXCEÇÃO FINALIZADO");
        }
    }
}