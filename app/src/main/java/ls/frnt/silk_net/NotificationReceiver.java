package ls.frnt.silk_net;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;

import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

public class NotificationReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d("SILKNET_DEBUG", "¡ALARMA RECIBIDA CON ÉXITO!");
        String titulo = "¡Hora de SilkNet!";
        String mensaje = "Dale un repaso a tus lecciones antes de seguir con el día.";

        // Usamos el mismo código de notificación que ya tienes
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "SILKNET_NOTIF")
                .setSmallIcon(R.drawable.ic_notif)
                .setContentTitle(titulo)
                .setContentText(mensaje)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        if (ContextCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            // ...
        }
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }
}
