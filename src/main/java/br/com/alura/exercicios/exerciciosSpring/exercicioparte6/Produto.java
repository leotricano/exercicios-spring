package br.com.alura.exercicios.exerciciosSpring.exercicioparte6;

public class Produto {
    private String nome;
    public String getNome() {
        return nome;
    }
    public Produto(String nome) {
        this.nome = nome;
    }



    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return  nome ;

    }
}
