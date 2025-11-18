package com.mycompany.prjrpg_bd.menus;

import com.mycompany.prjrpg_bd.bo.PersonagemBO;
import com.mycompany.prjrpg_bd.models.Personagem;
import java.util.ArrayList;
import java.util.Scanner;

public class MenuPersonagem
{
    Scanner sc = new Scanner(System.in);
    PersonagemBO pbo = new PersonagemBO();
    
    public void menuP()
    {
        int opcaoP = -1;
        
        while(opcaoP != 0)
        {
            System.out.println("\n********** MENU DE PERSONAGENS **********");
            System.out.println("Escolha uma opcao:");
            System.out.println("1 - Criar personagem");
            System.out.println("2 - Editar Personagem");
            System.out.println("3 - Excluir Personagem");
            System.out.println("4 - Listar Todos os Personagens");
            System.out.println("5 - Buscar Personagem por ID");
            System.out.println("0 - Retornar");
            opcaoP = sc.nextInt();
            sc.nextLine();
            
            switch(opcaoP)
            {
                case 0:
                    System.out.println("Retornando ao menu principal...\n");
                    break;
                
                case 1:
                    criarPersonagem();
                    break;
            }
        }
    }
    
    public void criarPersonagem()
    {
        Personagem novoPersonagem = new Personagem();
                    
        System.out.println("--------- NOVO PERSONAGEM ---------");
        System.out.println("Nome: ");
        novoPersonagem.setNome(sc.nextLine());
        System.out.println("Raca: ");
        novoPersonagem.setRaca(sc.nextLine());
        System.out.println("Pontos de vida: ");
        novoPersonagem.setVida(sc.nextInt());
        sc.nextLine();
        System.out.println("Pontos de mana: ");
        novoPersonagem.setMana(sc.nextInt());
        sc.nextLine();
        novoPersonagem.setClasse(null);
        novoPersonagem.setHabilidades(new ArrayList<>());
        
        pbo.salvarPersonagem(novoPersonagem);
    }
    
    public void adicionarClasse()
    {
        System.out.println("************ ADICIONANDO CLASSE ************");
        
        //Usa o metodo de MenuClasse para mostrar classes ao usuario
        MenuClasse mc = new MenuClasse();
        mc.listarClasses();
        
        System.out.println("Digite o ID da classe desejada: ");
        int id = sc.nextInt();
        sc.nextLine();
        
    }
}
