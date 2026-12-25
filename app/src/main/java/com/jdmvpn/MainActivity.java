
package com.jdmvpn;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.net.Uri;

public class MainActivity extends Activity {

    TextView status, fileName;
    boolean connected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setGravity(Gravity.CENTER);
        root.setPadding(25, 30, 25, 30);
        root.setBackgroundColor(Color.rgb(9, 5, 20));

        TextView title = new TextView(this);
        title.setText("JDM VPN");
        title.setTextSize(38);
        title.setTextColor(Color.rgb(190, 80, 255));
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("PREMIUM NEON");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("● ТЕСТОВЫЙ РЕЖИМ");
        status.setTextColor(Color.WHITE);
        status.setTextSize(19);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 35, 0, 20);

        fileName = new TextView(this);
        fileName.setText("Конфигурация не выбрана");
        fileName.setTextColor(Color.LTGRAY);
        fileName.setGravity(Gravity.CENTER);

        Button importButton = new Button(this);
        importButton.setText("ИМПОРТ .CONF");

        importButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("*/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intent, 100);
        });

        Button connectButton = new Button(this);
        connectButton.setText("ПОДКЛЮЧИТЬСЯ");

        connectButton.setOnClickListener(v -> {
            if (!connected) {
                connected = true;
                status.setText("● ТЕСТ: ВКЛЮЧЕНО");
                connectButton.setText("ОТКЛЮЧИТЬСЯ");
            } else {
                connected = false;
                status.setText("● ТЕСТ: ОТКЛЮЧЕНО");
                connectButton.setText("ПОДКЛЮЧИТЬСЯ");
            }
        });

        root.addView(title);
        root.addView(subtitle);
        root.addView(status);
        root.addView(fileName);
        root.addView(importButton);
        root.addView(connectButton);

        setContentView(root);
    }

    @Override
    protected void onActivityResult(int requestCode,
        int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK
            && data != null) {
            Uri uri = data.getData();
            fileName.setText("Файл выбран: " + uri.getLastPathSegment());
        }
    }
}
