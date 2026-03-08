package com.example.mail.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;

public class OrderCheckService extends Service {
    private static final String TAG = "OrderCheckService";
    private Handler handler = new Handler();
    private Runnable checkOrdersRunnable = new Runnable() {
        @Override
        public void run() {
            // 模拟检查新订单
            Log.d(TAG, "Checking for new orders...");
            // 发送广播通知
            Intent broadcastIntent = new Intent("com.example.mail.NEW_ORDER");
            sendBroadcast(broadcastIntent);
            // 每隔10分钟检查一次
            handler.postDelayed(this, 600000);
        }
    };

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "Service Created");
        handler.post(checkOrdersRunnable);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "Service Started");
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(checkOrdersRunnable);
        Log.d(TAG, "Service Destroyed");
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
} 