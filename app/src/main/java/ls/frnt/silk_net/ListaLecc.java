package ls.frnt.silk_net;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class ListaLecc extends AppCompatActivity {

    private FirebaseFirestore db;
    private RecyclerView recyclerView;

    private LeccionAdapter adapter;

    private List<Leccion> listaLecciones = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_lista_lecc);

        recyclerView = findViewById(R.id.rv_lecciones);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        listaLecciones =new ArrayList<>();

        db = FirebaseFirestore.getInstance();
        obtenerLecciones();

    }


    private void obtenerLecciones() {
        db.collection("lecciones").orderBy("orden")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        List<Leccion> lista = new ArrayList<>();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            Leccion leccion = document.toObject(Leccion.class);
                            listaLecciones.add(leccion);
                        }
                        // AQUÍ pasas la 'lista' a tu Adaptador del RecyclerView
                        configurarRecyclerView(listaLecciones);
                    } else {
                        Toast.makeText(this, "Error al cargar datos", Toast.LENGTH_SHORT).show();
                    }
                });

    }

    private void configurarRecyclerView(List<Leccion> lista) {
        if (recyclerView == null) return;
        adapter = new LeccionAdapter(listaLecciones, leccion -> {
            Log.d("DEBUG_SILKNET", "Click en: " + leccion.getTitulo());
            Intent intent = new Intent(this, DetalleLeccionActivity.class);
            intent.putExtra("titulo", leccion.getTitulo());
            intent.putExtra("contenido", leccion.getContenido());
            if (leccion.getQuiz() != null && !leccion.getQuiz().isEmpty()) {
                // Sacamos la primera pregunta del array (índice 0)
                PreguntaQuiz quiz = leccion.getQuiz().get(0);

                // Usamos los mismos nombres que pusiste en DetalleLeccionActivity
                intent.putExtra("Pregunta", quiz.getPregunta());

                // Pasamos las opciones una por una
                if (quiz.getOpciones() != null && quiz.getOpciones().size() >= 3) {
                    intent.putExtra("op1", quiz.getOpciones().get(0));
                    intent.putExtra("op2", quiz.getOpciones().get(1));
                    intent.putExtra("op3", quiz.getOpciones().get(2));
                }

                // Pasamos el índice de la respuesta correcta
                intent.putExtra("index_correcta", quiz.getRespuesta());
            }

            Log.d("SILKNET_DEBUG", "=== ENVIANDO DATOS A DETALLE ===");
            Log.d("SILKNET_DEBUG", "Título: " + leccion.getTitulo());

            if (leccion.getQuiz() != null && !leccion.getQuiz().isEmpty()) {
                PreguntaQuiz q = leccion.getQuiz().get(0);
                Log.d("SILKNET_DEBUG", "Pregunta detectada: " + q.getPregunta());
                Log.d("SILKNET_DEBUG", "Índice Correcto (Firebase): " + q.getRespuesta());

                if (q.getOpciones() != null) {
                    Log.d("SILKNET_DEBUG", "Cant. Opciones: " + q.getOpciones().size());
                }
            } else {
                Log.e("SILKNET_DEBUG", "¡OJO! El Quiz llegó NULO o VACÍO de Firebase");
            }

            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }


}