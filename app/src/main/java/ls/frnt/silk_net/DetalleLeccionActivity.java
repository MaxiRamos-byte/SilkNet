package ls.frnt.silk_net;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class DetalleLeccionActivity extends AppCompatActivity {

    private TextView txtTitulo, txtContenido;
    private Button btnTerminar;
    private String tituloLeccion, contenidoLeccion;

    private TextView txtPregunta;
    private RadioGroup opcionesGroup;
    private RadioButton rb1, rb2, rb3;
    private int correctaIndex; // Este lo recibes del Intent

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_leccion);

        // 1. Vincular componentes del XML
        txtTitulo = findViewById(R.id.detalle_titulo);
        txtContenido = findViewById(R.id.detalle_contenido);
        btnTerminar = findViewById(R.id.btn_terminar_leccion);
        txtPregunta = findViewById(R.id.txt_pregunta);
        opcionesGroup = findViewById(R.id.opciones_group);
        rb1 = findViewById(R.id.opcion1);
        rb2 = findViewById(R.id.opcion2);
        rb3 = findViewById(R.id.opcion3);

        // 2. Recuperar datos enviados desde la lista (Intent)
        tituloLeccion = getIntent().getStringExtra("titulo");
        contenidoLeccion = getIntent().getStringExtra("contenido");
        txtPregunta.setText(getIntent().getStringExtra("Pregunta"));
        rb1.setText(getIntent().getStringExtra("op1"));
        rb2.setText(getIntent().getStringExtra("op2"));
        rb3.setText(getIntent().getStringExtra("op3"));
        correctaIndex = getIntent().getIntExtra("index_correcta", -1);

        // 3. Mostrar los datos en pantalla
        if (tituloLeccion != null && contenidoLeccion != null) {
            txtTitulo.setText(tituloLeccion);
            txtContenido.setText(contenidoLeccion);
        }

        // 4. Configurar el botón de terminar
        btnTerminar.setOnClickListener(v -> {
            int seleccionadoId = opcionesGroup.getCheckedRadioButtonId();

            if (seleccionadoId == -1) {
                Toast.makeText(this, "Responde el quiz para continuar", Toast.LENGTH_SHORT).show();
                return;
            }

            // Buscamos el índice del botón seleccionado dentro del RadioGroup
            View seleccionado = opcionesGroup.findViewById(seleccionadoId);
            int indiceUsuario = opcionesGroup.indexOfChild(seleccionado);

            if (indiceUsuario == correctaIndex) {
                guardarProgreso(); // Tu función original de Firebase
            } else {
                Toast.makeText(this, "Respuesta incorrecta. ¡Revisa la lectura!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void guardarProgreso() {
        // Obtener el usuario actual logueado
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        String userEmail = (user != null) ? user.getEmail() : "usuario_desconocido";

        // Crear el mapa de datos para Firebase
        Map<String, Object> avance = new HashMap<>();
        avance.put("usuario", userEmail);
        avance.put("leccion", tituloLeccion);
        avance.put("fecha_completado", FieldValue.serverTimestamp());

        // Guardar en la colección "progreso"
        FirebaseFirestore.getInstance().collection("progreso")
                .add(avance)
                .addOnSuccessListener(documentReference -> {
                    // Si sale bien, mostramos confirmación y cerramos esta pantalla
                    Toast.makeText(DetalleLeccionActivity.this, "¡Lección completada!", Toast.LENGTH_SHORT).show();
                    finish(); // Te devuelve a la lista automáticamente
                })
                .addOnFailureListener(e -> {
                    // Si hay error (ej. sin internet), avisamos sin cerrar la pantalla
                    Toast.makeText(DetalleLeccionActivity.this, "Error al guardar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}