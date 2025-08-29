package com.example.broadcastreceivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class USBReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        var isUsbConnected = intent.getBooleanExtra("connected", false);

        Toast.makeText(
                context,
                isUsbConnected
                        ? "El USB se conectó"
                        : "El USB se desconectó" ,
                Toast.LENGTH_SHORT
        ).show();
    }
}
