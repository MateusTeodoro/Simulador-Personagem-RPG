package com.mycompany.prjrpg_bd.dao;

import com.mycompany.prjrpg_bd.models.Habilidade;
import com.mycompany.prjrpg_bd.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class HabilidadeDAO 
{
    Connection conn;
    
    public HabilidadeDAO()
    {
        Conexao conexao = new Conexao();
        conn = conexao.conectar();
    }
    
    public Habilidade salvar(Habilidade h)
    {
        try
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO habilidade (nome, tipo, descricao, nivel) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, h.getNome());
            stmt.setString(2, h.getTipo());
            stmt.setString(3, h.getDescricao());
            stmt.setInt(4, h.getNivel());
            stmt.execute();
            
            ResultSet rs = stmt.getGeneratedKeys();
            
            if(rs.next())
            {
                h.setId_habilidade(rs.getInt(1));
            }
            
            System.out.println("A habilidade foi salva com sucesso!\n");
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao salvar habilidade!\n");
        }
        
        return h;
    }
    
    public boolean editar(Habilidade h)
    {
        try
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE habilidade SET nome=?, tipo=?, descricao=?, nivel=? WHERE id_habilidade=?");
            stmt.setString(1, h.getNome());
            stmt.setString(2,h.getTipo());
            stmt.setString(3, h.getDescricao());
            stmt.setInt(4, h.getNivel());
            stmt.setInt(5, h.getId_habilidade());
            stmt.executeUpdate();
            return true;
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao editar habilidade: " + e.getMessage());
            return false;
        }
    }
    
    public int excluir(Habilidade h)
    {
        int verif = 0;
        
        try
        {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM habilidade WHERE id_habilidade=?");
            stmt.setInt(1, h.getId_habilidade());
            verif = stmt.executeUpdate();
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao excluir habilidade!\n");
        }
        
        return verif;
    }
    
    public List<Habilidade> getHabilidades()
    {
        List<Habilidade> lista = new ArrayList<>();
        
        try
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM habilidade");
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next())
            {
                Habilidade h = new Habilidade();
                h.setId_habilidade(rs.getInt("id_habilidade"));
                h.setNome(rs.getString("nome"));
                h.setTipo(rs.getString("tipo"));
                h.setDescricao(rs.getString("descricao"));
                h.setNivel(rs.getInt("nivel"));
                lista.add(h);
            }
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao listar habilidades!\n");
        }
        
        return lista;
    }
    
    public Habilidade getHabilidade(int id)
    {
        Habilidade h = null;
        
        try
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM habilidade WHERE id_habilidade=?");
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next())
            {
                h = new Habilidade();
                h.setId_habilidade(rs.getInt("id_habilidade"));
                h.setNome(rs.getString("nome"));
                h.setTipo(rs.getString("tipo"));
                h.setDescricao(rs.getString("descricao"));
                h.setNivel(rs.getInt("nivel"));
            }
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao buscar habilidade!\n");
        }
        
        return h;
    }
}
