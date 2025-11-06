/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula15;

/**
 *
 * @author 1jean
 */
import java.util.Scanner;

public class VerificadorExpressoesApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Verificador de Expressões Matemáticas ---");
        System.out.println("Digite a expressão (ou 'sair' para terminar):");

        while (true) {
            System.out.print("\nExpressão: ");
            String expressao = scanner.nextLine();

            if (expressao.equalsIgnoreCase("sair")) {
                break;
            }

            
            if (verificar(expressao)) {
                System.out.println("Resultado: CORRETO");
            } else {
                System.out.println("Resultado: INCORRETO");
            }
        }
        scanner.close();
        System.out.println("Programa encerrado.");
    }

    
    public static boolean verificar(String expressao) {
        PilhaDinamica pilha = new PilhaDinamica();

        
        for (char c : expressao.toCharArray()) {
            
            
            if (c == '(' || c == '[' || c == '{') {
                pilha.push(c);
            
            
            } else if (c == ')' || c == ']' || c == '}') {
                
                
                if (pilha.isEmpty()) {
                    return false; 
                }

                
                char topo = pilha.pop();

                
                if (!isParCorrespondente(topo, c)) {
                    return false; 
                }
            }
            
        }

        
        return pilha.isEmpty();
    }

    
    private static boolean isParCorrespondente(char abertura, char fechamento) {
        return (abertura == '(' && fechamento == ')') ||
               (abertura == '[' && fechamento == ']') ||
               (abertura == '{' && fechamento == '}');
    }
}
