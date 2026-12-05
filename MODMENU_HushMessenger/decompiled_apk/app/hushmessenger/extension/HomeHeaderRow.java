package app.hushmessenger.extension;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class HomeHeaderRow {
    private static volatile /* synthetic */ int[] $SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal = null;
    static final int SAVE_DELAY_MILLIS = 300;
    private static Job job;
    private Button choose;
    private final SettingsActivity page;
    private Button remove;
    private TextView status;
    private boolean typed;
    private EditText words;
    static int copyTimeoutMillis = 60000;
    private static WeakReference<HomeHeaderRow> shown = new WeakReference<>(null);
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable save = new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$$ExternalSyntheticLambda4
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.saveWords();
        }
    };

    static /* synthetic */ int[] $SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal() {
        int[] iArr = $SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[HomeHeaderPicture.Refusal.valuesCustom().length];
        try {
            iArr2[HomeHeaderPicture.Refusal.NOT_A_PICTURE.ordinal()] = 2;
        } catch (NoSuchFieldError e) {
        }
        try {
            iArr2[HomeHeaderPicture.Refusal.NOT_SAVED.ordinal()] = 4;
        } catch (NoSuchFieldError e2) {
        }
        try {
            iArr2[HomeHeaderPicture.Refusal.TOO_LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
        }
        try {
            iArr2[HomeHeaderPicture.Refusal.UNREADABLE.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
        }
        $SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal = iArr2;
        return iArr2;
    }

    HomeHeaderRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        shown = new WeakReference<>(this);
        this.words = settingsUi.field(settingsText.get("home_header_words_hint", 30), 30, true);
        this.words.setTag("home_header_text");
        this.words.setSaveEnabled(false);
        this.words.setText(Settings.preferences.getString("home_header_text", ""));
        TextView textViewText = settingsUi.text(settingsText.get("home_header_words", new Object[0]), 14, settingsUi.text, true);
        textViewText.setLabelFor(this.words.getId());
        settingsUi.add(linearLayout, textViewText, 12);
        settingsUi.add(linearLayout, this.words, 8);
        this.words.addTextChangedListener(new TextWatcher() { // from class: app.hushmessenger.extension.HomeHeaderRow.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                HomeHeaderRow.this.typed = true;
                HomeHeaderRow.this.handler.removeCallbacks(HomeHeaderRow.this.save);
                HomeHeaderRow.this.handler.postDelayed(HomeHeaderRow.this.save, 300L);
            }
        });
        this.words.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: app.hushmessenger.extension.HomeHeaderRow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m125lambda$1$apphushmessengerextensionHomeHeaderRow(view, z);
            }
        });
        this.status = settingsUi.text("", 13, settingsUi.muted, false);
        this.status.setTag("home_header_status");
        this.status.setAccessibilityLiveRegion(1);
        settingsUi.add(linearLayout, this.status, 12);
        this.choose = settingsUi.button(settingsText.get("home_header_choose", new Object[0]));
        this.choose.setTag("home_header_choose");
        this.choose.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.HomeHeaderRow$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m126lambda$2$apphushmessengerextensionHomeHeaderRow(view);
            }
        });
        settingsUi.add(linearLayout, this.choose, 8);
        this.remove = settingsUi.destructiveButton(settingsText.get("home_header_remove", new Object[0]));
        this.remove.setTag("home_header_remove");
        this.remove.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.HomeHeaderRow$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m127lambda$3$apphushmessengerextensionHomeHeaderRow(view);
            }
        });
        settingsUi.add(linearLayout, this.remove, 8);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("home_header_help", 20), 13, settingsUi.muted, false), 8);
        refresh();
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-HomeHeaderRow, reason: not valid java name */
    /* synthetic */ void m125lambda$1$apphushmessengerextensionHomeHeaderRow(View view, boolean z) {
        if (z) {
            return;
        }
        saveWords();
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-HomeHeaderRow, reason: not valid java name */
    /* synthetic */ void m126lambda$2$apphushmessengerextensionHomeHeaderRow(View view) {
        pick();
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-HomeHeaderRow, reason: not valid java name */
    /* synthetic */ void m127lambda$3$apphushmessengerextensionHomeHeaderRow(View view) {
        removePicture();
    }

    void saveWords() {
        this.handler.removeCallbacks(this.save);
        if (this.words == null || !this.typed) {
            return;
        }
        this.typed = false;
        String string = this.words.getText().toString();
        if (string.equals(Settings.preferences.getString("home_header_text", ""))) {
            return;
        }
        Settings.preferences.edit().putString("home_header_text", string).apply();
        refresh();
    }

    void reload() {
        if (this.words != null) {
            String string = Settings.preferences.getString("home_header_text", "");
            if (!string.contentEquals(this.words.getText())) {
                this.words.setText(string);
            }
            this.typed = false;
        }
        this.handler.removeCallbacks(this.save);
        refresh();
    }

    void refresh() {
        String str;
        this.page.updateRestartRow();
        if (this.status == null) {
            return;
        }
        SettingsText settingsText = this.page.text;
        boolean zIsFile = HomeHeader.file(this.page).isFile();
        boolean z = job != null;
        String strClean = HomeHeader.clean(Settings.preferences.getString("home_header_text", ""));
        if (z) {
            str = settingsText.get("home_header_copying", new Object[0]);
        } else if (zIsFile) {
            str = settingsText.get("home_header_picture", new Object[0]);
        } else {
            str = strClean.isEmpty() ? settingsText.get("home_header_none", new Object[0]) : settingsText.get("home_header_using_words", new Object[0]);
        }
        if (!str.contentEquals(this.status.getText())) {
            this.status.setText(str);
        }
        this.choose.setEnabled(!z);
        this.remove.setEnabled(!z);
        this.remove.setVisibility(zIsFile ? 0 : 8);
    }

    private void pick() {
        if (job != null) {
            return;
        }
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("image/*"), 7106);
        } catch (ActivityNotFoundException e) {
            this.page.feedback(this.page.text.get("font_file_no_picker", new Object[0]), 1);
        } catch (RuntimeException e2) {
            this.page.feedback(this.page.text.get("font_file_picker_failed", new Object[0]), 1);
        }
    }

    void pictureResult(int i, Intent intent) {
        if (i != -1 || intent == null || intent.getData() == null) {
            return;
        }
        if (!"content".equals(intent.getData().getScheme())) {
            this.page.feedback(this.page.text.get("home_header_unreadable", new Object[0]), 1);
            return;
        }
        if (job != null) {
            this.page.feedback(this.page.text.get("home_header_busy", new Object[0]), 1);
            return;
        }
        Job job2 = new Job(this.page.getApplicationContext(), intent.getData(), this.page.text);
        job = job2;
        refresh();
        job2.handler.postDelayed(job2.deadline, Math.max(1, copyTimeoutMillis));
        try {
            job2.worker.start();
        } catch (OutOfMemoryError | RuntimeException e) {
            Log.w("MessengerLM", "Can't start the header picture copy: " + e.getClass().getSimpleName());
            job2.handler.removeCallbacks(job2.deadline);
            job = null;
            refresh();
            this.page.feedback(this.page.text.get("home_header_not_saved", new Object[0]), 1);
        }
    }

    private void removePicture() {
        if (job != null) {
            return;
        }
        File file = HomeHeader.file(this.page);
        final byte[] bArrKeep = HomeHeaderPicture.keep(file);
        boolean zRemove = HomeHeaderPicture.remove(file);
        refresh();
        this.page.feedback(this.page.text.get(zRemove ? "home_header_removed" : "home_header_remove_failed", new Object[0]), 0);
        if (!zRemove || bArrKeep == null) {
            return;
        }
        this.page.offerUndo(this.page.text.format("home_header_remove", new Object[0]), new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m128lambda$4$apphushmessengerextensionHomeHeaderRow(bArrKeep);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: putBack, reason: merged with bridge method [inline-methods] */
    public void m128lambda$4$apphushmessengerextensionHomeHeaderRow(byte[] bArr) {
        File file = HomeHeader.file(this.page);
        if (job != null || file.isFile()) {
            return;
        }
        boolean zRestore = HomeHeaderPicture.restore(bArr, file);
        refresh();
        if (!zRestore) {
            this.page.feedback(this.page.text.get("home_header_not_saved", new Object[0]), 1);
        }
    }

    static String refusal(SettingsText settingsText, HomeHeaderPicture.Refusal refusal) {
        switch ($SWITCH_TABLE$app$hushmessenger$extension$HomeHeaderPicture$Refusal()[refusal.ordinal()]) {
            case TonePalette.NEUTRAL /* 1 */:
                return settingsText.get("home_header_unreadable", new Object[0]);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return settingsText.get("home_header_not_picture", new Object[0]);
            case 3:
                return settingsText.get("home_header_too_large", 20);
            default:
                return settingsText.get("home_header_not_saved", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HomeHeaderRow shownRow() {
        HomeHeaderRow homeHeaderRow = shown.get();
        if (homeHeaderRow == null || !homeHeaderRow.page.isDestroyed()) {
            return homeHeaderRow;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void say(Context context, String str) {
        HomeHeaderRow homeHeaderRowShownRow = shownRow();
        if (homeHeaderRowShownRow != null) {
            homeHeaderRowShownRow.refresh();
            homeHeaderRowShownRow.page.feedback(str, 1);
        } else {
            if (SettingsActivity.toast != null) {
                SettingsActivity.toast.cancel();
            }
            SettingsActivity.toast = Toast.makeText(context, str, 1);
            SettingsActivity.toast.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class Job implements Runnable {
        static final int GIVEN_UP = 2;
        static final int RUNNING = 0;
        static final int SAVING = 1;

        /* JADX INFO: renamed from: app, reason: collision with root package name */
        final Context f1app;
        final Uri uri;
        final SettingsText words;
        final AtomicInteger state = new AtomicInteger(0);
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable deadline = new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$Job$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.giveUp();
            }
        };
        final Thread worker = new Thread(this, "MessengerLMHeaderCopy");

        Job(Context context, Uri uri, SettingsText settingsText) {
            this.f1app = context;
            this.uri = uri;
            this.words = settingsText;
            this.worker.setDaemon(true);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x008d  */
        @Override // java.lang.Runnable
        public void run() {
            final boolean z;
            Handler handler;
            Runnable runnable;
            final String str = this.words.get("home_header_not_saved", new Object[0]);
            try {
                try {
                    try {
                        try {
                            HomeHeaderPicture.copy(this.f1app.getContentResolver().openInputStream(this.uri), HomeHeader.file(this.f1app), new BooleanSupplier() { // from class: app.hushmessenger.extension.HomeHeaderRow$Job$$ExternalSyntheticLambda0
                                @Override // java.util.function.BooleanSupplier
                                public final boolean getAsBoolean() {
                                    return this.f$0.m130lambda$2$apphushmessengerextensionHomeHeaderRow$Job();
                                }
                            });
                            final String str2 = this.words.get("home_header_saved", new Object[0]);
                            z = this.state.get() == 2;
                            handler = this.handler;
                            runnable = new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$Job$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m129lambda$1$apphushmessengerextensionHomeHeaderRow$Job(z, str2);
                                }
                            };
                        } catch (RuntimeException e) {
                            e = e;
                            Log.e("MessengerLM", "Can't copy the header picture: " + e.getClass().getSimpleName());
                            z = this.state.get() == 2;
                            this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$Job$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m129lambda$1$apphushmessengerextensionHomeHeaderRow$Job(z, str);
                                }
                            });
                            return;
                        }
                    } catch (IOException | RuntimeException e2) {
                        throw new HomeHeaderPicture.Refused(HomeHeaderPicture.Refusal.UNREADABLE, e2.getClass().getSimpleName());
                    }
                } catch (HomeHeaderPicture.Refused e3) {
                    Log.w("MessengerLM", "Header picture not taken: " + String.valueOf(e3.reason));
                    final String strRefusal = HomeHeaderRow.refusal(this.words, e3.reason);
                    z = this.state.get() == 2;
                    handler = this.handler;
                    runnable = new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$Job$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m129lambda$1$apphushmessengerextensionHomeHeaderRow$Job(z, strRefusal);
                        }
                    };
                } catch (LinkageError e4) {
                    e = e4;
                    Log.e("MessengerLM", "Can't copy the header picture: " + e.getClass().getSimpleName());
                    if (this.state.get() == 2) {
                    }
                    this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$Job$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m129lambda$1$apphushmessengerextensionHomeHeaderRow$Job(z, str);
                        }
                    });
                    return;
                } catch (OutOfMemoryError e5) {
                    e = e5;
                    Log.e("MessengerLM", "Can't copy the header picture: " + e.getClass().getSimpleName());
                    if (this.state.get() == 2) {
                    }
                    this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$Job$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m129lambda$1$apphushmessengerextensionHomeHeaderRow$Job(z, str);
                        }
                    });
                    return;
                }
                handler.post(runnable);
            } catch (Throwable th) {
                z = this.state.get() == 2;
                this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.HomeHeaderRow$Job$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m129lambda$1$apphushmessengerextensionHomeHeaderRow$Job(z, str);
                    }
                });
                throw th;
            }
        }

        /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-HomeHeaderRow$Job, reason: not valid java name */
        /* synthetic */ boolean m130lambda$2$apphushmessengerextensionHomeHeaderRow$Job() {
            return this.state.compareAndSet(0, 1);
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-HomeHeaderRow$Job, reason: not valid java name */
        /* synthetic */ void m129lambda$1$apphushmessengerextensionHomeHeaderRow$Job(boolean z, String str) {
            this.handler.removeCallbacks(this.deadline);
            if (HomeHeaderRow.job == this) {
                HomeHeaderRow.job = null;
            }
            if (z) {
                HomeHeaderRow homeHeaderRowShownRow = HomeHeaderRow.shownRow();
                if (homeHeaderRowShownRow != null) {
                    homeHeaderRowShownRow.refresh();
                    return;
                }
                return;
            }
            HomeHeaderRow.say(this.f1app, str);
        }

        void giveUp() {
            if (this.state.compareAndSet(0, 2)) {
                if (HomeHeaderRow.job == this) {
                    HomeHeaderRow.job = null;
                }
                this.worker.interrupt();
                HomeHeaderRow.say(this.f1app, this.words.get("home_header_timeout", new Object[0]));
            }
        }
    }
}
