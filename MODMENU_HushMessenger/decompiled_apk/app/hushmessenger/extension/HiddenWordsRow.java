package app.hushmessenger.extension;

import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class HiddenWordsRow {
    static final int SAVE_DELAY_MILLIS = 300;
    private final SettingsActivity page;
    private boolean typed;
    private EditText words;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable save = new Runnable() { // from class: app.hushmessenger.extension.HiddenWordsRow$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.saveWords();
        }
    };

    HiddenWordsRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        this.words = settingsUi.field(settingsText.get("hidden_words_hint", 200), 200, true);
        this.words.setTag("hidden_words_text");
        this.words.setSaveEnabled(false);
        this.words.setText(Settings.preferences.getString("hidden_words_text", ""));
        TextView textViewText = settingsUi.text(settingsText.get("hidden_words_words", new Object[0]), 14, settingsUi.text, true);
        textViewText.setLabelFor(this.words.getId());
        settingsUi.add(linearLayout, textViewText, 12);
        settingsUi.add(linearLayout, this.words, 8);
        this.words.addTextChangedListener(new TextWatcher() { // from class: app.hushmessenger.extension.HiddenWordsRow.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                HiddenWordsRow.this.typed = true;
                HiddenWordsRow.this.handler.removeCallbacks(HiddenWordsRow.this.save);
                HiddenWordsRow.this.handler.postDelayed(HiddenWordsRow.this.save, 300L);
            }
        });
        this.words.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: app.hushmessenger.extension.HiddenWordsRow$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m116lambda$1$apphushmessengerextensionHiddenWordsRow(view, z);
            }
        });
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("hidden_words_help", new Object[0]), 13, settingsUi.muted, false), 8);
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-HiddenWordsRow, reason: not valid java name */
    /* synthetic */ void m116lambda$1$apphushmessengerextensionHiddenWordsRow(View view, boolean z) {
        if (z) {
            return;
        }
        saveWords();
    }

    void saveWords() {
        this.handler.removeCallbacks(this.save);
        if (this.words == null || !this.typed) {
            return;
        }
        this.typed = false;
        String string = this.words.getText().toString();
        if (string.equals(Settings.preferences.getString("hidden_words_text", ""))) {
            return;
        }
        Settings.preferences.edit().putString("hidden_words_text", string).apply();
    }

    void reload() {
        if (this.words != null) {
            String string = Settings.preferences.getString("hidden_words_text", "");
            if (!string.contentEquals(this.words.getText())) {
                this.words.setText(string);
            }
            this.typed = false;
        }
        this.handler.removeCallbacks(this.save);
    }
}
