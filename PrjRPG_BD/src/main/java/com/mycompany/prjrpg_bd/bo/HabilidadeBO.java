package com.mycompany.prjrpg_bd.bo;

import com.mycompany.prjrpg_bd.dao.HabilidadeDAO;
import com.mycompany.prjrpg_bd.models.Habilidade;
import java.util.List;

public class HabilidadeBO 
{
    private HabilidadeDAO hdao;
    
    public HabilidadeBO()
    {
        hdao = new HabilidadeDAO();
    }
    
    public void salvarHabilidade(Habilidade habilidade)
    {
        if(habilidade.getNome() == null || habilidade.getNome().equals("") ||
           habilidade.getTipo() == null || habilidade.getTipo().equals("") ||
           habilidade.getDescricao() == null || habilidade.getDescricao().equals("") ||
           habilidade.getNivel() <= 0)
        {
            System.out.println("E necessario preencher todos os campos!\n");
        }
        
        else
        {
            hdao.salvar(habilidade);
        }
    }
    
    public void editarHabilidade(Habilidade habilidade)
    {
        if(habilidade.getId_habilidade()<= 0)
        {
            System.out.println("ID da habilidade invalido!\n");
        }
        
        else
        {
            boolean sucesso = hdao.editar(habilidade);
            
            if (sucesso)
            {
                System.out.println("\nA habilidade foi editada com sucesso!\n");
            }
        }
    }
    
    public void excluirHabilidade(int id)
    {
        Habilidade h = new Habilidade();
        h.setId_habilidade(id);
        
        int verif = hdao.excluir(h);
        
        if (verif > 0)
        {
            System.out.println("Habilidade excluida com sucesso!\n");
        }
        
        else
        {
            System.out.println("Nenhuma habilidade foi encontrada com esse ID.\n");
        }
    }
    
    public List<Habilidade> getHabilidades()
    {
        return hdao.getHabilidades();
    }
    
    public Habilidade getHabilidade(int id)
    {
        return hdao.getHabilidade(id);
    }
}
