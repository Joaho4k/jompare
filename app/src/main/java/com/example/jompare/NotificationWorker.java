package com.example.jompare;

import android.Manifest;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class NotificationWorker extends Worker {

    public NotificationWorker(
            @NonNull Context context,
            @NonNull WorkerParameters params) {

        super(context, params);

    }

    @NonNull
    @Override
    public Result doWork() {

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(
                        getApplicationContext(),
                        NotificationHelper.CHANNEL_ID)

                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle("Jompare")
                        .setContentText("Recuerda revisar y comparar nuevos celulares.")
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManager manager =
                (NotificationManager) getApplicationContext()
                        .getSystemService(Context.NOTIFICATION_SERVICE);

        if(ActivityCompat.checkSelfPermission(
                getApplicationContext(),
                Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED){

            return Result.failure();

        }

        manager.notify(1,builder.build());

        return Result.success();

    }

}