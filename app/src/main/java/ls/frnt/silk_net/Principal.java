package ls.frnt.silk_net;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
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

public class Principal extends AppCompatActivity {




    ImageView Boton_Redes;

    ImageView btn_Lec;
    ImageView Config;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);



        Boton_Redes = findViewById(R.id.Boton_Redes);
        Config = findViewById(R.id.Config);
        btn_Lec = findViewById(R.id.btn_Lec);

        Boton_Redes.setOnClickListener( v-> {
                    Intent Entra = new Intent(this,Redes.class);
                    startActivity(Entra);
                    finish();
                }

        );

        Config.setOnClickListener( v-> {
                    Intent Entra = new Intent(this,Configuracion.class);
                    startActivity(Entra);
                }

        );

        btn_Lec.setOnClickListener( v-> {
                    Intent Lecc = new Intent(this,ListaLecc.class);
                    startActivity(Lecc);
                }

        );
    }


}