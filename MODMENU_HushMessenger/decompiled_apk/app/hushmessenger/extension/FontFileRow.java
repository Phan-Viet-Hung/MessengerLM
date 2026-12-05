package app.hushmessenger.extension;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.Closeable;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class FontFileRow {
    private static volatile /* synthetic */ int[] $SWITCH_TABLE$app$hushmessenger$extension$FontFile$Refusal = null;
    static final int MAX_FONT_NAME = 80;
    private static volatile FontJob fontJob;
    private static String fontWriteMessage;
    private static int fontWrites;
    private static int phoneFontWrites;
    private LinearLayout fontAdjust;
    private Button fontChoose;
    private Button fontDown;
    private Button fontLarger;
    private Button fontPhone;
    private TextView fontShift;
    private TextView fontSize;
    private Button fontSmaller;
    private TextView fontStatus;
    private Button fontStop;
    private Button fontUp;
    private final SettingsActivity page;
    static final String[] FONT_TYPES = {"font/ttf", "font/otf", "font/collection", "font/sfnt", "application/x-font-ttf", "application/x-font-otf", "application/font-sfnt", "application/vnd.ms-opentype", "application/octet-stream"};
    private static final Semaphore fontSlots = new Semaphore(2);
    static int fontTimeoutMillis = 60000;
    static final ExecutorService FONT_WRITES = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda8
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return FontFileRow.lambda$0(runnable);
        }
    });
    private static WeakReference<FontFileRow> fontPage = new WeakReference<>(null);

    static /* synthetic */ int[] $SWITCH_TABLE$app$hushmessenger$extension$FontFile$Refusal() {
        int[] iArr = $SWITCH_TABLE$app$hushmessenger$extension$FontFile$Refusal;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[FontFile.Refusal.valuesCustom().length];
        try {
            iArr2[FontFile.Refusal.NOT_A_FONT.ordinal()] = 2;
        } catch (NoSuchFieldError e) {
        }
        try {
            iArr2[FontFile.Refusal.NOT_SAVED.ordinal()] = 5;
        } catch (NoSuchFieldError e2) {
        }
        try {
            iArr2[FontFile.Refusal.TOO_LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
        }
        try {
            iArr2[FontFile.Refusal.UNREADABLE.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
        }
        try {
            iArr2[FontFile.Refusal.WONT_LOAD.ordinal()] = 4;
        } catch (NoSuchFieldError e5) {
        }
        $SWITCH_TABLE$app$hushmessenger$extension$FontFile$Refusal = iArr2;
        return iArr2;
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMFontSave");
        thread.setDaemon(true);
        return thread;
    }

    FontFileRow(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void addTo(LinearLayout linearLayout) {
        SettingsUi settingsUi = this.page.ui;
        SettingsText settingsText = this.page.text;
        fontPage = new WeakReference<>(this);
        this.fontStatus = settingsUi.text("", 13, settingsUi.muted, false);
        this.fontStatus.setTag("font_file_status");
        this.fontStatus.setAccessibilityLiveRegion(1);
        settingsUi.add(linearLayout, this.fontStatus, 8);
        this.fontChoose = settingsUi.button(settingsText.get("font_file_choose", new Object[0]));
        this.fontChoose.setTag("font_file");
        this.fontChoose.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m98lambda$1$apphushmessengerextensionFontFileRow(view);
            }
        });
        settingsUi.add(linearLayout, this.fontChoose, 8);
        this.fontStop = settingsUi.button(settingsText.get("font_file_stop", new Object[0]));
        this.fontStop.setTag("font_file_stop");
        this.fontStop.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FontFileRow.lambda$2(view);
            }
        });
        settingsUi.add(linearLayout, this.fontStop, 8);
        this.fontPhone = settingsUi.button(settingsText.get("font_phone", new Object[0]));
        this.fontPhone.setTag("font_phone");
        this.fontPhone.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m99lambda$3$apphushmessengerextensionFontFileRow(view);
            }
        });
        settingsUi.add(linearLayout, this.fontPhone, 8);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("font_file_help", new Object[0]), 13, settingsUi.muted, false), 8);
        this.fontAdjust = new LinearLayout(this.page);
        this.fontAdjust.setTag("font_adjust");
        this.fontAdjust.setOrientation(1);
        this.fontSize = settingsUi.text("", 14, settingsUi.text, false);
        this.fontSize.setTag("font_size_value");
        this.fontSmaller = settingsUi.button(settingsText.get("font_size_smaller", new Object[0]));
        this.fontSmaller.setTag("font_size_smaller");
        this.fontSmaller.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m100lambda$4$apphushmessengerextensionFontFileRow(view);
            }
        });
        this.fontLarger = settingsUi.button(settingsText.get("font_size_larger", new Object[0]));
        this.fontLarger.setTag("font_size_larger");
        this.fontLarger.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m101lambda$5$apphushmessengerextensionFontFileRow(view);
            }
        });
        fontAdjustRow(this.fontSize, this.fontSmaller, this.fontLarger);
        this.fontShift = settingsUi.text("", 14, settingsUi.text, false);
        this.fontShift.setTag("font_shift_value");
        this.fontUp = settingsUi.button(settingsText.get("font_shift_up_button", new Object[0]));
        this.fontUp.setTag("font_shift_up");
        this.fontUp.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m102lambda$6$apphushmessengerextensionFontFileRow(view);
            }
        });
        this.fontDown = settingsUi.button(settingsText.get("font_shift_down_button", new Object[0]));
        this.fontDown.setTag("font_shift_down");
        this.fontDown.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m103lambda$7$apphushmessengerextensionFontFileRow(view);
            }
        });
        fontAdjustRow(this.fontShift, this.fontUp, this.fontDown);
        settingsUi.add(this.fontAdjust, settingsUi.text(settingsText.get("font_adjust_help", new Object[0]), 13, settingsUi.muted, false), 8);
        settingsUi.add(linearLayout, this.fontAdjust, 4);
        refreshFontFile();
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-FontFileRow, reason: not valid java name */
    /* synthetic */ void m98lambda$1$apphushmessengerextensionFontFileRow(View view) {
        pickFontFile();
    }

    static /* synthetic */ void lambda$2(View view) {
        FontJob fontJob2 = fontJob;
        if (fontJob2 != null) {
            fontJob2.stop("font_file_stopped");
        }
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-FontFileRow, reason: not valid java name */
    /* synthetic */ void m99lambda$3$apphushmessengerextensionFontFileRow(View view) {
        usePhoneFont();
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-FontFileRow, reason: not valid java name */
    /* synthetic */ void m100lambda$4$apphushmessengerextensionFontFileRow(View view) {
        stepFont("custom_font_scale", -5);
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-FontFileRow, reason: not valid java name */
    /* synthetic */ void m101lambda$5$apphushmessengerextensionFontFileRow(View view) {
        stepFont("custom_font_scale", 5);
    }

    /* JADX INFO: renamed from: lambda$6$app-hushmessenger-extension-FontFileRow, reason: not valid java name */
    /* synthetic */ void m102lambda$6$apphushmessengerextensionFontFileRow(View view) {
        stepFont("custom_font_shift", -2);
    }

    /* JADX INFO: renamed from: lambda$7$app-hushmessenger-extension-FontFileRow, reason: not valid java name */
    /* synthetic */ void m103lambda$7$apphushmessengerextensionFontFileRow(View view) {
        stepFont("custom_font_shift", 2);
    }

    private void fontAdjustRow(TextView textView, Button button, Button button2) {
        SettingsUi settingsUi = this.page.ui;
        textView.setAccessibilityLiveRegion(1);
        LinearLayout linearLayoutRow = settingsUi.row();
        if (settingsUi.largeText) {
            settingsUi.add(this.fontAdjust, textView, 16);
        } else {
            linearLayoutRow.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(settingsUi.largeText ? 0 : -2, -2, settingsUi.largeText ? 1.0f : 0.0f);
        linearLayoutRow.addView(button, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.setMarginStart(settingsUi.dp(8));
        if (!settingsUi.largeText) {
            layoutParams.setMarginStart(settingsUi.dp(8));
        }
        linearLayoutRow.addView(button2, new LinearLayout.LayoutParams(layoutParams2));
        settingsUi.add(this.fontAdjust, linearLayoutRow, 8);
    }

    private void stepFont(final String str, final int i) {
        final SettingsText settingsText = this.page.text;
        if (fontJob != null) {
            return;
        }
        final SharedPreferences sharedPreferences = Settings.preferences;
        writeFont(this.page.getApplicationContext(), new Callable() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FontFileRow.lambda$8(str, sharedPreferences, i, settingsText);
            }
        }, settingsText.get("font_adjust_failed", new Object[0]), 0, false);
    }

    static /* synthetic */ String lambda$8(String str, SharedPreferences sharedPreferences, int i, SettingsText settingsText) throws Exception {
        boolean zEquals = "custom_font_scale".equals(str);
        synchronized (FontFile.LOCK) {
            if (sharedPreferences.getString("custom_font_name", "").isEmpty()) {
                return null;
            }
            int iScale = zEquals ? OwnFont.scale(sharedPreferences) : OwnFont.shift(sharedPreferences);
            int iMax = zEquals ? Math.max(70, Math.min(160, i + iScale)) : Math.max(-20, Math.min(20, i + iScale));
            if (iMax == iScale) {
                return null;
            }
            if (!OwnFont.save(sharedPreferences, str, Integer.valueOf(iMax))) {
                throw new IllegalStateException("Not saved");
            }
            return settingsText.get("font_adjust_saved", zEquals ? fontSizeText(settingsText, iMax) : fontShiftText(settingsText, iMax));
        }
    }

    private void writeFont(final Context context, final Callable<String> callable, final String str, final int i, final boolean z) {
        fontWrites++;
        if (z) {
            phoneFontWrites++;
        }
        refreshFontFile();
        final Handler handler = new Handler(Looper.getMainLooper());
        FONT_WRITES.execute(new Runnable() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                FontFileRow.lambda$9(callable, str, handler, z, context, i);
            }
        });
    }

    static /* synthetic */ void lambda$9(Callable callable, String str, Handler handler, final boolean z, final Context context, final int i) {
        final boolean z2;
        final String str2;
        try {
            str2 = (String) callable.call();
            z2 = true;
        } catch (Exception | LinkageError e) {
            Log.w("MessengerLM", "Can't save the font choice: " + e.getClass().getSimpleName());
            z2 = false;
            str2 = str;
        }
        handler.post(new Runnable() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                FontFileRow.lambda$10(z, str2, z2, context, i);
            }
        });
    }

    static /* synthetic */ void lambda$10(boolean z, String str, boolean z2, Context context, int i) {
        fontWrites--;
        if (z) {
            phoneFontWrites--;
        }
        if (str != null) {
            fontWriteMessage = str;
        }
        FontFileRow fontFileRowShownFontPage = shownFontPage();
        if (fontFileRowShownFontPage != null) {
            fontFileRowShownFontPage.refreshFontFile();
        }
        if ((!z2 || fontWrites == 0) && fontWriteMessage != null) {
            sayFont(context, fontFileRowShownFontPage, fontWriteMessage, i);
            fontWriteMessage = null;
        }
    }

    private static String fontSizeText(SettingsText settingsText, int i) {
        return settingsText.get("font_size", Integer.valueOf(i));
    }

    private static String fontShiftText(SettingsText settingsText, int i) {
        if (i == 0) {
            return settingsText.get("font_shift_none", new Object[0]);
        }
        return settingsText.get(i > 0 ? "font_shift_down" : "font_shift_up", Integer.valueOf(Math.abs(i)));
    }

    void refreshFontFile() {
        String str;
        SettingsText settingsText = this.page.text;
        this.page.updateRestartRow();
        if (this.fontStatus == null) {
            return;
        }
        String string = Settings.preferences.getString("custom_font_name", "");
        boolean zIsFile = FontFile.file(this.page).isFile();
        boolean z = fontJob != null;
        boolean z2 = Settings.preferences.getBoolean("custom_font", false);
        boolean z3 = fontWrites > 0;
        boolean z4 = phoneFontWrites > 0;
        boolean z5 = !z && fontSlots.availablePermits() == 0;
        if (z) {
            str = settingsText.get("font_file_copying", new Object[0]);
        } else if (string.isEmpty()) {
            str = settingsText.get(z2 ? "font_file_none" : "font_file_none_off", 20);
        } else if (zIsFile) {
            str = settingsText.get(z2 ? "font_file_using" : "font_file_picked_off", string);
        } else {
            str = settingsText.get("font_file_missing", string);
        }
        if (z5) {
            str = str + " " + settingsText.get("font_file_stuck", new Object[0]);
        }
        if (!str.contentEquals(this.fontStatus.getText())) {
            this.fontStatus.setText(str);
        }
        this.fontChoose.setEnabled((z || z3 || z5) ? false : true);
        int i = 8;
        this.fontStop.setVisibility(z ? 0 : 8);
        this.fontPhone.setEnabled((z || z3) ? false : true);
        this.fontPhone.setVisibility((!string.isEmpty() || zIsFile) ? 0 : 8);
        LinearLayout linearLayout = this.fontAdjust;
        if (!string.isEmpty() && zIsFile) {
            i = 0;
        }
        linearLayout.setVisibility(i);
        SharedPreferences sharedPreferences = Settings.preferences;
        int iScale = OwnFont.scale(sharedPreferences);
        int iShift = OwnFont.shift(sharedPreferences);
        String strFontSizeText = fontSizeText(settingsText, iScale);
        String strFontShiftText = fontShiftText(settingsText, iShift);
        if (!strFontSizeText.contentEquals(this.fontSize.getText())) {
            this.fontSize.setText(strFontSizeText);
        }
        if (!strFontShiftText.contentEquals(this.fontShift.getText())) {
            this.fontShift.setText(strFontShiftText);
        }
        this.fontSmaller.setEnabled((z || z4 || iScale <= 70) ? false : true);
        this.fontLarger.setEnabled((z || z4 || iScale >= 160) ? false : true);
        this.fontUp.setEnabled((z || z4 || iShift <= -20) ? false : true);
        this.fontDown.setEnabled((z || z4 || iShift >= 20) ? false : true);
    }

    private void pickFontFile() {
        SettingsText settingsText = this.page.text;
        if (fontJob != null || fontWrites > 0) {
            return;
        }
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("*/*").putExtra("android.intent.extra.MIME_TYPES", FONT_TYPES), 7103);
        } catch (ActivityNotFoundException e) {
            this.page.feedback(settingsText.get("font_file_no_picker", new Object[0]), 1);
        } catch (RuntimeException e2) {
            this.page.feedback(settingsText.get("font_file_picker_failed", new Object[0]), 1);
        }
    }

    void copyFontFile(Uri uri) {
        SettingsText settingsText = this.page.text;
        if (fontJob != null || fontWrites > 0 || !fontSlots.tryAcquire()) {
            this.page.feedback(settingsText.get("font_file_busy", new Object[0]), 1);
            return;
        }
        FontJob fontJob2 = new FontJob(this.page.getApplicationContext(), Settings.preferences, uri, settingsText);
        fontJob = fontJob2;
        refreshFontFile();
        fontJob2.handler.postDelayed(fontJob2.deadline, Math.max(1, fontTimeoutMillis));
        try {
            fontJob2.worker.start();
        } catch (OutOfMemoryError | RuntimeException e) {
            Log.w("MessengerLM", "Can't start the font copy: " + e.getClass().getSimpleName());
            fontJob2.handler.removeCallbacks(fontJob2.deadline);
            fontJob = null;
            fontSlots.release();
            refreshFontFile();
            this.page.feedback(settingsText.get("font_file_busy", new Object[0]), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class FontJob implements Runnable {
        static final int FINISHED = 3;
        static final int RUNNING = 0;
        static final int SAVING = 1;
        static final int STOPPED = 2;

        /* JADX INFO: renamed from: app, reason: collision with root package name */
        final Context f0app;
        volatile Closeable input;
        final SharedPreferences prefs;
        final Uri uri;
        final SettingsText words;
        final AtomicInteger state = new AtomicInteger(0);
        final CancellationSignal cancellation = new CancellationSignal();
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable deadline = new Runnable() { // from class: app.hushmessenger.extension.FontFileRow$FontJob$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m104lambda$0$apphushmessengerextensionFontFileRow$FontJob();
            }
        };
        final Thread worker = new Thread(this, "MessengerLMFontCopy");

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-FontFileRow$FontJob, reason: not valid java name */
        /* synthetic */ void m104lambda$0$apphushmessengerextensionFontFileRow$FontJob() {
            stop("font_file_timeout", false);
        }

        FontJob(Context context, SharedPreferences sharedPreferences, Uri uri, SettingsText settingsText) {
            this.f0app = context;
            this.prefs = sharedPreferences;
            this.uri = uri;
            this.words = settingsText;
            this.worker.setDaemon(true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6, types: [app.hushmessenger.extension.SettingsText] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v11, types: [java.util.concurrent.atomic.AtomicInteger] */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v15 */
        /* JADX WARN: Type inference failed for: r2v16 */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v21 */
        /* JADX WARN: Type inference failed for: r2v22 */
        /* JADX WARN: Type inference failed for: r2v23 */
        /* JADX WARN: Type inference failed for: r2v24 */
        /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Closeable] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            ?? r0 = "font_file_not_saved";
            ?? r1 = 1;
            ?? r2 = 0;
            try {
                try {
                    final String strCopyFont = FontFileRow.copyFont(this);
                    this.input = null;
                    boolean zCompareAndSet = this.state.compareAndSet(0, FINISHED);
                    ?? r3 = zCompareAndSet;
                    if (!zCompareAndSet) {
                        AtomicInteger atomicInteger = this.state;
                        atomicInteger.compareAndSet(1, FINISHED);
                        r3 = atomicInteger;
                    }
                    FontFileRow.fontSlots.release();
                    ?? r4 = r3;
                    if (strCopyFont == null) {
                        Object[] objArr = new Object[0];
                        strCopyFont = this.words.get("font_file_not_saved", objArr);
                        r4 = objArr;
                    }
                    r0 = this.handler;
                    r1 = new Runnable() { // from class: app.hushmessenger.extension.FontFileRow$FontJob$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m105lambda$1$apphushmessengerextensionFontFileRow$FontJob(strCopyFont);
                        }
                    };
                    r2 = r4;
                } finally {
                    this.input = r2;
                    if (!this.state.compareAndSet(0, FINISHED)) {
                        this.state.compareAndSet(r1, FINISHED);
                    }
                    FontFileRow.fontSlots.release();
                    final String str = this.words.get(r0, new Object[0]);
                    this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.FontFileRow$FontJob$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m105lambda$1$apphushmessengerextensionFontFileRow$FontJob(str);
                        }
                    });
                }
            } catch (LinkageError | RuntimeException e) {
                Log.e("MessengerLM", "Can't copy the font file: " + e.getClass().getSimpleName());
                this.input = null;
                if (!this.state.compareAndSet(0, FINISHED)) {
                    this.state.compareAndSet(1, FINISHED);
                }
                FontFileRow.fontSlots.release();
                final String str2 = this.words.get("font_file_not_saved", new Object[0]);
                Handler handler = this.handler;
                Runnable runnable = new Runnable() { // from class: app.hushmessenger.extension.FontFileRow$FontJob$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m105lambda$1$apphushmessengerextensionFontFileRow$FontJob(str2);
                    }
                };
                handler.post(runnable);
                r0 = str2;
                r1 = handler;
                r2 = runnable;
            }
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-FontFileRow$FontJob, reason: not valid java name */
        /* synthetic */ void m105lambda$1$apphushmessengerextensionFontFileRow$FontJob(String str) {
            this.handler.removeCallbacks(this.deadline);
            if (FontFileRow.fontJob == this) {
                FontFileRow.fontJob = null;
            }
            if (this.state.get() == 2) {
                FontFileRow fontFileRowShownFontPage = FontFileRow.shownFontPage();
                if (fontFileRowShownFontPage != null) {
                    fontFileRowShownFontPage.refreshFontFile();
                    return;
                }
                return;
            }
            FontFileRow.fontDone(this.f0app, str);
        }

        boolean startSaving() {
            return this.state.compareAndSet(0, 1);
        }

        boolean stopped() {
            return this.state.get() == 2;
        }

        void stop(String str) {
            stop(str, true);
        }

        void stop(String str, boolean z) {
            if (!this.state.compareAndSet(0, 2)) {
                if (!z || this.state.get() != 1) {
                    return;
                }
                FontFileRow.sayFont(this.f0app, FontFileRow.shownFontPage(), this.words.get("font_file_finishing", new Object[0]), 0);
                return;
            }
            this.handler.removeCallbacks(this.deadline);
            if (FontFileRow.fontJob == this) {
                FontFileRow.fontJob = null;
            }
            this.worker.interrupt();
            Thread thread = new Thread(new Runnable() { // from class: app.hushmessenger.extension.FontFileRow$FontJob$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m106lambda$2$apphushmessengerextensionFontFileRow$FontJob();
                }
            }, "MessengerLMFontStop");
            thread.setDaemon(true);
            thread.start();
            FontFileRow.fontDone(this.f0app, this.words.get(str, new Object[0]));
        }

        /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-FontFileRow$FontJob, reason: not valid java name */
        /* synthetic */ void m106lambda$2$apphushmessengerextensionFontFileRow$FontJob() {
            Closeable closeable;
            try {
                this.cancellation.cancel();
                closeable = this.input;
                if (closeable == null) {
                    return;
                }
            } catch (RuntimeException e) {
                closeable = this.input;
                if (closeable == null) {
                    return;
                }
            } catch (Throwable th) {
                Closeable closeable2 = this.input;
                if (closeable2 != null) {
                    try {
                        closeable2.close();
                    } catch (IOException e2) {
                    } catch (RuntimeException e3) {
                    }
                }
                throw th;
            }
            try {
                closeable.close();
            } catch (IOException e4) {
            } catch (RuntimeException e5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String copyFont(final FontJob fontJob2) throws Throwable {
        Context context = fontJob2.f0app;
        final SharedPreferences sharedPreferences = fontJob2.prefs;
        SettingsText settingsText = fontJob2.words;
        final String strFontName = fontName(context, fontJob2.uri, fontJob2.cancellation);
        try {
            if (fontJob2.stopped()) {
                throw new FontFile.Refused(FontFile.Refusal.UNREADABLE, "Stopped");
            }
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(fontJob2.uri);
                fontJob2.input = inputStreamOpenInputStream;
                FontFile.copy(inputStreamOpenInputStream == null ? null : new FilterInputStream(inputStreamOpenInputStream) { // from class: app.hushmessenger.extension.FontFileRow.1
                    @Override // java.io.FilterInputStream, java.io.InputStream
                    public int read(byte[] bArr, int i, int i2) throws IOException {
                        if (fontJob2.stopped()) {
                            throw new InterruptedIOException("Stopped");
                        }
                        return super.read(bArr, i, i2);
                    }
                }, FontFile.file(context), OwnFont.fileCheck, new FontFile.Choice() { // from class: app.hushmessenger.extension.FontFileRow.2
                    private Object before;
                    private boolean wrote;

                    @Override // app.hushmessenger.extension.FontFile.Choice
                    public boolean save() {
                        if (!fontJob2.startSaving()) {
                            return false;
                        }
                        this.before = sharedPreferences.getAll().get("custom_font_name");
                        this.wrote = true;
                        return sharedPreferences.edit().putString("custom_font_name", strFontName).commit();
                    }

                    @Override // app.hushmessenger.extension.FontFile.Choice
                    public void undo() {
                        if (this.wrote) {
                            OwnFont.restore(sharedPreferences, "custom_font_name", this.before);
                        }
                    }
                });
                return settingsText.get(sharedPreferences.getBoolean("custom_font", false) ? "font_file_set" : "font_file_set_off", new Object[0]);
            } catch (IOException e) {
                e = e;
                throw new FontFile.Refused(FontFile.Refusal.UNREADABLE, e.getClass().getSimpleName());
            } catch (RuntimeException e2) {
                e = e2;
                throw new FontFile.Refused(FontFile.Refusal.UNREADABLE, e.getClass().getSimpleName());
            }
        } catch (FontFile.Refused e3) {
            Log.i("MessengerLM", "Font file refused: " + String.valueOf(e3.reason));
            switch ($SWITCH_TABLE$app$hushmessenger$extension$FontFile$Refusal()[e3.reason.ordinal()]) {
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    return settingsText.get("font_file_not_font", new Object[0]);
                case 3:
                    return settingsText.get("font_file_too_large", 20);
                case 4:
                    return settingsText.get("font_file_wont_load", new Object[0]);
                case 5:
                    return settingsText.get("font_file_not_saved", new Object[0]);
                default:
                    return settingsText.get("font_file_unreadable", new Object[0]);
            }
        }
    }

    static String fontName(Context context, Uri uri) {
        return fontName(context, uri, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:30:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    static String fontName(Context context, Uri uri, CancellationSignal cancellationSignal) throws Throwable {
        Uri uri2;
        Throwable th;
        String strLastPart;
        Throwable th2 = null;
        try {
            uri2 = uri;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null, cancellationSignal);
                if (cursorQuery == null) {
                    strLastPart = null;
                } else {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            strLastPart = cursorQuery.getString(0);
                        } else {
                            strLastPart = null;
                        }
                    } catch (Throwable th3) {
                        if (cursorQuery == null) {
                            throw th3;
                        }
                        try {
                            cursorQuery.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th3;
                            strLastPart = null;
                            if (th2 == null) {
                                throw th;
                            }
                            if (th2 != th) {
                                try {
                                    th2.addSuppressed(th);
                                } catch (RuntimeException e) {
                                }
                            }
                            throw th2;
                        }
                    }
                }
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th5) {
                        th = th5;
                        if (th2 == null) {
                            throw th;
                        }
                        if (th2 != th) {
                            th2.addSuppressed(th);
                        }
                        throw th2;
                    }
                }
                if (strLastPart == null || strLastPart.trim().isEmpty()) {
                    strLastPart = lastPart(uri2.getLastPathSegment());
                }
                return cleanFontName(strLastPart);
            } catch (Throwable th6) {
                th = th6;
                th = th;
                strLastPart = null;
                if (th2 == null) {
                    throw th;
                }
                if (th2 != th) {
                    th2.addSuppressed(th);
                }
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
            uri2 = uri;
        }
    }

    static String lastPart(String str) {
        if (str == null) {
            return null;
        }
        return str.substring(Math.max(str.lastIndexOf(47), str.lastIndexOf(58)) + 1);
    }

    static String cleanFontName(String str) {
        if (str == null) {
            return "your font file";
        }
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < str.length() && i < MAX_FONT_NAME) {
            int iCodePointAt = str.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            int type = Character.getType(iCodePointAt);
            if (type != 15 && type != 16 && type != 0 && type != 13 && type != 14 && type != 18 && type != 19) {
                if (Character.isWhitespace(iCodePointAt)) {
                    iCodePointAt = 32;
                }
                sb.appendCodePoint(iCodePointAt);
                i++;
            }
        }
        String strReplaceAll = sb.toString().trim().replaceAll(" {2,}", " ");
        return strReplaceAll.isEmpty() ? "your font file" : strReplaceAll;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fontDone(Context context, String str) {
        FontFileRow fontFileRowShownFontPage = shownFontPage();
        if (fontFileRowShownFontPage != null) {
            fontFileRowShownFontPage.refreshFontFile();
        }
        sayFont(context, fontFileRowShownFontPage, str, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static FontFileRow shownFontPage() {
        FontFileRow fontFileRow = fontPage.get();
        if (fontFileRow == null || !fontFileRow.page.isDestroyed()) {
            return fontFileRow;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sayFont(Context context, FontFileRow fontFileRow, String str, int i) {
        if (fontFileRow != null) {
            fontFileRow.page.feedback(str, i);
            return;
        }
        if (SettingsActivity.toast != null) {
            SettingsActivity.toast.cancel();
        }
        SettingsActivity.toast = Toast.makeText(context, str, i);
        SettingsActivity.toast.show();
    }

    private void usePhoneFont() {
        SettingsText settingsText = this.page.text;
        if (fontJob != null) {
            return;
        }
        final SharedPreferences sharedPreferences = Settings.preferences;
        final Context applicationContext = this.page.getApplicationContext();
        final String str = settingsText.get("font_phone_set", new Object[0]);
        writeFont(applicationContext, new Callable() { // from class: app.hushmessenger.extension.FontFileRow$$ExternalSyntheticLambda10
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FontFileRow.lambda$11(applicationContext, sharedPreferences, str);
            }
        }, settingsText.get("font_phone_failed", new Object[0]), 1, true);
    }

    static /* synthetic */ String lambda$11(Context context, SharedPreferences sharedPreferences, String str) throws Exception {
        File file = FontFile.file(context);
        synchronized (FontFile.LOCK) {
            if (!OwnFont.save(sharedPreferences, "custom_font_name", "")) {
                throw new IllegalStateException("Not saved");
            }
            if (file.exists() && !file.delete()) {
                Log.i("MessengerLM", "The font file copy couldn't be removed");
            }
        }
        FontFile.dropAdjusted(file.getParentFile(), null);
        return str;
    }
}
