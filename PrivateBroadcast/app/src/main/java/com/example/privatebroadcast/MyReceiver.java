package com.example.privatebroadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        if (intent.getAction().equals(MainActivity.MY_ACTION)) {

            String msg = intent.getStringExtra("message");

            Toast.makeText(context,
                    "Received: " + msg,
                    Toast.LENGTH_LONG).show();
        }
    }
}