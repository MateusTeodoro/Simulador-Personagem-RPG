package com.mycompany.prjrpg_bd.models;

public class Classe 
{
    private int id_classe;
    private String nome;
    private String descricao;
    private String papel;

    public int getId_classe() 
    {
        return id_classe;
    }

    public void setId_classe(int id_classe) 
    {
        this.id_classe = id_classe;
    }

    public String getNome() 
    {
        return nome;
    }

    public void setNome(String nome) 
    {
        this.nome = nome;
    }

    public String getPapel()
    {
        return papel;
    }

    public void setPapel(String papel)
    {
        this.papel = papel;
    }

    public String getDescricao() 
    {
        return descricao;
    }

    public void setDescricao(String descricao) 
    {
        this.descricao = descricao;
    }
}
