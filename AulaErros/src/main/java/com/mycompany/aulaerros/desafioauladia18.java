/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aulaerros;
import java.util.Scanner;
/**
 *
 * @author Aluno
 */
public class desafioauladia18 {
    public void validaerIdadae() {
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("Insirea seu nome: ");
        String nome =leitor.toString();
        System.out.println("Insira sua idade: ");
        int idade = leitor.nextInt();
        
        if (idade<18) {
            throw new IllegalArgumentException("ERRO! O PROGRAMA É PROIBIDO PARA MENORES!:");
        }
        else {
            System.out.println("Seu nome é: " + nome + " e sua idade é: " + idade);          
        }
    }
}
