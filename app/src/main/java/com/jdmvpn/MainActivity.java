
package com.jdmvpn;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.net.Uri;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MainActivity extends Activity {

    TextView status, fileName;
    Uri configUri;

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
        status.setText("● СЕРВЕР НЕ ПОДКЛЮЧЕН");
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
            if (configUri == null) {
                status.setText("● СНАЧАЛА ИМПОРТИРУЙ .CONF");
                return;
            }

            status.setText(
                "● КОНФИГУРАЦИЯ ВЫБРАНА\n" +
                "Для подключения требуется интеграция WireGuard"
            );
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
            configUri = data.getData();

            getContentResolver().takePersistableUriPermission(
                configUri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            );

            fileName.setText("Файл выбран: " +
                    configUri.getLastPathSegment());

            status.setText("● КОНФИГУРАЦИЯ ВЫБРАНА");
        }
    }
}
