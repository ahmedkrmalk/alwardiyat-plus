package com.wardiyati.plus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            try {
                SharedPreferences prefs = context.getSharedPreferences("wardiyati_alarms", Context.MODE_PRIVATE);
                String jsonList = prefs.getString("scheduled_list", "[]");
                JSONArray arr = new JSONArray(jsonList);
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject item = arr.getJSONObject(i);
                    int id = item.getInt("id");
                    long triggerAt = item.getLong("time");
                    String title = item.getString("title");
                    String body = item.getString("body");
                    boolean isAlarm = item.optBoolean("isAlarm", true);
                    if (triggerAt > System.currentTimeMillis()) {
                        MainActivity.AndroidAlarmBridge.scheduleAlarmInternal(context, id, triggerAt, title, body, isAlarm);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
