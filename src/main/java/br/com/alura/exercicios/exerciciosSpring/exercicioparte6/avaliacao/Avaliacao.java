package br.com.alura.exercicios.exerciciosSpring.exercicioparte6.avaliacao;

public class Avaliacao<T> {
    private int nota;
    private String comentario;
    private T item;

    public Avaliacao(T item, int nota, String comentario ) {
        this.nota = nota;
        this.comentario = comentario;
        this.item = item;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public T getItem() {
        return item;
    }

    public void setItem(T item) {
        this.item = item;
    }

    @Override
    public String toString() {
        return "Item: " + item +
                " Nota: " + nota +
                " Comentario: " + comentario;
    }
}
