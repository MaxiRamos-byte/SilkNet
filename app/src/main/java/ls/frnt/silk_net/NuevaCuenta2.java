package ls.frnt.silk_net;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class NuevaCuenta2 extends AppCompatActivity {

    private FirebaseAuth mAuth;

    EditText email, passwrd;

    Button Crear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nueva_cuenta2);

        mAuth = FirebaseAuth.getInstance();

        Crear = findViewById(R.id.Crear);
        email = findViewById(R.id.email);
        passwrd = findViewById(R.id.passwrd);

        Crear.setOnClickListener(v -> {
            String cemail = email.getText().toString().trim();
            String cpasswrd = passwrd.getText().toString().trim();

            if (!cemail.isEmpty() && !cpasswrd.isEmpty()) {
                registrarUsuario(cemail, cpasswrd);
            } else {
                Toast.makeText(this, "Favor de llenar todos los campos", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void registrarUsuario(String email, String passwrd) {
        mAuth.createUserWithEmailAndPassword(email, passwrd)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Registro exitoso
                        Log.d("FIREBASE", "createUserWithEmail:success");
                        FirebaseUser user = mAuth.getCurrentUser();

                        // Aquí puedes mandar al usuario al Home o mostrar un mensaje
                        Toast.makeText(NuevaCuenta2.this, "¡Bienvenido a SilkNet!", Toast.LENGTH_SHORT).show();
                    } else {
                        // Si falla el registro (ej. email mal formado o ya existe)
                        Log.w("FIREBASE", "createUserWithEmail:failure", task.getException());
                        Toast.makeText(NuevaCuenta2.this, "Error: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}