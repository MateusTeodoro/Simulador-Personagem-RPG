package com.mycompany.prjrpg_bd.models;

public class Habilidade
{
    private int id_habilidade;
    private String nome;
    private String tipo;
    private String descricao;
    private int nivel;

    public int getId_habilidade() 
    {
        return id_habilidade;
    }

    public void setId_habilidade(int id_habilidade) 
    {
        this.id_habilidade = id_habilidade;
    }

    public String getNome() 
    {
        return nome;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public String getTipo() 
    {
        return tipo;
    }

    public void setTipo(String tipo)
    {
        this.tipo = tipo;
    }

    public String getDescricao()
    {
        return descricao;
    }

    public void setDescricao(String descricao) 
    {
        this.descricao = descricao;
    }

    public int getNivel() 
    {
        return nivel;
    }

    public void setNivel(int nivel) 
    {
        this.nivel = nivel;
    }
}
