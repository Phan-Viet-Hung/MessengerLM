package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Insets;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class SettingsDialog extends LinearLayout {
    final LinearLayout actions;
    final LinearLayout body;
    private boolean compact;
    final Dialog dialog;
    private final LinearLayout header;
    final ScrollView scroll;
    private final LinearLayout scrolled;
    private final SettingsUi ui;

    SettingsDialog(Activity activity, final SettingsUi settingsUi, SettingsText settingsText, String str, String str2) {
        super(activity);
        this.ui = settingsUi;
        this.dialog = new Dialog(activity);
        setTag("settings_dialog");
        setOrientation(1);
        setBackgroundColor(settingsUi.dialog);
        setPadding(settingsUi.dp(20), settingsUi.dp(20), settingsUi.dp(20), settingsUi.dp(16));
        setLayoutDirection(settingsText.layoutDirection());
        if (settingsText.layoutDirection() == 1) {
            setTextDirection(4);
        }
        setAccessibilityPaneTitle(str);
        this.header = settingsUi.column();
        TextView textViewTitle = settingsUi.title(str, 20);
        textViewTitle.setTypeface(Typeface.create("sans-serif-medium", 0));
        textViewTitle.setTag("dialog_title");
        textViewTitle.setAccessibilityHeading(true);
        this.header.addView(textViewTitle);
        TextView textViewText = settingsUi.text(str2, 14, settingsUi.muted, false);
        textViewText.setTag("dialog_hint");
        settingsUi.add(this.header, textViewText, 8);
        this.header.setPadding(0, 0, 0, settingsUi.dp(16));
        this.body = settingsUi.column();
        this.body.setPadding(0, 0, 0, settingsUi.dp(12));
        this.actions = settingsUi.row();
        this.actions.setTag("dialog_actions");
        this.actions.setGravity(8388629);
        this.actions.setBackground(settingsUi.topEdge(settingsUi.dialog));
        this.actions.setPadding(0, settingsUi.dp(16), 0, 0);
        if (settingsUi.largeText) {
            this.actions.setOrientation(1);
        }
        this.scrolled = settingsUi.column();
        this.scrolled.addView(this.body);
        this.scroll = new ScrollView(activity);
        this.scroll.setTag("dialog_scroll");
        this.scroll.setFillViewport(true);
        this.scroll.setClipToPadding(false);
        this.scroll.addView(this.scrolled);
        addView(this.header, new LinearLayout.LayoutParams(-1, -2));
        addView(this.scroll, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        addView(this.actions, new LinearLayout.LayoutParams(-1, -2));
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: app.hushmessenger.extension.SettingsDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return this.f$0.m251lambda$0$apphushmessengerextensionSettingsDialog(settingsUi, view, windowInsets);
            }
        });
        this.dialog.setContentView(this);
        if (this.dialog.getWindow() != null) {
            this.dialog.getWindow().setBackgroundDrawable(new ColorDrawable(settingsUi.dialog));
            this.dialog.getWindow().setSoftInputMode(16);
            this.dialog.getWindow().setStatusBarColor(settingsUi.dialog);
            this.dialog.getWindow().setNavigationBarColor(settingsUi.dialog);
            this.dialog.getWindow().getDecorView().setSystemUiVisibility((settingsUi.light ? 8208 : 0) | 1792);
            if (Build.VERSION.SDK_INT >= 30) {
                this.dialog.getWindow().setDecorFitsSystemWindows(false);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-SettingsDialog, reason: not valid java name */
    /* synthetic */ WindowInsets m251lambda$0$apphushmessengerextensionSettingsDialog(SettingsUi settingsUi, View view, WindowInsets windowInsets) {
        int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        int systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        if (displayCutout != null) {
            systemWindowInsetLeft = Math.max(systemWindowInsetLeft, displayCutout.getSafeInsetLeft());
            systemWindowInsetTop = Math.max(systemWindowInsetTop, displayCutout.getSafeInsetTop());
            systemWindowInsetRight = Math.max(systemWindowInsetRight, displayCutout.getSafeInsetRight());
            systemWindowInsetBottom = Math.max(systemWindowInsetBottom, displayCutout.getSafeInsetBottom());
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
            systemWindowInsetLeft = Math.max(systemWindowInsetLeft, insets.left);
            systemWindowInsetTop = Math.max(systemWindowInsetTop, insets.top);
            systemWindowInsetRight = Math.max(systemWindowInsetRight, insets.right);
            systemWindowInsetBottom = Math.max(systemWindowInsetBottom, insets.bottom);
        }
        setPadding(settingsUi.dp(20) + systemWindowInsetLeft, settingsUi.dp(20) + systemWindowInsetTop, settingsUi.dp(20) + systemWindowInsetRight, settingsUi.dp(16) + systemWindowInsetBottom);
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets().consumeDisplayCutout();
    }

    void action(Button button) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.ui.largeText ? -1 : 0, -2, !this.ui.largeText ? 1 : 0);
        if (this.actions.getChildCount() > 0) {
            if (this.ui.largeText) {
                layoutParams.topMargin = this.ui.dp(8);
            } else {
                layoutParams.setMarginStart(this.ui.dp(12));
            }
        }
        this.actions.addView(button, layoutParams);
    }

    void show() {
        this.dialog.show();
        if (this.dialog.getWindow() != null) {
            this.dialog.getWindow().setLayout(-1, -1);
            this.dialog.getWindow().setSoftInputMode(16);
        }
        requestApplyInsets();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int iMax = Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight());
        int iMax2 = Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom());
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.header.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.actions.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        boolean z = (this.header.getMeasuredHeight() + this.actions.getMeasuredHeight()) + this.ui.dp(96) > iMax2;
        if (z != this.compact) {
            this.compact = z;
            detach(this.header);
            detach(this.actions);
            if (this.compact) {
                this.scrolled.addView(this.header, 0, new LinearLayout.LayoutParams(-1, -2));
                this.scrolled.addView(this.actions, new LinearLayout.LayoutParams(-1, -2));
            } else {
                addView(this.header, 0, new LinearLayout.LayoutParams(-1, -2));
                addView(this.actions, new LinearLayout.LayoutParams(-1, -2));
            }
        }
        super.onMeasure(i, i2);
    }

    private static void detach(View view) {
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }
}
