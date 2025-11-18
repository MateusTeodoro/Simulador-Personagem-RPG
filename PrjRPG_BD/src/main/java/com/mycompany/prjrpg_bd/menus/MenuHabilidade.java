package com.mycompany.prjrpg_bd.menus;

import com.mycompany.prjrpg_bd.bo.HabilidadeBO;
import com.mycompany.prjrpg_bd.models.Habilidade;
import java.util.List;
import java.util.Scanner;

public class MenuHabilidade
{
    Scanner sc = new Scanner(System.in);
    HabilidadeBO hbo = new HabilidadeBO();
    
    public void menuH()
    {
        int opcaoH = -1;
        
        while(opcaoH != 0)
        {
            System.out.println("\n********** MENU DE HABILIDADES **********\n");
            System.out.println("Escolha uma opcao:\n");
            System.out.println("1 - Criar Habilidade");
            System.out.println("2 - Editar Habilidade");
            System.out.println("3 - Excluir Habilidade");
            System.out.println("4 - Listar Habilidades");
            System.out.println("5 - Buscar Habilidade por ID");
            System.out.println("0 - Retornar");
            opcaoH = sc.nextInt();
            sc.nextLine();
            
            switch(opcaoH)
            {
                case 0:
                    System.out.println("Retornando ao menu principal...\n");
                    break;
                
                case 1:
                    criarHabilidade();
                    break;
                    
                case 2:
                    editarHabilidade();
                    break;
                    
                case 3:
                    excluirHabilidade();
                    break;
                    
                case 4:
                    listarHabilidades();
                    break;
                    
                case 5:
                    buscarHabilidade();
                    break;
                    
                default:
                    System.out.println("Opcao invalida!\n");
            }
        }
    }
    
    public void criarHabilidade()
    {
        Habilidade novaHabilidade = new Habilidade();
        
        System.out.println("------ NOVA HABILIDADE ------\n");
        System.out.println("Nome: ");
        novaHabilidade.setNome(sc.nextLine());
        System.out.println("Tipo: ");
        novaHabilidade.setTipo(sc.nextLine());
        System.out.println("Descricao da habilidade: ");
        novaHabilidade.setDescricao(sc.nextLine());
        System.out.println("Nivel requerido: ");
        novaHabilidade.setNivel(sc.nextInt());
        sc.nextLine();
        hbo.salvarHabilidade(novaHabilidade);
    }
    
    public void editarHabilidade()
    {
        System.out.println("------ EDITAR HABILIDADE ------\n");
        System.out.println("Digite o ID da habilidade a ser editada: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        Habilidade h = hbo.getHabilidade(id);
        
        if(h == null)
        {
            System.out.println("Habilidade nao encontrada!\n");
            return;
        }
        
        System.out.println("Nome atual: " + h.getNome());
        System.out.print("Novo nome (ou enter para manter): ");
        String nome = sc.nextLine();
        if (!nome.isEmpty()) h.setNome(nome);
        
        System.out.println("Tipo atual: " + h.getTipo());
        System.out.print("Novo tipo (ou enter para manter): ");
        String tipo = sc.nextLine();
        if (!tipo.isEmpty()) h.setTipo(tipo);
        
        System.out.println("Descricao atual: " + h.getDescricao());
        System.out.print("Nova descricao (ou enter para manter): ");
        String descricao = sc.nextLine();
        if (!descricao.isEmpty()) h.setDescricao(descricao);
        
        System.out.println("Nivel atual: " + h.getNivel());
        System.out.print("Novo nivel (ou enter para manter): ");
        String valor = sc.nextLine().trim();
        
        if(!valor.isEmpty())
        {
            int nivel = Integer.parseInt(valor);
            h.setNivel(nivel);
        }
        
        hbo.editarHabilidade(h);
    }
    
    public void excluirHabilidade()
    {
        System.out.println("------ EXCLUIR HABILIDADE ------\n");
        System.out.println("Digite o ID da habilidade a ser excluida: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        hbo.excluirHabilidade(id);
    }
    
    public void listarHabilidades()
    {
        List<Habilidade> listaHabilidades = hbo.getHabilidades();
        
        if(listaHabilidades.isEmpty())
        {
            System.out.println("Nenhuma habilidade salva no banco!\n");
        }
        
        else
        {
            System.out.println("\n------------- LISTA DE HABILIDADES -------------\n");
            
            for (Habilidade h : listaHabilidades) 
            {
                System.out.println("-----------------------------------");
                System.out.println("ID: " + h.getId_habilidade());
                System.out.println("Nome: " + h.getNome());
                System.out.println("Tipo: " + h.getTipo());
                System.out.println("Descricao: " + h.getDescricao());
                System.out.println("Nivel: " + h.getNivel());
            }
        }
    }
    
    public void buscarHabilidade()
    {
        System.out.println("------ BUSCANDO UMA HABILIDADE ------\n");
        System.out.println("Digite o ID da habilidade a ser procurada: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        Habilidade h = hbo.getHabilidade(id);
        
        if(h == null)
        {
            System.out.println("Habilidade nao foi encontrada!\n");
            return;
        }
        
        else
        {
            System.out.println("-----------------------------------");
            System.out.println("ID: " + h.getId_habilidade());
            System.out.println("Nome: " + h.getNome());
            System.out.println("Tipo: " + h.getTipo());
            System.out.println("Descricao: " + h.getDescricao());
            System.out.println("Nivel: " + h.getNivel());
        }
    }
}
