
package com.uythy.os;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {

    private TextView clock;
    private TextView face;
    private final Handler handler = new Handler();

    private final Runnable updateClock = new Runnable() {
        @Override
        public void run() {
            String time = new SimpleDateFormat(
                "HH:mm:ss", Locale.getDefault()
            ).format(new Date());

            clock.setText(time);
            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setBackgroundColor(Color.BLACK);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(24, 24, 24, 24);

        TextView title = new TextView(this);
        title.setText("UYTHY_OS");
        title.setTextColor(Color.GREEN);
        title.setTextSize(28);
        title.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);

        clock = new TextView(this);
        clock.setTextColor(Color.GREEN);
        clock.setTextSize(48);
        clock.setTypeface(Typeface.MONOSPACE);

        face = new TextView(this);
        face.setText(";_;");
        face.setTextColor(Color.GREEN);
        face.setTextSize(42);
        face.setTypeface(Typeface.MONOSPACE);

        TextView status = new TextView(this);
        status.setText("SYSTEM ONLINE\nALARM MODULE: PENDING");
        status.setTextColor(Color.GREEN);
        status.setTextSize(16);
        status.setTypeface(Typeface.MONOSPACE);
        status.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(clock);
        layout.addView(face);
        layout.addView(status);

        setContentView(layout);
        handler.post(updateClock);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(updateClock);
        super.onDestroy();
    }
}