package ls.frnt.silk_net;

import java.util.List;

public class Leccion {
    private String titulo, contenido;

    private int orden;

    private List<PreguntaQuiz> quiz;

    public Leccion() {}

    public Leccion(String titulo, String contenido) {
        this.titulo = titulo;
        this.contenido = contenido;
    }
    public List<PreguntaQuiz> getQuiz() {
        return quiz;
    }

    public void setQuiz(List<PreguntaQuiz> quiz) {
        this.quiz = quiz;
    }

    public String getTitulo() { return titulo; }
    public String getContenido() { return contenido; }
}
