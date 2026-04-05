package ls.frnt.silk_net;

import com.google.firebase.firestore.PropertyName;
import java.util.List;

public class PreguntaQuiz {
    private String pregunta;
    private List<String> opciones;
    private int respuesta;

    // Constructor vacío requerido por Firebase
    public PreguntaQuiz() {}

    // Usamos @PropertyName para que Java entienda que en Firebase empieza con Mayúscula
    @PropertyName("Pregunta")
    public String getPregunta() { return pregunta; }

    @PropertyName("Pregunta")
    public void setPregunta(String pregunta) { this.pregunta = pregunta; }

    @PropertyName("Opciones")
    public List<String> getOpciones() { return opciones; }

    @PropertyName("Opciones")
    public void setOpciones(List<String> opciones) { this.opciones = opciones; }

    @com.google.firebase.firestore.PropertyName("respuesta")
    public int getRespuesta() {
        return respuesta;
    }

    @com.google.firebase.firestore.PropertyName("respuesta")
    public void setRespuesta(int respuesta) {
        this.respuesta = respuesta;
    }
}
