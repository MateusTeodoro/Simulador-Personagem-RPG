package com.mycompany.prjrpg_bd.dao;

import com.mycompany.prjrpg_bd.models.Personagem;
import com.mycompany.prjrpg_bd.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PersonagemDAO 
{
    Connection conn;
    
    public PersonagemDAO()
    {
        Conexao conexao = new Conexao();
        conn = conexao.conectar();
    }
    
    public Personagem salvar(Personagem p)
    {
        try
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO personagem (nome, raca, vida, mana) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getRaca());
            stmt.setInt(3, p.getVida());
            stmt.setInt(4, p.getMana());
            stmt.execute();
            
            ResultSet rs = stmt.getGeneratedKeys();
            
            if(rs.next())
            {
                p.setId_personagem(rs.getInt(1));
            }
            
            System.out.println("Personagem salvo com sucesso!\n");
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao salvar personagem!\n");
        }
        
        return p;
    }
    
    public boolean editar(Personagem p)
    {
        try
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE personagem SET nome=?, raca=?, vida=?, mana=? WHERE id_personagem=?");
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getRaca());
            stmt.setInt(3, p.getVida());
            stmt.setInt(4, p.getMana());
            stmt.executeUpdate();
            return true;
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao editar personagem!\n");
            return false;
        }
    }
    
    public int excluir(Personagem p)
    {
        int verif = 0;
        
        try
        {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM personagem WHERE id_personagem=?");
            stmt.setInt(1, p.getId_personagem());
            verif = stmt.executeUpdate();
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao excluir personagem!\n");
        }
        
        return verif;
    }
    
    public List<Personagem> getPersonagens()
    {
        List<Personagem> listaPersonagens = new ArrayList<>();
        
        try
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM personagem");
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next())
            {
                Personagem p = new Personagem();
                p.setId_personagem(rs.getInt("id_personagem"));
                p.setNome(rs.getString("nome"));
                p.setRaca(rs.getString("raca"));
                p.setVida(rs.getInt("vida"));
                p.setMana(rs.getInt("mana"));
                
                listaPersonagens.add(p);
            }
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao listar classes!");
        }
        
        return listaPersonagens;
    }
}
