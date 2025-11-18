package com.mycompany.prjrpg_bd.bo;

import com.mycompany.prjrpg_bd.dao.ClasseDAO;
import com.mycompany.prjrpg_bd.models.Classe;
import java.util.List;

public class ClasseBO
{
    private ClasseDAO cdao;
    
    public ClasseBO()
    {
        cdao = new ClasseDAO();
    }
    
    public void salvarClasse(Classe classe)
    {
        if(classe.getNome() == null || classe.getNome().equals("") ||
           classe.getDescricao() == null || classe.getDescricao().equals("") ||
           classe.getPapel() == null || classe.getPapel().equals(""))
        {
            System.out.println("E necessario preencher todos os campos!");
        }
        
        else
        {
            cdao.salvar(classe);
        }
    }
    
    public void editarClasse(Classe classe)
    {
        if(classe.getId_classe() <= 0)
        {
            System.out.println("ID da classe invalido!\n");
        }
        
        else
        {
            boolean sucesso = cdao.editar(classe);
            
            if (sucesso)
            {
                System.out.println("A classe foi editada com sucesso!\n");
            }
        }
    }
    
    public void excluirClasse(int id)
    {
        Classe c = new Classe();
        c.setId_classe(id);
        
        int verif = cdao.excluir(c);
        
        if (verif > 0)
        {
            System.out.println("Classe excluida com sucesso!\n");
        }
        
        else
        {
            System.out.println("Nenhuma classe foi encontrado com esse ID.\n");
        }
    }
    
    // Método para listar todos as classes
    public List<Classe> getClasses()
    {
        return cdao.getClasses();
    }
    
    // Método para buscar uma classe por ID
    public Classe getClasse(int id)
    {
        return cdao.getClasse(id);
    }
}
