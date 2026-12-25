package com.jdmvpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends Activity {

    TextView status, timer;
    int seconds = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(10, 5, 20));

        TextView title = new TextView(this);
        title.setText("JDM VPN");
        title.setTextSize(38);
        title.setTextColor(Color.rgb(190, 80, 255));
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("● НЕ ПОДКЛЮЧЕНО");
        status.setTextColor(Color.WHITE);
        status.setTextSize(19);
        status.setGravity(Gravity.CENTER);

        timer = new TextView(this);
        timer.setText("JDM VPN | READY");
        timer.setTextColor(Color.LTGRAY);
        timer.setTextSize(16);

        Button importButton = new Button(this);
        importButton.setText("ИМПОРТ КОНФИГУРАЦИИ");

        importButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("*/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intent, 100);
        });

        Button connectButton = new Button(this);
        connectButton.setText("ПОДКЛЮЧИТЬСЯ");

        connectButton.setOnClickListener(v ->
            status.setText("Для VPN нужен сервер WireGuard")
        );

        layout.addView(title);
        layout.addView(status);
        layout.addView(timer);
        layout.addView(importButton);
        layout.addView(connectButton);

        setContentView(layout);
    }

    @Override
    protected void onActivityResult(int requestCode,
        int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK
            && data != null) {
            timer.setText("КОНФИГУРАЦИЯ ВЫБРАНА");
        }
    }
}
