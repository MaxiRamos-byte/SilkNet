package ls.frnt.silk_net;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class Recuperacion_pass extends AppCompatActivity {

    private EditText emarec;
    private Button btn_cod;

    private FirebaseAuth mAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recuperacion_pass);

        mAuth = FirebaseAuth.getInstance();
        emarec = findViewById(R.id.emarec);
        btn_cod = findViewById(R.id.btn_cod);

        btn_cod.setOnClickListener(v -> {
            String email = emarec.getText().toString().trim();

            if (!email.isEmpty()) {
                enviarCorreo(email);
            } else {
                Toast.makeText(this, "Escribe el correo con la cuenta que quieres recuperar", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void enviarCorreo(String email) {
        mAuth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        // Si el correo existe en tu base de datos de SilkNet
                        Toast.makeText(Recuperacion_pass.this,
                                "Correo de recuperación enviado. Revisa tu bandeja.",
                                Toast.LENGTH_LONG).show();

                        // Opcional: Cerrar esta pantalla y volver al Login
                        finish();
                    } else {
                        // Si el correo no existe o hubo un error de red
                        Toast.makeText(Recuperacion_pass.this,
                                "Error: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

}