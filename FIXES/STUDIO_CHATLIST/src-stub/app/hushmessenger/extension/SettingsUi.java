package app.hushmessenger.extension;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

class SettingsUi {
    static final int CALL_RIPPLE = 1090519039;
    static final int CALL_SCRIM = -434101980;
    static final int CARD_RADIUS = 23;
    static final int RECORDING = -2937041;

    int accent;
    int accentFill;
    int background;
    int card;
    Context context;
    int dialog;
    int error;
    int heading;
    int hint;
    int iconSurface;
    int infoBorder;
    int infoSurface;
    boolean largeText;
    boolean light;
    int line;
    int muted;
    int onAccent;
    int outline;
    int ripple;
    int selected;
    int selectedText;
    int selection;
    int surface;
    int switchOff;
    int text;
    int thumb;
    int track;
    int warning;
    int warningBorder;
    int warningSurface;

    LinearLayout column() { return new LinearLayout(context); }
    LinearLayout row() { return new LinearLayout(context); }
    LinearLayout panel() { return new LinearLayout(context); }
    TextView text(String s, int size, int color, boolean bold) { return new TextView(context); }
    TextView title(String s, int size) { return new TextView(context); }
    TextView heading(String s) { return new TextView(context); }
    TextView notice(String s, boolean warning) { return new TextView(context); }
    Button button(String s) { return new Button(context); }
    Button primaryButton(String s) { return new Button(context); }
    Button destructiveButton(String s) { return new Button(context); }
    Switch toggle(String tag, String title, String desc, boolean checked) { return new Switch(context); }
    void add(LinearLayout parent, View child, int margin) { parent.addView(child); }
    void rule(LinearLayout parent, int margin) {}
    int dp(int i) { return i; }
    GradientDrawable shape(int a, int b, int c) { return new GradientDrawable(); }
    GradientDrawable shape(int a, int b, int c, int d) { return new GradientDrawable(); }
    Drawable interactive(int a, int b, int c) { return null; }
    Drawable interactive(int a, int b, int c, int d) { return null; }
    Drawable interactive(int a, int b, int c, int d, int e) { return null; }
    static int half(int i) { return i / 2; }
    static android.content.res.ColorStateList dimmedWhenDisabled(int i) { return null; }
}
