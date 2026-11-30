package com.example.hdmiredirect;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int DELAY_MS = 3000;
    private static final String TARGET_PACKAGE = "com.mediatek.wwtv.tvcenter";
    private static final String TARGET_CLASS = "com.mediatek.wwtv.tvcenter.nav.TurnkeyUiMainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView textView = new TextView(this);
        textView.setText("HDMI 전환 대기 중...");
        textView.setTextColor(Color.WHITE);
        textView.setTextSize(18f);
        textView.setGravity(Gravity.CENTER);
        textView.setBackgroundColor(Color.BLACK);
        setContentView(textView);

        new Handler(Looper.getMainLooper()).postDelayed(this::launchHdmiActivity, DELAY_MS);
    }

    private void launchHdmiActivity() {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(TARGET_PACKAGE, TARGET_CLASS));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "HDMI 전환 실패: " + e.getMessage(), Toast.LENGTH_LONG).show();
        } finally {
            finish();
        }
    }
}
