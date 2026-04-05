package ls.frnt.silk_net;

import android.Manifest;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class Configuracion extends AppCompatActivity {

    Button notificaciones;

    private static final String CHANNEL_ID = "SILKNET_NOTIF";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracion);

        createNotificationChannel();

        notificaciones = findViewById(R.id.Notis);
        Button btnContacto = findViewById(R.id.btnContacto);

        btnContacto.setOnClickListener(v -> {
            // Definimos el Intent con la ruta completa para evitar conflictos
            String email = "equipo_silknet@gmail.com"; // El que vas a crear
            String subject = "Soporte SilkNet - Feedback";

            // 2. Usamos Uri.encode para que los espacios y caracteres no rompan el link
            String uriString = "mailto:" + email + "?subject=" + android.net.Uri.encode(subject);

            android.content.Intent emailIntent = new android.content.Intent(android.content.Intent.ACTION_SENDTO);
            emailIntent.setData(android.net.Uri.parse(uriString));

            try {
                startActivity(android.content.Intent.createChooser(emailIntent, "Contactar al equipo"));
            } catch (Exception e) {
                Toast.makeText(this, "No se encontró app de correo", Toast.LENGTH_SHORT).show();
            }
        });


        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
            programarNotificacionesDiarias();
        }

        notificaciones.setOnClickListener(v -> {
            checkPermissionAndNotify();
        });

    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Notificaciones SilkNet",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            channel.setDescription("Recordatorios de estudio");
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) manager.createNotificationChannel(channel);
        }
    }

    private void checkPermissionAndNotify() {
        // Si es Android 13 (API 33) o superior, hay que pedir permiso explícito
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                // Si no hay permiso, lo pedimos
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
            } else {
                lanzarNotificacion();
            }
        } else {
            // En versiones viejas, solo se lanza
            lanzarNotificacion();
        }
    }

    private void lanzarNotificacion() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notif) // ASEGÚRATE QUE EXISTA ESTE ICONO EN DRAWABLE
                .setContentTitle("SilkNet Academy")
                .setContentText("¡Es hora de seguir con tus lecciones de Redes!")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);

        // El ID 1 es para esta notif en particular
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        notificationManager.notify(1, builder.build());
    }
    private void programarNotificacionesDiarias() {
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this, NotificationReceiver.class);

        // Alarma 1: 12:00 PM (Mediodía)
        Calendar calMediodia = Calendar.getInstance();
        calMediodia.set(Calendar.HOUR_OF_DAY, 12);
        calMediodia.set(Calendar.MINUTE, 0);
        calMediodia.set(Calendar.SECOND, 0);

        // Alarma 2: 10:00 PM (Noche)
        Calendar calNoche = Calendar.getInstance();
        calNoche.set(Calendar.HOUR_OF_DAY, 22);
        calNoche.set(Calendar.MINUTE, 0);
        calNoche.set(Calendar.SECOND, 0);

        // Si la hora ya pasó hoy, programar para mañana
        if (calMediodia.before(Calendar.getInstance())) calMediodia.add(Calendar.DATE, 1);
        if (calNoche.before(Calendar.getInstance())) calNoche.add(Calendar.DATE, 1);

        PendingIntent piMediodia = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);
        PendingIntent piNoche = PendingIntent.getBroadcast(this, 1, intent, PendingIntent.FLAG_IMMUTABLE);

        // Programar repetición diaria (InexactRepeating ahorra batería)
        alarmManager.setInexactRepeating(AlarmManager.RTC_WAKEUP, calMediodia.getTimeInMillis(), AlarmManager.INTERVAL_DAY, piMediodia);
        if (alarmManager != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) { // Android 12+
                if (alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, calNoche.getTimeInMillis(), piNoche);
                } else {
                    // Si no tiene el permiso, usamos el normal para que no truene
                    alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, calNoche.getTimeInMillis(), piNoche);
                }
            } else {
                // Versiones anteriores a la 12
                alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, calNoche.getTimeInMillis(), piNoche);
            }
        }
    }
}