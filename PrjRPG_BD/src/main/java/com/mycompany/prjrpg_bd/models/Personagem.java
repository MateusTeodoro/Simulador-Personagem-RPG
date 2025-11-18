package com.mycompany.prjrpg_bd.models;

import java.util.List;

public class Personagem
{
    private int id_personagem;
    private String nome;
    private String raca;
    private int vida;
    private int mana;
    private Classe classe;
    private List<Habilidade> habilidades;

    public int getId_personagem() 
    {
        return id_personagem;
    }

    public void setId_personagem(int id_personagem)
    {
        this.id_personagem = id_personagem;
    }

    public String getNome() 
    {
        return nome;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public String getRaca()
    {
        return raca;
    }

    public void setRaca(String raca) 
    {
        this.raca = raca;
    }

    public Classe getClasse() 
    {
        return classe;
    }

    public void setClasse(Classe classe) 
    {
        this.classe = classe;
    }

    public int getVida()
    {
        return vida;
    }

    public void setVida(int vida)
    {
        this.vida = vida;
    }

    public int getMana()
    {
        return mana;
    }

    public void setMana(int mana)
    {
        this.mana = mana;
    }

    public List<Habilidade> getHabilidades() 
    {
        return habilidades;
    }

    public void setHabilidades(List<Habilidade> habilidades)
    {
        this.habilidades = habilidades;
    }
}
