package app.hushmessenger.extension;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ThemeColors {
    static final int[] ACCENTS = {-16226561, -8691201, -2019220, -1754827, -689152, -13730510, -16742021};
    static final String[] ACCENT_NAMES = {"blue", "purple", "pink", "red", "orange", "green", "teal"};
    static final int DOT_INSET = 6;
    private EditText accentCode;
    private HorizontalScrollView accents;
    private final ThemeDocument document;
    private EditText neutralCode;
    private final SettingsActivity page;
    private RadioButton[] styles;
    private final View[] swatches = new View[ACCENTS.length];
    private Button themeClear;
    private TextView themeStatus;

    ThemeColors(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
        this.document = new ThemeDocument(settingsActivity, new Consumer() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda9
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.useTheme((ThemeFile) obj);
            }
        });
    }

    void documentResult(int i, int i2, Intent intent) {
        this.document.result(i, i2, intent);
    }

    void destroy() {
        this.document.destroy();
    }

    void addTo(LinearLayout linearLayout) {
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        this.themeStatus = settingsUi.text("", 13, settingsUi.muted, false);
        this.themeStatus.setTag("theme_status");
        settingsUi.add(linearLayout, this.themeStatus, 12);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("theme_accents", new Object[0]), 14, settingsUi.text, true), 12);
        LinearLayout linearLayoutRow = settingsUi.row();
        for (int i = 0; i < ACCENTS.length; i++) {
            final int i2 = ACCENTS[i];
            View view = new View(this.page);
            view.setTag(String.format("theme_accent_%06X", Integer.valueOf(16777215 & i2)));
            view.setContentDescription(settingsText.get("theme_accent_" + ACCENT_NAMES[i], new Object[0]));
            view.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.m268lambda$1$apphushmessengerextensionThemeColors(i2, view2);
                }
            });
            linearLayoutRow.addView(view, new LinearLayout.LayoutParams(settingsUi.dp(48), settingsUi.dp(48)));
            this.swatches[i] = view;
        }
        this.accents = new HorizontalScrollView(this.page);
        this.accents.setHorizontalScrollBarEnabled(false);
        this.accents.addView(linearLayoutRow);
        settingsUi.add(linearLayout, this.accents, 2);
        ((LinearLayout.LayoutParams) this.accents.getLayoutParams()).setMarginStart(-settingsUi.dp(DOT_INSET));
        addCodes(linearLayout);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("material_you_style", new Object[0]), 14, settingsUi.text, true), 12);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("material_you_style_help", new Object[0]), 13, settingsUi.muted, false), 4);
        RadioGroup radioGroup = new RadioGroup(this.page);
        radioGroup.setOrientation(1);
        this.styles = new RadioButton[TonePalette.STYLES.length];
        for (int i3 = 0; i3 < this.styles.length; i3++) {
            final String str = TonePalette.STYLES[i3];
            RadioButton radioButtonRadio = this.page.radio("material_you_style_" + str, settingsText.get("material_you_style_" + str, new Object[0]));
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.m269lambda$2$apphushmessengerextensionThemeColors(str, view2);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
            this.styles[i3] = radioButtonRadio;
        }
        settingsUi.add(linearLayout, radioGroup, 4);
        showStyle();
        Button button = settingsUi.button(settingsText.get("theme_paste", new Object[0]));
        button.setTag("theme_paste");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m270lambda$3$apphushmessengerextensionThemeColors(view2);
            }
        });
        settingsUi.add(linearLayout, button, 2);
        Button button2 = settingsUi.button(settingsText.get("theme_copy", new Object[0]));
        button2.setTag("theme_copy");
        button2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m271lambda$4$apphushmessengerextensionThemeColors(view2);
            }
        });
        settingsUi.add(linearLayout, button2, 8);
        Button button3 = settingsUi.button(settingsText.get("theme_file_save", new Object[0]));
        button3.setTag("theme_file_save");
        button3.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m272lambda$5$apphushmessengerextensionThemeColors(view2);
            }
        });
        settingsUi.add(linearLayout, button3, 8);
        Button button4 = settingsUi.button(settingsText.get("theme_file_open", new Object[0]));
        button4.setTag("theme_file_open");
        button4.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m273lambda$6$apphushmessengerextensionThemeColors(view2);
            }
        });
        settingsUi.add(linearLayout, button4, 8);
        this.themeClear = settingsUi.button(settingsText.get("theme_clear", new Object[0]));
        this.themeClear.setTag("theme_clear");
        this.themeClear.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m274lambda$7$apphushmessengerextensionThemeColors(view2);
            }
        });
        settingsUi.add(linearLayout, this.themeClear, 8);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("theme_file_help", new Object[0]), 13, settingsUi.muted, false), 8);
        showTheme();
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m268lambda$1$apphushmessengerextensionThemeColors(int i, View view) {
        pickAccent(i);
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m269lambda$2$apphushmessengerextensionThemeColors(String str, View view) {
        pickStyle(str);
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m270lambda$3$apphushmessengerextensionThemeColors(View view) {
        pasteTheme();
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m271lambda$4$apphushmessengerextensionThemeColors(View view) {
        copyTheme();
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m272lambda$5$apphushmessengerextensionThemeColors(View view) {
        this.document.save(themeInUse());
    }

    /* JADX INFO: renamed from: lambda$6$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m273lambda$6$apphushmessengerextensionThemeColors(View view) {
        this.document.open();
    }

    /* JADX INFO: renamed from: lambda$7$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m274lambda$7$apphushmessengerextensionThemeColors(View view) {
        clearTheme();
    }

    private void addCodes(LinearLayout linearLayout) {
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("theme_codes", new Object[0]), 14, settingsUi.text, true), 12);
        LinearLayout linearLayoutRow = settingsUi.row();
        this.accentCode = codeField(linearLayoutRow, "theme_code_accent", ThemeFile.hex(-2019220), 0);
        this.neutralCode = codeField(linearLayoutRow, "theme_code_neutral", ThemeFile.hex(-15068136), 12);
        settingsUi.add(linearLayout, linearLayoutRow, 4);
        Button button = settingsUi.button(settingsText.get("theme_codes_use", new Object[0]));
        button.setTag("theme_codes_use");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m275lambda$8$apphushmessengerextensionThemeColors(view);
            }
        });
        settingsUi.add(linearLayout, button, 8);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("theme_codes_help", new Object[0]), 13, settingsUi.muted, false), 8);
        fillCodes();
    }

    /* JADX INFO: renamed from: lambda$8$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m275lambda$8$apphushmessengerextensionThemeColors(View view) {
        useCodes();
    }

    private EditText codeField(LinearLayout linearLayout, String str, String str2, int i) {
        SettingsUi settingsUi = this.page.ui;
        LinearLayout linearLayoutColumn = settingsUi.column();
        EditText editTextField = settingsUi.field(str2, 7, true);
        editTextField.setTag(str);
        editTextField.setSaveEnabled(false);
        editTextField.setInputType(528385);
        editTextField.setTextDirection(3);
        TextView textViewText = settingsUi.text(this.page.text.get(str, new Object[0]), 13, settingsUi.muted, false);
        textViewText.setLabelFor(editTextField.getId());
        linearLayoutColumn.addView(textViewText);
        settingsUi.add(linearLayoutColumn, editTextField, 4);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(settingsUi.dp(i));
        linearLayout.addView(linearLayoutColumn, layoutParams);
        return editTextField;
    }

    private void fillCodes() {
        if (this.accentCode == null) {
            return;
        }
        ThemeFile themeFileSaved = ThemeFile.saved();
        String strHex = "";
        this.accentCode.setText((themeFileSaved == null || themeFileSaved.accent == null) ? "" : ThemeFile.hex(themeFileSaved.accent.intValue()));
        EditText editText = this.neutralCode;
        if (themeFileSaved != null && themeFileSaved.neutral != null) {
            strHex = ThemeFile.hex(themeFileSaved.neutral.intValue());
        }
        editText.setText(strHex);
    }

    void useCodes() {
        SettingsText settingsText = this.page.text;
        try {
            Integer numCode = ThemeFile.code(this.accentCode.getText().toString());
            Integer numCode2 = ThemeFile.code(this.neutralCode.getText().toString());
            if (numCode == null && numCode2 == null) {
                this.page.feedback(settingsText.get("theme_codes_empty", new Object[0]), 1);
                return;
            }
            Runnable runnableKeep = keep();
            Settings.preferences.edit().putString("material_you_theme", new ThemeFile("", numCode, numCode2, null).encode()).apply();
            this.page.refreshChoices();
            showTheme();
            this.page.feedback(settingsText.get("theme_pasted", new Object[0]), 0);
            this.page.offerUndo(settingsText.format("theme_change", new Object[0]), runnableKeep);
        } catch (IllegalArgumentException e) {
            this.page.feedback(settingsText.get("theme_codes_invalid", new Object[0]), 1);
        }
    }

    private void showTheme() {
        String str;
        SettingsText settingsText = this.page.text;
        SettingsUi settingsUi = this.page.ui;
        ThemeFile themeFileSaved = ThemeFile.saved();
        this.page.keepInPlace(this.accents);
        TextView textView = this.themeStatus;
        if (themeFileSaved == null) {
            str = settingsText.get("theme_status_wallpaper", new Object[0]);
        } else {
            str = themeFileSaved.name.isEmpty() ? settingsText.get("theme_status_unnamed", new Object[0]) : settingsText.get("theme_status_saved", themeFileSaved.name);
        }
        textView.setText(str);
        this.themeClear.setVisibility(themeFileSaved == null ? 8 : 0);
        fillCodes();
        for (int i = 0; i < ACCENTS.length; i++) {
            boolean z = (themeFileSaved == null || themeFileSaved.accent == null || themeFileSaved.accent.intValue() != ACCENTS[i]) ? false : true;
            GradientDrawable gradientDrawableShape = settingsUi.shape(ACCENTS[i], 0, 10);
            gradientDrawableShape.setStroke(settingsUi.dp(z ? 3 : 1), z ? settingsUi.text : settingsUi.line);
            this.swatches[i].setBackground(new InsetDrawable((Drawable) new RippleDrawable(ColorStateList.valueOf(settingsUi.ripple), gradientDrawableShape, null), settingsUi.dp(DOT_INSET)));
            this.swatches[i].setSelected(z);
        }
    }

    void showStyle() {
        if (this.styles == null) {
            return;
        }
        int iIndexOf = Arrays.asList(TonePalette.STYLES).indexOf(MaterialYouTheme.style());
        int i = 0;
        while (i < this.styles.length) {
            this.styles[i].setChecked(i == Math.max(0, iIndexOf));
            i++;
        }
    }

    private void pickStyle(String str) {
        if (str.equals(MaterialYouTheme.style())) {
            return;
        }
        SharedPreferences.Editor editorEdit = Settings.preferences.edit();
        if (TonePalette.STYLES[0].equals(str)) {
            editorEdit.remove("material_you_style");
        } else {
            editorEdit.putString("material_you_style", str);
        }
        editorEdit.apply();
        showStyle();
        this.page.feedback(this.page.text.get("material_you_style_changed", this.page.text.get("material_you_style_" + str, new Object[0])), 0);
    }

    private void pickAccent(int i) {
        Runnable runnableKeep = keep();
        ThemeFile themeFileSaved = ThemeFile.saved();
        Settings.preferences.edit().putString("material_you_theme", new ThemeFile("", Integer.valueOf(i), themeFileSaved == null ? null : themeFileSaved.neutral, null).encode()).apply();
        this.page.refreshChoices();
        showTheme();
        this.page.feedback(this.page.text.get("theme_accent_saved", new Object[0]), 0);
        this.page.offerUndo(this.page.text.format("theme_change", new Object[0]), runnableKeep);
    }

    private Runnable keep() {
        SharedPreferences sharedPreferences = Settings.preferences;
        final String string = sharedPreferences.getString("material_you_theme", null);
        final Boolean boolValueOf = sharedPreferences.contains("material_you_black") ? Boolean.valueOf(sharedPreferences.getBoolean("material_you_black", false)) : null;
        return new Runnable() { // from class: app.hushmessenger.extension.ThemeColors$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m276lambda$9$apphushmessengerextensionThemeColors(string, boolValueOf);
            }
        };
    }

    /* JADX INFO: renamed from: lambda$9$app-hushmessenger-extension-ThemeColors, reason: not valid java name */
    /* synthetic */ void m276lambda$9$apphushmessengerextensionThemeColors(String str, Boolean bool) {
        SharedPreferences.Editor editorEdit = Settings.preferences.edit();
        if (str == null) {
            editorEdit.remove("material_you_theme");
        } else {
            editorEdit.putString("material_you_theme", str);
        }
        if (bool == null) {
            editorEdit.remove("material_you_black");
        } else {
            editorEdit.putBoolean("material_you_black", bool.booleanValue());
        }
        editorEdit.apply();
        this.page.refreshChoices();
        showTheme();
    }

    private void pasteTheme() {
        SettingsText settingsText = this.page.text;
        try {
            ClipboardManager clipboardManager = (ClipboardManager) this.page.getSystemService(ClipboardManager.class);
            CharSequence text = null;
            ClipData primaryClip = (clipboardManager == null || !clipboardManager.hasPrimaryClip()) ? null : clipboardManager.getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() != 0) {
                text = primaryClip.getItemAt(0).getText();
            }
            if (text != null && !text.toString().trim().isEmpty()) {
                useTheme(ThemeFile.parse(text.toString()));
                return;
            }
            this.page.feedback(settingsText.get("theme_paste_empty", new Object[0]), 1);
        } catch (RuntimeException e) {
            Log.w("MessengerLM", "Can't read that theme", e);
            this.page.feedback(settingsText.get("theme_paste_invalid", new Object[0]), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void useTheme(ThemeFile themeFile) {
        SettingsText settingsText = this.page.text;
        Runnable runnableKeep = keep();
        SharedPreferences.Editor editorPutString = Settings.preferences.edit().putString("material_you_theme", themeFile.withPureBlack(null).encode());
        if (themeFile.pureBlack != null) {
            editorPutString.putBoolean("material_you_black", themeFile.pureBlack.booleanValue());
        }
        editorPutString.apply();
        this.page.refreshChoices();
        showTheme();
        this.page.feedback(settingsText.get("theme_pasted", new Object[0]), 0);
        this.page.offerUndo(settingsText.format("theme_change", new Object[0]), runnableKeep);
    }

    private static ThemeFile themeInUse() {
        ThemeFile themeFileSaved = ThemeFile.saved();
        if (themeFileSaved == null) {
            TonePalette tonePalettePalette = MaterialYouTheme.palette();
            themeFileSaved = new ThemeFile("", Integer.valueOf(tonePalettePalette.tone(0, 40)), Integer.valueOf(tonePalettePalette.tone(1, 50)), null);
        }
        return themeFileSaved.withPureBlack(Boolean.valueOf(Settings.preferences.getBoolean("material_you_black", false)));
    }

    private void copyTheme() {
        SettingsText settingsText = this.page.text;
        try {
            String strEncode = themeInUse().encode();
            ClipboardManager clipboardManager = (ClipboardManager) this.page.getSystemService(ClipboardManager.class);
            if (clipboardManager == null) {
                throw new IllegalStateException("Clipboard unavailable");
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText(settingsText.get("theme_copy", new Object[0]), strEncode));
            if (Build.VERSION.SDK_INT < 33) {
                this.page.feedback(settingsText.get("theme_copied", new Object[0]), 0);
            }
        } catch (RuntimeException e) {
            Log.e("MessengerLM", "Can't copy the theme", e);
            this.page.feedback(settingsText.get("theme_copy_failed", new Object[0]), 1);
        }
    }

    private void clearTheme() {
        Runnable runnableKeep = keep();
        Settings.preferences.edit().remove("material_you_theme").apply();
        showTheme();
        this.page.feedback(this.page.text.get("theme_cleared", new Object[0]), 0);
        this.page.offerUndo(this.page.text.format("theme_change", new Object[0]), runnableKeep);
    }
}
