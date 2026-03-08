package com.example.mail.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

public class OrderBroadcastReceiver extends BroadcastReceiver {
    private static final String TAG = "OrderBroadcastReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d(TAG, "New order received");
        Toast.makeText(context, "You have a new order!", Toast.LENGTH_SHORT).show();
        // 在这里可以添加更多处理逻辑，比如更新UI或发送通知
    }
} 