package com.example.airoplanemodenotify;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class AirplaneModeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        boolean isOn = intent.getBooleanExtra("state", false);

        if (isOn) {
            Toast.makeText(context,
                    "Airplane Mode ON",
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context,
                    "Airplane Mode OFF",
                    Toast.LENGTH_SHORT).show();
        }
    }
}