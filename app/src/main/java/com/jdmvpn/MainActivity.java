
package com.jdmvpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.content.Intent;

public class MainActivity extends Activity {

    TextView status;
    TextView timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 35, 28, 35);
        root.setBackgroundColor(Color.rgb(8, 5, 18));

        TextView logo = new TextView(this);
        logo.setText("JDM");
        logo.setTextSize(48);
        logo.setTypeface(null, Typeface.BOLD);
        logo.setTextColor(Color.rgb(190, 80, 255));
        logo.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("V P N   P R E M I U M");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);

        TextView line = new TextView(this);
        line.setText("━━━━━━━━━━━━━━━━");
        line.setTextColor(Color.rgb(160, 50, 255));
        line.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("● ОТКЛЮЧЕНО");
        status.setTextSize(20);
        status.setTextColor(Color.WHITE);
        status.setGravity(Gravity.CENTER);

        timer = new TextView(this);
        timer.setText("JDM SYSTEM READY");
        timer.setTextColor(Color.LTGRAY);
        timer.setTextSize(14);
        timer.setGravity(Gravity.CENTER);

        Button connect = new Button(this);
        connect.setText("ПОДКЛЮЧИТЬСЯ");

        connect.setOnClickListener(v ->
            status.setText("● НЕТ VPN-СЕРВЕРА")
        );

        Button importButton = new Button(this);
        importButton.setText("ИМПОРТ WIREGUARD");

        importButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("*/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intent, 100);
        });

        TextView footer = new TextView(this);
        footer.setText("POWERED BY JDM");
        footer.setTextColor(Color.rgb(150, 80, 200));
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 35, 0, 0);

        root.addView(logo);
        root.addView(subtitle);
        root.addView(line);
        root.addView(status);
        root.addView(timer);
        root.addView(connect);
        root.addView(importButton);
        root.addView(footer);

        setContentView(root);
    }

    @Override
    protected void onActivityResult(int requestCode,
        int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK
            && data != null) {
            timer.setText("ФАЙЛ КОНФИГУРАЦИИ ВЫБРАН");
        }
    }
}
