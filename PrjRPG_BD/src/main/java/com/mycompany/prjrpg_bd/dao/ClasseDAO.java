package com.mycompany.prjrpg_bd.dao;

import com.mycompany.prjrpg_bd.models.Classe;
import com.mycompany.prjrpg_bd.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClasseDAO 
{
    Connection conn;
    
    public ClasseDAO()
    {
        Conexao conexao = new Conexao();
        conn = conexao.conectar();
    }
    
    public Classe salvar(Classe c)
    {
        try
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO classe (nome, descricao, papel) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getDescricao());
            stmt.setString(3, c.getPapel());
            stmt.execute();
            
            ResultSet rs = stmt.getGeneratedKeys();
            
            if(rs.next())
            {
                c.setId_classe(rs.getInt(1));
            }
            
            System.out.println("A classe foi salva com sucesso!");
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao salvar a classe!");
        }
        
        return c;
    }
    
    public boolean editar(Classe c)
    {
        try
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE classe SET nome=?, descricao=?, papel=? WHERE id_classe=?");
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getDescricao());
            stmt.setString(3, c.getPapel());
            stmt.setInt(4, c.getId_classe());
            stmt.executeUpdate();
            return true;
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao editar classe: " + e.getMessage());
            return false;
        }
    }
    
    public int excluir(Classe c)
    {
        int verif = 0;
        
        try
        {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM classe WHERE id_classe=?");
            stmt.setInt(1, c.getId_classe());
            verif = stmt.executeUpdate();
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao excluir classe!");
        }
        
        return verif;
    }
    
    public List<Classe> getClasses()
    {
        List<Classe> lista = new ArrayList<>();
        
        try
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM classe");
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next())
            {
                Classe c = new Classe();
                c.setId_classe(rs.getInt("id_classe"));
                c.setNome(rs.getString("nome"));
                c.setDescricao(rs.getString("descricao"));
                c.setPapel(rs.getString("papel"));
                lista.add(c);
            }
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao listar classes!");
        }
        
        return lista;
    }
    
    public Classe getClasse(int id)
    {
        Classe c = null;
        
        try
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM classe WHERE id_classe=?");
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next())
            {
                c = new Classe();
                c.setId_classe(rs.getInt("id_classe"));
                c.setNome(rs.getString("nome"));
                c.setDescricao(rs.getString("descricao"));
                c.setPapel(rs.getString("papel"));
            }
        }
        
        catch(Exception e)
        {
            System.out.println("Erro ao buscar classe!\n");
        }
        
        return c;
    }
}
