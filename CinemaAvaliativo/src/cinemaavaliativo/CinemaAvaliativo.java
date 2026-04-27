/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cinemaavaliativo;

import java.util.Scanner;

/**
 *
 * @author 326128330
 */
public class CinemaAvaliativo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
       

class Cinema {
   int[][] assentos = new int[6][8];

    public void reservarAssento
    (int fileira, int assento){
        if (fileira >= 1 && fileira <= 6 && assento >= 1 && assento <= 8) {
            if (assentos[fileira - 1][assento - 1] == 0) {
                assentos[fileira - 1][assento - 1] = 1;
                System.out.println("Assento reservado!");
            } else {
                System.out.println("Erro: Assento ocupado.");
            }
        } else {
            System.out.println("Erro: Posição inválida.");
        }
    }

    public void cancelarReserva
    (int fileira, int assento){
        if (fileira >= 1 && fileira <= 6 && assento >= 1 && assento <= 8) {
            if (assentos[fileira - 1][assento - 1] == 1) {
                assentos[fileira - 1][assento - 1] = 0;
                System.out.println("Reserva cancelada!");
            } else {
                System.out.println("Erro: Assento já está livre.");
            }
        }
    }

    public void exibirMapa() {
        for (int i = 0; i < 6; i++) {
            System.out.print("Fileira " + (i + 1) + ": ");
            for (int j = 0; j < 8; j++) {
                System.out.print(assentos[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void exibirEstatisticas() {
        int ocupados = 0;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 8; j++) {
                if (assentos[i][j] == 1) ocupados++;
            }
        }
        int total = 48;
        System.out.println("Livres: " + (total - ocupados));
        System.out.println("Ocupados: " + ocupados);
        System.out.printf("Percentual: %.2f%%%n", (double) ocupados / total * 100);
    }
}

        
        Cinema cinema = new Cinema();
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n1.Reservar 2.Cancelar 3.Mapa 4.Estatisticas 5.Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("Fileira e assento: ");
                cinema.reservarAssento(sc.nextInt(), sc.nextInt());
                 if (opcao == 5) {
                System.out.print("Fileira e assento: ");
                cinema.reservarAssento(sc.nextInt(), sc.nextInt());
            } else if (opcao == 2) {
                System.out.print("Fileira e assento: ");
                cinema.cancelarReserva(sc.nextInt(), sc.nextInt());
            } else if (opcao == 3) {
                cinema.exibirMapa();
            } else if (opcao == 4) {
                cinema.exibirEstatisticas();
            }
        }
        sc.close();
    }
}

        
      
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        // TODO code application logic here
    }
    
}
