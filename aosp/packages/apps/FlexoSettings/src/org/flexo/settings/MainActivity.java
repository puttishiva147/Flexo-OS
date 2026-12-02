package org.flexo.settings;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Opens existing Android security and privacy controls; does not bypass enforcement. */
public final class MainActivity extends Activity {
    private static final int BG = Color.rgb(17, 18, 20);
    private static final int PANEL = Color.rgb(29, 31, 35);
    private static final int FG = Color.rgb(245, 245, 245);
    private static final int MUTED = Color.rgb(170, 174, 182);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(32), dp(24), dp(28));
        page.setBackgroundColor(BG);

        page.addView(label("FLEXO OS", 13, MUTED, true));
        TextView heading = label("Privacy, in your hands.", 28, FG, true);
        LinearLayout.LayoutParams hp = params(-1, -2);
        hp.topMargin = dp(12);
        page.addView(heading, hp);

        TextView intro = label(
            "Shortcuts to Android's built-in security and privacy controls. "
            + "System permissions remain enforced by Android.", 14, MUTED, false);
        LinearLayout.LayoutParams ip = params(-1, -2);
        ip.topMargin = dp(10);
        page.addView(intro, ip);

        addCard(page, "DEVICE SECURITY",
            "Review device protection and security settings.",
            "Open Security settings", Settings.ACTION_SECURITY_SETTINGS);
        addCard(page, "PRIVACY CONTROLS",
            "Review privacy permissions and available privacy settings.",
            "Open Privacy settings", Settings.ACTION_PRIVACY_SETTINGS);
        addCard(page, "INSTALLED APPS",
            "Review installed apps and manage their permissions in Android settings.",
            "Manage apps", Settings.ACTION_MANAGE_ALL_APPLICATIONS_SETTINGS);

        TextView footer = label("DEVELOPMENT BUILD  •  AOSP ANDROID", 11, MUTED, true);
        LinearLayout.LayoutParams fp = params(-1, -2);
        fp.topMargin = dp(24);
        page.addView(footer, fp);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);
        scroll.addView(page);
        setContentView(scroll);
    }

    private void addCard(LinearLayout parent, String title, String body,
                         String buttonText, String action) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(17), dp(18), dp(18));
        card.setBackgroundColor(PANEL);
        LinearLayout.LayoutParams cp = params(-1, -2);
        cp.topMargin = dp(18);
        parent.addView(card, cp);

        card.addView(label(title, 12, MUTED, true));
        TextView description = label(body, 14, FG, false);
        LinearLayout.LayoutParams bp = params(-1, -2);
        bp.topMargin = dp(8);
        card.addView(description, bp);

        Button button = new Button(this);
        button.setText(buttonText);
        button.setAllCaps(false);
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
            Color.rgb(65, 68, 75)));
        LinearLayout.LayoutParams btnp = params(-1, -2);
        btnp.topMargin = dp(12);
        card.addView(button, btnp);
        button.setOnClickListener(v -> launch(action));
    }

    private void launch(String action) {
        try {
            startActivity(new Intent(action));
        } catch (RuntimeException error) {
            startActivity(new Intent(Settings.ACTION_SETTINGS));
        }
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }

    private LinearLayout.LayoutParams params(int width, int height) {
        return new LinearLayout.LayoutParams(width, height);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
