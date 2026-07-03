package com.example.jompare;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

public class NotificationHelper {

    public static final String CHANNEL_ID = "jompare_channel";

    public static void crearCanal(Context context){

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){

            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Notificaciones Jompare",
                    NotificationManager.IMPORTANCE_DEFAULT
            );

            channel.setDescription("Recordatorios de la aplicación");

            NotificationManager manager =
                    context.getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);

        }

    }

}