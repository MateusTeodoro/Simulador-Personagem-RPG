package com.mycompany.prjrpg_bd.menus;

import com.mycompany.prjrpg_bd.bo.ClasseBO;
import com.mycompany.prjrpg_bd.models.Classe;
import java.util.List;
import java.util.Scanner;

public class MenuClasse 
{
    Scanner sc = new Scanner(System.in);
    ClasseBO cbo = new ClasseBO();
    
    public void menuC()
    {
        int opcaoC = -1;
        
        while(opcaoC != 0)
        {
            System.out.println("\n********** MENU DE CLASSES **********\n");
            System.out.println("Escolha uma opcao:\n");
            System.out.println("1 - Criar Classe");
            System.out.println("2 - Editar Classe");
            System.out.println("3 - Excluir Classe");
            System.out.println("4 - Listar Classes");
            System.out.println("5 - Buscar Classe por ID");
            System.out.println("0 - Retornar");
            opcaoC = sc.nextInt();
            sc.nextLine();
            
            switch(opcaoC)
            {
                case 0:
                    System.out.println("Retornando ao menu principal...\n");
                    break;
                
                case 1:
                    criarClasse();
                    break;
                    
                case 2:
                    editarClasse();
                    break;
                    
                case 3:
                    excluirClasse();
                    break;
                    
                case 4:
                    listarClasses();
                    break;
                    
                case 5:
                    buscarClasse();
                    break;
                    
                default:
                    System.out.println("Opcao invalida!\n");
            }
        }
    }
    
    public void criarClasse()
    {
        Classe novaClasse = new Classe();
                    
        System.out.println("------ NOVA CLASSE ------\n");
        System.out.println("Nome: ");
        novaClasse.setNome(sc.nextLine());
        System.out.println("Descricao da classe: ");
        novaClasse.setDescricao(sc.nextLine());
        System.out.println("Papel: ");
        novaClasse.setPapel(sc.nextLine());
        cbo.salvarClasse(novaClasse);
    }
    
    public void editarClasse()
    {
        System.out.println("------ EDITAR CLASSE ------\n");
        System.out.println("Digite o ID da classe a ser editada: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        Classe c = cbo.getClasse(id);
        
        if(c == null)
        {
            System.out.println("Classe nao foi encontrada!");
            return;
        }
        
        System.out.println("Nome atual: " + c.getNome());
        System.out.print("Novo nome (ou enter para manter): ");
        String nome = sc.nextLine();
        if (!nome.isEmpty()) c.setNome(nome);
        
        System.out.println("Descricao atual: " + c.getDescricao());
        System.out.print("Nova descricao (ou enter para manter): ");
        String descricao = sc.nextLine();
        if (!descricao.isEmpty()) c.setDescricao(descricao);
        
        System.out.println("Papel atual: " + c.getPapel());
        System.out.print("Novo papel (ou enter para manter): ");
        String papel = sc.nextLine();
        if (!papel.isEmpty()) c.setPapel(papel);
        
        cbo.editarClasse(c);
    }
    
    public void excluirClasse()
    {
        System.out.println("------ EXCLUIR CLASSE ------\n");
        System.out.println("Digite o ID da classe a ser excluida: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        cbo.excluirClasse(id);
    }
    
    public void listarClasses()
    {
        List<Classe> listaClasses = cbo.getClasses();
        
        if(listaClasses.isEmpty())
        {
            System.out.println("Nenhuma classe salva no banco!\n");
        }
        
        else
        {
            System.out.println("\n------------- LISTA DE CLASSES -------------\n");
            
            for (Classe c : listaClasses) 
            {
                System.out.println("-----------------------------------");
                System.out.println("ID: " + c.getId_classe());
                System.out.println("Nome: " + c.getNome());
                System.out.println("Descricao: " + c.getDescricao());
                System.out.println("Papel: " + c.getPapel());
            }
        }
    }
    
    public void buscarClasse()
    {
        System.out.println("------ BUSCANDO UMA CLASSE ------\n");
        System.out.println("Digite o ID da classe a ser procurada: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        Classe c = cbo.getClasse(id);
        
        if(c == null)
        {
            System.out.println("Classe nao foi encontrada!");
            return;
        }
        
        else
        {
            System.out.println("-----------------------------------");
            System.out.println("ID: " + c.getId_classe());
            System.out.println("Nome: " + c.getNome());
            System.out.println("Descricao: " + c.getDescricao());
            System.out.println("Papel: " + c.getPapel());
        }
    }
}
