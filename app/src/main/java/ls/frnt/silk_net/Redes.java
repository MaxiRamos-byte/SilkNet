package ls.frnt.silk_net;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Redes extends AppCompatActivity {

    ImageView Boton_CS;
    ImageView Setting;

    ImageView btn_red;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_redes);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Crear), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Boton_CS = findViewById(R.id.Boton_CS);
        Setting = findViewById(R.id.Setting);
        btn_red = findViewById(R.id.btn_red);

        Boton_CS.setOnClickListener( v-> {
                    Intent Entra = new Intent(this,Principal.class);
                    startActivity(Entra);
                    finish();
                }

        );

        Setting.setOnClickListener( v-> {
                    Intent Entra = new Intent(this,Configuracion.class);
                    startActivity(Entra);
                }

        );
        btn_red.setOnClickListener( v-> {
                    Intent Lecc = new Intent(this,ListaLeccRd.class);
                    startActivity(Lecc);
                }

        );
    }
}