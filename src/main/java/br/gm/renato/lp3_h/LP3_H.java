/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.gm.renato.lp3_h;

import java.util.Scanner;

/**
 *
 * @author DIGM1A
 */
public class LP3_H {

    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int b;
        int e;
        int acc = 1;
        
        System.out.println("Digite um valor apra a base:");
        b = teclado.nextInt();
        
        System.out.println("Digite um valor apra a expoente:");
        e = teclado.nextInt();
       
        for(int i = 0; i < e; i++){
            acc = acc * b;
        }
        System.out.println(acc);
      
        }
        
    }

