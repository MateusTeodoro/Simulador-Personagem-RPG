package com.mycompany.prjrpg_bd.bo;

import com.mycompany.prjrpg_bd.dao.PersonagemDAO;
import com.mycompany.prjrpg_bd.models.Personagem;

public class PersonagemBO 
{
    private PersonagemDAO pdao;
    
    public PersonagemBO()
    {
        pdao = new PersonagemDAO();
    }
    
    public void salvarPersonagem(Personagem personagem)
    {
        if(personagem.getNome() == null || personagem.getNome().equals("") ||
           personagem.getRaca() == null || personagem.getRaca().equals("") ||
           personagem.getVida() <= 0 || personagem.getMana() <= 0)
        {
            System.out.println("E necessario preencher todos os campos!");
        }
        
        else
        {
            pdao.salvar(personagem);
        }
    }
}
