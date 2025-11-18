package com.mycompany.prjrpg_bd.menus;

import java.util.Scanner;

public class MenuPrincipal
{
    public static void criarMenu()
    {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;
        
        while(opcao != 0)
        {
            System.out.println("\n********** MENU DE PERSONAGENS RPG **********\n");
            System.out.println("Bem-vindo ao sistema de criacao de personagens RPG!\n");
            System.out.println("Escolha uma opcao:\n");
            System.out.println("1 - Menu de Personagem");
            System.out.println("2 - Menu de Classes");
            System.out.println("3 - Menu de Habilidades");
            System.out.println("0 - Encerrar programa");
            opcao = sc.nextInt();
            sc.nextLine();
            
            switch(opcao)
            {
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                    
                case 1:
                    MenuPersonagem mp = new MenuPersonagem();
                    mp.menuP();
                    break;
                    
                case 2:
                    MenuClasse mc = new MenuClasse();
                    mc.menuC();
                    break;
                
                case 3:
                    MenuHabilidade mh = new MenuHabilidade();
                    mh.menuH();
                    break;
                
                default:
                    System.out.println("Opcao invalida!");
            }
        }
    }
}
