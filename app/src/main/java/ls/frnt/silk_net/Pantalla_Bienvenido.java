package ls.frnt.silk_net;

import android.content.Intent;
import android.os.Bundle;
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

public class Pantalla_Bienvenido extends AppCompatActivity {

    private FirebaseAuth mAuth;

    Button loginboton;
    TextView loginRecuperarPasword;

    TextView new_acc;

    EditText loginusuario, loginpassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mAuth = FirebaseAuth.getInstance();

        setContentView(R.layout.activity_pantalla_bienvenido);

        loginboton = findViewById(R.id.loginboton);
        loginRecuperarPasword = findViewById(R.id.loginRecuperarPasword);
        new_acc = findViewById(R.id.new_acc);
        loginusuario = findViewById(R.id.loginusuario);
        loginpassword = findViewById(R.id.loginpasword);


        loginRecuperarPasword.setOnClickListener( v-> {
                    Intent Recupera = new Intent(this,Recuperacion_pass.class);
                    startActivity(Recupera);
                }

        );

        new_acc.setOnClickListener(v -> {
            Intent Nuevo = new Intent(this, CrearC.class);
            startActivity(Nuevo);
        });

        loginboton.setOnClickListener( v-> {
            String email = loginusuario.getText().toString().trim();
            String pass = loginpassword.getText().toString().trim();

            if (!email.isEmpty() && !pass.isEmpty()) {
                loginUsuario(email, pass);
            } else {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            }

                }

        );



    }

    private void loginUsuario(String email, String password) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // ¡Acceso concedido!
                        Toast.makeText(this, "Sesión iniciada", Toast.LENGTH_SHORT).show();
                        irAPantallaPrincipal();
                    } else {
                        // Datos incorrectos o usuario no existe
                        Toast.makeText(this, "Error: Correo no registrado o contraseña incorrecta", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void irAPantallaPrincipal() {
        Intent intent = new Intent(this, Principal.class); // Cambia 'Principal' por el nombre de tu Activity
        startActivity(intent);
        finish(); // Esto cierra la pantalla de login para que no pueda volver atrás al dar clic en 'retroceder'
    }


}