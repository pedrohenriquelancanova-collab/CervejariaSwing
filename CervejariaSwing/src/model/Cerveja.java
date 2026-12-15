
package model;

import java.sql.Date;

public class Cerveja {

    private int id;
    private int idUsuario;
    private String nome;
    private String tipo;
    private double teorAlcoolico;
    private int ibu;
    private String pais;
    private String fabricante;
    private Date data;
    private String local;
    private double avaliacao;
    private String comentarios;

    public Cerveja() {
    }

    public Cerveja(String nome, String tipo, double teorAlcoolico,
            int ibu, String pais, String fabricante, Date data,
            String local, double avaliacao, String comentarios) {

        this.nome = nome;
        this.tipo = tipo;
        this.teorAlcoolico = teorAlcoolico;
        this.ibu = ibu;
        this.pais = pais;
        this.fabricante = fabricante;
        this.data = data;
        this.local = local;
        this.avaliacao = avaliacao;
        this.comentarios = comentarios;
    }

    public Cerveja(Date data, String local, double avaliacao, String comentarios) {
        this.data = data;
        this.local = local;
        this.avaliacao = avaliacao;
        this.comentarios = comentarios;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getTeorAlcoolico() {
        return teorAlcoolico;
    }

    public void setTeorAlcoolico(double teorAlcoolico) {
        this.teorAlcoolico = teorAlcoolico;
    }

    public int getIbu() {
        return ibu;
    }

    public void setIbu(int ibu) {
        this.ibu = ibu;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + "\n"
                + "Tipo: " + tipo + "\n"
                + "Teor Alcoólico: " + teorAlcoolico + "\n"
                + "IBU: " + ibu + "\n"
                + "País de origem: " + pais + "\n"
                + "Fabricante: " + fabricante + "\n"
                + "Data: " + data + "\n"
                + "Local de degustação: " + local + "\n"
                + "Avaliação: " + avaliacao + "\n"
                + "Comentários: " + comentarios;
    }
}
