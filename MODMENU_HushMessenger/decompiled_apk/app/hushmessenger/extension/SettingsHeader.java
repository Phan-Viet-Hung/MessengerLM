package app.hushmessenger.extension;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class SettingsHeader {
    static final String HEADER = "page_header";
    static final String ICON = "header_icon";
    static final String NAME = "header_name";
    static final String VERSION = "header_version";

    private SettingsHeader() {
    }

    static LinearLayout create(Context context, SettingsUi settingsUi, SettingsText settingsText, String str) {
        LinearLayout linearLayoutColumn = settingsUi.column();
        linearLayoutColumn.setTag(HEADER);
        linearLayoutColumn.setGravity(1);
        linearLayoutColumn.setPadding(settingsUi.dp(24), settingsUi.dp(28), settingsUi.dp(24), settingsUi.dp(20));
        ImageView imageView = new ImageView(context);
        imageView.setTag(ICON);
        imageView.setImageDrawable(context.getApplicationInfo().loadIcon(context.getPackageManager()));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImportantForAccessibility(2);
        linearLayoutColumn.addView(imageView, new LinearLayout.LayoutParams(settingsUi.dp(64), settingsUi.dp(64)));
        TextView textView = new TextView(context);
        textView.setTag(NAME);
        textView.setText("MessengerLM");
        textView.setTextSize(2, 32.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView.setGravity(17);
        textView.setAccessibilityHeading(true);
        textView.setMaxLines(1);
        textView.setAutoSizeTextTypeUniformWithConfiguration(20, 32, 1, 2);
        ShimmerTitle.wear(textView, settingsUi.light);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = settingsUi.dp(12);
        linearLayoutColumn.addView(textView, layoutParams);
        TextView textViewText = settingsUi.text(versionLine(settingsText, str), 13, settingsUi.muted, false);
        textViewText.setTag(VERSION);
        textViewText.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = settingsUi.dp(4);
        linearLayoutColumn.addView(textViewText, layoutParams2);
        return linearLayoutColumn;
    }

    static String versionLine(SettingsText settingsText, String str) {
        return "v1.0.0 by LoveMeizu";
    }

    private static String isolate(String str) {
        return "\u2068" + str + "\u2069";
    }
}
