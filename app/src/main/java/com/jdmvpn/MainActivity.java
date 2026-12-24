package com.jdmvpn;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    TextView status;
    TextView fileName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(12, 7, 23));

        TextView title = new TextView(this);
        title.setText("JDM VPN");
        title.setTextSize(34);
        title.setTextColor(Color.rgb(190, 100, 255));
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("Сервер не выбран");
        status.setTextColor(Color.WHITE);
        status.setTextSize(17);
        status.setGravity(Gravity.CENTER);

        fileName = new TextView(this);
        fileName.setText("Нет конфигурации");
        fileName.setTextColor(Color.LTGRAY);
        fileName.setGravity(Gravity.CENTER);

        Button importButton = new Button(this);
        importButton.setText("ИМПОРТ WireGuard");

        importButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("*/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intent, 100);
        });

        Button connectButton = new Button(this);
        connectButton.setText("ПОДКЛЮЧИТЬСЯ");

        connectButton.setOnClickListener(v ->
            status.setText("Для подключения нужна интеграция WireGuard")
        );

        layout.addView(title);
        layout.addView(status);
        layout.addView(fileName);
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
            fileName.setText("Файл выбран: " +
                data.getData().getLastPathSegment());
            status.setText("Конфигурация выбрана");
        }
    }
}
