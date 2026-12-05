package app.hushmessenger.extension;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.PersistableBundle;
import android.os.Process;
import android.provider.MediaStore;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ChoicesBackup {
    private static final int READ_CHOICES = 7102;
    private static final int SAVE_CHOICES = 7101;
    private Button cancelChoicesFile;
    private boolean documentBusy;
    private String documentExport;
    private long documentGeneration;
    private boolean documentImport;
    private DocumentJob documentJob;
    private TextView documentStatus;
    private boolean documentZip;
    private boolean filesRestoring;
    private Button importChoicesButton;
    private final SettingsActivity page;
    private Button readChoicesFile;
    private TextView restoreStatus;
    private Button saveChoicesFile;
    static int documentTimeoutMillis = 30000;
    private static final Semaphore documentSlots = new Semaphore(2);

    ChoicesBackup(SettingsActivity settingsActivity) {
        this.page = settingsActivity;
    }

    void choicesChanged() {
        this.documentGeneration++;
    }

    void destroy() {
        this.documentGeneration++;
        if (this.documentJob != null && this.documentJob.request == SAVE_CHOICES) {
            this.documentJob.owner.clear();
            this.documentJob = null;
            this.documentBusy = false;
            return;
        }
        cancelDocumentJob(null);
    }

    void addTo(LinearLayout linearLayout) {
        SettingsUi settingsUi = this.page.ui;
        final SettingsText settingsText = this.page.text;
        settingsUi.rule(linearLayout, 12);
        Button button = settingsUi.button(settingsText.get("export", new Object[0]));
        button.setTag("export_choices");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChoicesBackup$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m82lambda$0$apphushmessengerextensionChoicesBackup(view);
            }
        });
        settingsUi.add(linearLayout, button, 8);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("export_help", new Object[0]), 13, settingsUi.muted, false), 8);
        settingsUi.rule(linearLayout, 12);
        Button button2 = settingsUi.button(settingsText.get("import_choices", new Object[0]));
        this.importChoicesButton = button2;
        button2.setTag("import_choices");
        button2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChoicesBackup$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m83lambda$1$apphushmessengerextensionChoicesBackup(view);
            }
        });
        settingsUi.add(linearLayout, button2, 8);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("import_help", new Object[0]), 13, settingsUi.muted, false), 8);
        settingsUi.rule(linearLayout, 12);
        Button button3 = settingsUi.button(settingsText.get("save_choices_file", new Object[0]));
        this.saveChoicesFile = button3;
        button3.setTag("save_choices_file");
        button3.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChoicesBackup$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m84lambda$2$apphushmessengerextensionChoicesBackup(settingsText, view);
            }
        });
        settingsUi.add(linearLayout, button3, 8);
        Button button4 = settingsUi.button(settingsText.get("read_choices_file", new Object[0]));
        this.readChoicesFile = button4;
        button4.setTag("read_choices_file");
        button4.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChoicesBackup$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m85lambda$3$apphushmessengerextensionChoicesBackup(settingsText, view);
            }
        });
        settingsUi.add(linearLayout, button4, 8);
        this.documentStatus = settingsUi.text("", 13, settingsUi.muted, false);
        this.documentStatus.setTag("choices_file_status");
        this.documentStatus.setAccessibilityLiveRegion(1);
        this.documentStatus.setVisibility(8);
        settingsUi.add(linearLayout, this.documentStatus, 8);
        this.restoreStatus = settingsUi.text("", 13, settingsUi.muted, false);
        this.restoreStatus.setTag("choices_restore_status");
        this.restoreStatus.setAccessibilityLiveRegion(1);
        this.restoreStatus.setVisibility(8);
        settingsUi.add(linearLayout, this.restoreStatus, 8);
        this.cancelChoicesFile = settingsUi.button(settingsText.get("cancel_choices_file", new Object[0]));
        this.cancelChoicesFile.setTag("cancel_choices_file");
        this.cancelChoicesFile.setVisibility(8);
        this.cancelChoicesFile.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChoicesBackup$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m86lambda$4$apphushmessengerextensionChoicesBackup(view);
            }
        });
        settingsUi.add(linearLayout, this.cancelChoicesFile, 8);
        settingsUi.add(linearLayout, settingsUi.text(settingsText.get("choices_file_help", new Object[0]), 13, settingsUi.muted, false), 8);
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-ChoicesBackup, reason: not valid java name */
    /* synthetic */ void m82lambda$0$apphushmessengerextensionChoicesBackup(View view) {
        exportChoices();
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-ChoicesBackup, reason: not valid java name */
    /* synthetic */ void m83lambda$1$apphushmessengerextensionChoicesBackup(View view) {
        importChoices();
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-ChoicesBackup, reason: not valid java name */
    /* synthetic */ void m84lambda$2$apphushmessengerextensionChoicesBackup(SettingsText settingsText, View view) {
        if (this.documentBusy || this.filesRestoring || this.documentImport || this.documentExport != null) {
            return;
        }
        this.documentGeneration++;
        this.documentImport = false;
        String strEncode = ChoiceCodec.encode(Settings.preferences, Settings.installed);
        if (ChoiceCodec.tooLarge(strEncode)) {
            refuseTooLarge(strEncode);
            return;
        }
        this.documentExport = strEncode;
        this.documentZip = ChoiceFiles.any(this.page, Settings.preferences, Settings.installed);
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType(this.documentZip ? "application/zip" : "text/plain").putExtra("android.intent.extra.TITLE", this.documentZip ? "MessengerLM-choices.zip" : "MessengerLM-choices.txt"), SAVE_CHOICES);
        } catch (ActivityNotFoundException | SecurityException e) {
            this.documentExport = null;
            this.page.feedback(settingsText.get("choices_file_save_failed", new Object[0]), 1);
        }
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-ChoicesBackup, reason: not valid java name */
    /* synthetic */ void m85lambda$3$apphushmessengerextensionChoicesBackup(SettingsText settingsText, View view) {
        if (this.documentBusy || this.filesRestoring || this.documentImport || this.documentExport != null) {
            return;
        }
        this.documentGeneration++;
        this.documentExport = null;
        this.documentImport = true;
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("*/*").putExtra("android.intent.extra.MIME_TYPES", new String[]{"text/*", "application/zip", "application/x-zip-compressed", "application/octet-stream"}), READ_CHOICES);
        } catch (ActivityNotFoundException | SecurityException e) {
            this.documentImport = false;
            this.page.feedback(settingsText.get("choices_file_no_picker", new Object[0]), 1);
        }
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-ChoicesBackup, reason: not valid java name */
    /* synthetic */ void m86lambda$4$apphushmessengerextensionChoicesBackup(View view) {
        cancelDocumentJob((this.documentJob == null || this.documentJob.request != READ_CHOICES) ? "choices_file_canceled" : "choices_file_canceled_read");
    }

    void documentResult(int i, int i2, Intent intent) {
        SettingsText settingsText = this.page.text;
        String str = this.documentExport;
        boolean z = this.documentImport;
        boolean z2 = this.documentZip;
        this.documentExport = null;
        this.documentImport = false;
        this.documentZip = false;
        if (i2 != -1 || intent == null || intent.getData() == null) {
            return;
        }
        if (i != SAVE_CHOICES ? !z : str == null) {
            return;
        }
        Uri data = intent.getData();
        if (!"content".equals(data.getScheme())) {
            this.page.feedback(settingsText.get(i == SAVE_CHOICES ? "choices_file_save_failed" : "restore_failed", new Object[0]), 1);
            return;
        }
        if (!documentSlots.tryAcquire()) {
            this.documentStatus.setText(settingsText.get("choices_file_busy", new Object[0]));
            this.documentStatus.setVisibility(0);
            return;
        }
        DocumentJob documentJob = new DocumentJob(this, data, i, str, z2);
        this.documentJob = documentJob;
        this.documentBusy = true;
        this.restoreStatus.setVisibility(8);
        this.saveChoicesFile.setEnabled(false);
        this.readChoicesFile.setEnabled(false);
        this.cancelChoicesFile.setVisibility(0);
        this.documentStatus.setText(settingsText.get(i == SAVE_CHOICES ? "choices_file_saving" : "choices_file_reading", new Object[0]));
        this.documentStatus.setVisibility(0);
        documentJob.handler.postDelayed(documentJob.deadline, Math.max(1, documentTimeoutMillis));
        documentJob.worker.start();
    }

    void exportChoices() {
        SettingsText settingsText = this.page.text;
        try {
            String strEncode = ChoiceCodec.encode(Settings.preferences, Settings.installed);
            if (ChoiceCodec.tooLarge(strEncode)) {
                refuseTooLarge(strEncode);
                return;
            }
            ClipData clipDataNewPlainText = ClipData.newPlainText(settingsText.get("clipboard", new Object[0]), strEncode);
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
            clipDataNewPlainText.getDescription().setExtras(persistableBundle);
            ClipboardManager clipboardManager = (ClipboardManager) this.page.getSystemService(ClipboardManager.class);
            if (clipboardManager == null) {
                throw new IllegalStateException("Clipboard unavailable");
            }
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
            if (Build.VERSION.SDK_INT < 33) {
                this.page.feedback(settingsText.get("exported", new Object[0]), 0);
            }
        } catch (Exception e) {
            Log.e("MessengerLM", "Can't export choices", e);
            this.page.feedback(settingsText.get("export_failed", new Object[0]), 1);
        }
    }

    void importChoices() {
        if (this.filesRestoring) {
            return;
        }
        SettingsText settingsText = this.page.text;
        this.documentGeneration++;
        this.restoreStatus.setVisibility(8);
        try {
            ClipboardManager clipboardManager = (ClipboardManager) this.page.getSystemService(ClipboardManager.class);
            if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip != null && primaryClip.getItemCount() != 0) {
                    CharSequence text = primaryClip.getItemAt(0).getText();
                    String string = text == null ? null : text.toString();
                    if (ChoiceCodec.tooLarge(string)) {
                        this.page.feedback(settingsText.get("import_too_large", new Object[0]), 1);
                        return;
                    } else {
                        restoreChoices(ChoiceCodec.parse(string), Collections.emptyMap(), 0);
                        return;
                    }
                }
                this.page.feedback(settingsText.get("import_empty", new Object[0]), 1);
                return;
            }
            this.page.feedback(settingsText.get("import_empty", new Object[0]), 1);
        } catch (Exception e) {
            Log.e("MessengerLM", "Can't import choices", e);
            this.page.feedback(settingsText.get("import_invalid", new Object[0]), 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [app.hushmessenger.extension.ChoicesBackup-IA] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Integer] */
    private void restoreChoices(Map<String, Object> map, Map<String, byte[]> map2, int i) {
        Integer num;
        SettingsText settingsText = this.page.text;
        SharedPreferences sharedPreferences = Settings.preferences;
        HashSet hashSet = new HashSet();
        for (String[] strArr : SettingsActivity.CONTROLS) {
            hashSet.add(strArr[0]);
        }
        hashSet.addAll(Settings.SUB_SWITCHES.keySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        int i2 = i;
        int i3 = 0;
        while (true) {
            num = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Object> next = it.next();
            String key = next.getKey();
            ChoiceCodec.Value value = ChoiceCodec.value(key);
            if (value != null) {
                Object objClean = value.availableIn(Settings.installed) ? ChoiceCodec.clean(value, next.getValue()) : null;
                if (objClean != null) {
                    linkedHashMap2.put(key, objClean);
                } else if (value.availableIn(Settings.installed)) {
                    i2++;
                } else {
                    i3++;
                }
            } else {
                String str = Settings.SUB_SWITCHES.get(key);
                if (next.getValue() instanceof Boolean) {
                    if (!"paused".equals(key)) {
                        if (hashSet.contains(key)) {
                            Set<String> set = Settings.installed;
                            if (str == null) {
                                str = key;
                            }
                            if (set.contains(str)) {
                            }
                        }
                        if (hashSet.contains(key)) {
                            i3++;
                        } else {
                            i2++;
                        }
                    }
                    linkedHashMap.put(key, (Boolean) next.getValue());
                } else {
                    i2++;
                }
            }
        }
        Restored restored = new Restored();
        restored.unknown = i2;
        restored.unavailable = i3;
        Object obj = linkedHashMap2.get("auto_reply_rules");
        boolean z = (!Boolean.TRUE.equals(linkedHashMap.get("auto_reply")) || sharedPreferences.getBoolean("auto_reply", false) || ((obj instanceof String) && AutoReply.hasReplies((String) obj))) ? false : true;
        if (z) {
            linkedHashMap.remove("auto_reply");
        }
        restored.autoReplyLeftOff = z;
        if (linkedHashMap.isEmpty() && linkedHashMap2.isEmpty() && map2.isEmpty()) {
            restoreResult(z ? settingsText.get("import_auto_reply_off", new Object[0]) : settingsText.get("import_no_choices", new Object[0]), skipped(settingsText, restored));
            return;
        }
        Set<String> set2 = restored.changedKeys;
        restored.wasPaused = sharedPreferences.getBoolean("paused", false);
        Map<String, ?> all = sharedPreferences.getAll();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (sharedPreferences.getBoolean((String) entry.getKey(), false) != ((Boolean) entry.getValue()).booleanValue()) {
                set2.add((String) entry.getKey());
            }
            if (!"paused".equals(entry.getKey())) {
                restored.total++;
                if (set2.contains(entry.getKey())) {
                    restored.changed++;
                }
            }
            editorEdit.putBoolean((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str2 = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            restored.total++;
            if (!value2.equals("message_log_keep_days".equals(str2) ? Integer.valueOf(MessageLog.keepDays()) : all.get(str2))) {
                restored.changed++;
                set2.add(str2);
                if ("message_log_keep_days".equals(str2)) {
                    num = (Integer) value2;
                } else if (value2 instanceof String) {
                    editorEdit.putString(str2, (String) value2);
                } else if (value2 instanceof Integer) {
                    editorEdit.putInt(str2, ((Integer) value2).intValue());
                } else {
                    editorEdit.putBoolean(str2, ((Boolean) value2).booleanValue());
                }
            }
        }
        editorEdit.apply();
        if (num != 0) {
            MessageLog.keepFor(num.intValue(), System.currentTimeMillis());
        }
        for (String str3 : set2) {
            if (str3.startsWith("hidden_chat_keys_")) {
                ChatHiding.forget();
            } else if (str3.startsWith("local_pins_")) {
                LocalPins.forget();
            } else if ("home_header_text".equals(str3)) {
                HomeHeader.forget();
            }
            restored.reload = linkedHashMap2.containsKey(str3) | restored.reload;
        }
        restored.pause = (Boolean) linkedHashMap.get("paused");
        if (map2.isEmpty()) {
            report(restored);
        } else {
            restoreFiles(restored, map2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class Restored {
        boolean autoReplyLeftOff;
        int changed;
        final Set<String> changedKeys;
        int damaged;
        Boolean pause;
        boolean reload;
        int total;
        int unavailable;
        int unknown;
        boolean wasPaused;

        private Restored() {
            this.changedKeys = new HashSet();
        }
    }

    private static String skipped(SettingsText settingsText, Restored restored) {
        String str;
        String str2;
        String str3 = "";
        if (restored.unknown == 0) {
            str = "";
        } else {
            str = " " + settingsText.count("import_unknown", restored.unknown);
        }
        if (restored.unavailable == 0) {
            str2 = "";
        } else {
            str2 = " " + settingsText.count("import_unavailable", restored.unavailable);
        }
        if (restored.damaged != 0) {
            str3 = " " + settingsText.count("import_damaged", restored.damaged);
        }
        return str + str2 + str3;
    }

    private static String headline(SettingsText settingsText, Restored restored) {
        String str;
        String strCount;
        Boolean bool = restored.pause;
        if (Boolean.TRUE.equals(bool)) {
            str = " " + settingsText.get("changes_paused", new Object[0]) + ".";
        } else if (Boolean.FALSE.equals(bool) && restored.wasPaused) {
            str = " " + settingsText.get("changes_resumed", new Object[0]) + ".";
        } else {
            str = "";
        }
        boolean z = restored.total > 0 && skipped(settingsText, restored).isEmpty() && !restored.autoReplyLeftOff && (bool == null || bool.booleanValue() == restored.wasPaused);
        int i = restored.changed;
        int i2 = restored.total;
        if (i == 0) {
            strCount = settingsText.get(z ? "import_same" : "import_none_changed", new Object[0]);
        } else {
            strCount = i == i2 ? settingsText.count("imported", i) : settingsText.get("imported_partial", Integer.valueOf(i), Integer.valueOf(i2));
        }
        return strCount + str;
    }

    private void report(Restored restored) {
        String str;
        SettingsText settingsText = this.page.text;
        if (restored.autoReplyLeftOff) {
            str = " " + settingsText.get("import_auto_reply_off", new Object[0]);
        } else {
            str = "";
        }
        restoreResult(headline(settingsText, restored), str + skipped(settingsText, restored));
        this.page.followRestored(restored.changedKeys);
        if (!restored.reload) {
            this.page.refreshChoices();
        } else {
            this.page.reloadAfterRestore();
        }
    }

    private void restoreFiles(final Restored restored, final Map<String, byte[]> map) {
        this.filesRestoring = true;
        this.documentBusy = true;
        this.importChoicesButton.setEnabled(false);
        this.saveChoicesFile.setEnabled(false);
        this.readChoicesFile.setEnabled(false);
        this.documentStatus.setText(this.page.text.get("choices_file_reading", new Object[0]));
        this.documentStatus.setVisibility(0);
        final Context applicationContext = this.page.getApplicationContext();
        final SharedPreferences sharedPreferences = Settings.preferences;
        final HashSet hashSet = new HashSet(Settings.installed);
        final SettingsText settingsText = this.page.text;
        final WeakReference weakReference = new WeakReference(this);
        final Handler handler = new Handler(Looper.getMainLooper());
        Thread thread = new Thread(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                ChoicesBackup.lambda$5(applicationContext, sharedPreferences, map, hashSet, handler, restored, weakReference, settingsText);
            }
        }, "MessengerLMChoicesFiles");
        thread.setDaemon(true);
        thread.start();
    }

    static /* synthetic */ void lambda$5(Context context, SharedPreferences sharedPreferences, Map map, Set set, Handler handler, Restored restored, WeakReference weakReference, SettingsText settingsText) {
        final ChoiceFiles.Result resultRestore;
        try {
            resultRestore = ChoiceFiles.restore(context, sharedPreferences, map, set);
        } catch (OutOfMemoryError | RuntimeException e) {
            Log.e("MessengerLM", "Can't restore the choices' files: " + e.getClass().getName());
            ChoiceFiles.Result result = new ChoiceFiles.Result();
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                Context context2 = context;
                Restored restored2 = restored;
                WeakReference weakReference2 = weakReference;
                SettingsText settingsText2 = settingsText;
                if (!"font-name.txt".equals((String) it.next())) {
                    result.damaged++;
                }
                restored = restored2;
                weakReference = weakReference2;
                context = context2;
                settingsText = settingsText2;
            }
            resultRestore = result;
        }
        final Context context3 = context;
        final Restored restored3 = restored;
        final WeakReference weakReference3 = weakReference;
        final SettingsText settingsText3 = settingsText;
        handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                ChoicesBackup.lambda$6(restored3, resultRestore, weakReference3, context3, settingsText3);
            }
        });
    }

    static /* synthetic */ void lambda$6(Restored restored, ChoiceFiles.Result result, WeakReference weakReference, Context context, SettingsText settingsText) {
        restored.total += result.total;
        restored.changed += result.changed;
        restored.unavailable += result.unavailable;
        restored.damaged += result.damaged;
        restored.reload = (result.changed > 0) | restored.reload;
        ChoicesBackup choicesBackup = (ChoicesBackup) weakReference.get();
        if (choicesBackup == null || choicesBackup.page.isDestroyed()) {
            Toast.makeText(context, headline(settingsText, restored), 1).show();
        } else {
            choicesBackup.filesRestored(restored);
        }
    }

    private void filesRestored(Restored restored) {
        this.filesRestoring = false;
        this.documentBusy = false;
        this.importChoicesButton.setEnabled(true);
        this.saveChoicesFile.setEnabled(true);
        this.readChoicesFile.setEnabled(true);
        this.documentStatus.setVisibility(8);
        report(restored);
    }

    private void refuseTooLarge(String str) {
        String str2;
        String strBiggest = ChoiceCodec.biggest(str);
        if (strBiggest == null) {
            this.page.feedback(this.page.text.get("export_failed", new Object[0]), 1);
            return;
        }
        if ("menu_row".equals(strBiggest)) {
            str2 = this.page.text.get("menu_tab", new Object[0]);
        } else {
            String strControl = strBiggest;
            for (String[] strArr : SettingsActivity.CONTROLS) {
                if (strArr[0].equals(strBiggest)) {
                    strControl = this.page.text.control(strArr, 1);
                }
            }
            str2 = strControl;
        }
        restoreResult(this.page.text.get("export_too_large", new Object[0]), " " + this.page.text.get("export_too_large_detail", str2));
    }

    void saveState(Bundle bundle) {
        if (this.restoreStatus != null && this.restoreStatus.getVisibility() == 0) {
            bundle.putCharSequence("choices_restore_status", this.restoreStatus.getText());
        }
    }

    void restoreState(Bundle bundle) {
        CharSequence charSequence = bundle.getCharSequence("choices_restore_status");
        if (charSequence == null || this.restoreStatus == null) {
            return;
        }
        this.restoreStatus.setText(charSequence);
        this.restoreStatus.setVisibility(0);
    }

    private void restoreResult(String str, String str2) {
        this.page.feedback(str, 1);
        this.restoreStatus.setText(str + str2);
        this.restoreStatus.setVisibility(str2.isEmpty() ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelDocumentJob(String str) {
        SettingsText settingsText = this.page.text;
        DocumentJob documentJob = this.documentJob;
        if (documentJob == null) {
            return;
        }
        this.documentJob = null;
        this.documentBusy = false;
        this.documentGeneration++;
        documentJob.owner.clear();
        documentJob.handler.removeCallbacks(documentJob.deadline);
        documentJob.cancel();
        if (str != null) {
            this.saveChoicesFile.setEnabled(true);
            this.readChoicesFile.setEnabled(true);
            this.cancelChoicesFile.setVisibility(8);
            this.documentStatus.setText(settingsText.get(str, new Object[0]));
            this.documentStatus.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishDocumentJob(DocumentJob documentJob, boolean z, Map<String, Object> map) {
        String str;
        SettingsText settingsText = this.page.text;
        if (this.documentJob != documentJob || this.page.isDestroyed()) {
            return;
        }
        this.documentJob = null;
        this.documentBusy = false;
        this.saveChoicesFile.setEnabled(true);
        this.readChoicesFile.setEnabled(true);
        this.cancelChoicesFile.setVisibility(8);
        this.documentStatus.setVisibility(8);
        if (!z) {
            SettingsActivity settingsActivity = this.page;
            if (documentJob.request == SAVE_CHOICES) {
                str = documentJob.tooLarge ? "export_too_large" : "choices_file_save_failed";
            } else if (documentJob.tooLarge) {
                str = documentJob.zip ? "import_zip_too_large" : "import_too_large";
            } else {
                str = documentJob.invalid ? "import_invalid" : "restore_failed";
            }
            settingsActivity.feedback(settingsText.get(str, new Object[0]), 1);
            return;
        }
        if (documentJob.request == SAVE_CHOICES) {
            this.page.feedback(settingsText.get("choices_file_saved", new Object[0]), 0);
        } else if (documentJob.generation != this.documentGeneration || !documentJob.before.equals(ChoiceCodec.encode(Settings.preferences, Settings.installed))) {
            this.page.feedback(settingsText.get("choices_file_changed", new Object[0]), 1);
        } else {
            restoreChoices(map, documentJob.files, documentJob.unknownFiles);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class DocumentJob implements Runnable {
        volatile AssetFileDescriptor asset;
        final String before;
        volatile boolean canceled;
        final Context context;
        final Runnable deadline;
        final String export;
        final String failedMessage;
        private boolean finished;
        final long generation;
        volatile boolean invalid;
        final WeakReference<ChoicesBackup> owner;
        final int request;
        final String savedMessage;
        volatile Closeable stream;
        final String timeoutMessage;
        volatile boolean tooLarge;
        volatile int unknownFiles;
        final Uri uri;
        final Thread worker;
        volatile boolean zip;
        final boolean zipped;
        final CancellationSignal cancellation = new CancellationSignal();
        final Handler handler = new Handler(Looper.getMainLooper());
        final Set<String> installed = new HashSet(Settings.installed);
        volatile Map<String, byte[]> files = Collections.emptyMap();
        private int users = 1;

        DocumentJob(ChoicesBackup choicesBackup, Uri uri, int i, String str, boolean z) {
            this.owner = new WeakReference<>(choicesBackup);
            this.context = choicesBackup.page.getApplicationContext();
            this.uri = uri;
            this.request = i;
            this.export = str;
            this.zipped = z;
            this.savedMessage = choicesBackup.page.text.get("choices_file_saved", new Object[0]);
            this.failedMessage = choicesBackup.page.text.get("choices_file_save_failed", new Object[0]);
            final String str2 = i == ChoicesBackup.READ_CHOICES ? "choices_file_timeout_read" : "choices_file_timeout";
            this.timeoutMessage = choicesBackup.page.text.get(str2, new Object[0]);
            this.generation = choicesBackup.documentGeneration;
            this.before = ChoiceCodec.encode(Settings.preferences, Settings.installed);
            this.deadline = new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m87lambda$0$apphushmessengerextensionChoicesBackup$DocumentJob(str2);
                }
            };
            this.worker = new Thread(this, "MessengerLMChoicesDocument");
            this.worker.setDaemon(true);
        }

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-ChoicesBackup$DocumentJob, reason: not valid java name */
        /* synthetic */ void m87lambda$0$apphushmessengerextensionChoicesBackup$DocumentJob(String str) {
            ChoicesBackup choicesBackup = this.owner.get();
            if (choicesBackup == null || choicesBackup.documentJob != this) {
                if (!this.canceled) {
                    cancel();
                    Toast.makeText(this.context, this.timeoutMessage, 1).show();
                    return;
                }
                return;
            }
            choicesBackup.cancelDocumentJob(str);
        }

        void cancel() {
            synchronized (this) {
                if (this.canceled) {
                    return;
                }
                this.canceled = true;
                if (this.finished) {
                    return;
                }
                this.users++;
                this.worker.interrupt();
                Thread thread = new Thread(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m88lambda$1$apphushmessengerextensionChoicesBackup$DocumentJob();
                    }
                }, "MessengerLMChoicesCancel");
                thread.setDaemon(true);
                thread.start();
            }
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-ChoicesBackup$DocumentJob, reason: not valid java name */
        /* synthetic */ void m88lambda$1$apphushmessengerextensionChoicesBackup$DocumentJob() {
            try {
                try {
                    try {
                        this.cancellation.cancel();
                        Closeable closeable = this.stream;
                        AssetFileDescriptor assetFileDescriptor = this.asset;
                        if (closeable != null) {
                            try {
                                closeable.close();
                            } catch (Throwable th) {
                                if (assetFileDescriptor == null) {
                                    throw th;
                                }
                                assetFileDescriptor.close();
                                throw th;
                            }
                        }
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (Throwable th2) {
                        Closeable closeable2 = this.stream;
                        AssetFileDescriptor assetFileDescriptor2 = this.asset;
                        if (closeable2 != null) {
                            try {
                                closeable2.close();
                            } finally {
                                if (assetFileDescriptor2 != null) {
                                    assetFileDescriptor2.close();
                                }
                            }
                        }
                        throw th2;
                    }
                } catch (IOException | RuntimeException e) {
                    Log.w("MessengerLM", "Can't close choices document: " + e.getClass().getName());
                }
                release();
            } catch (Throwable th3) {
                release();
                throw th3;
            }
        }

        private synchronized void release() {
            int i = this.users - 1;
            this.users = i;
            if (i == 0) {
                this.finished = true;
                ChoicesBackup.documentSlots.release();
            }
        }

        /* JADX WARN: Code duplicated, block: B:223:0x031f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:241:0x0342 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:242:0x0344 A[Catch: RuntimeException -> 0x0349, IOException -> 0x034b, all -> 0x039b, TRY_ENTER, TryCatch #27 {all -> 0x039b, blocks: (B:201:0x02e5, B:257:0x035c, B:259:0x0360, B:242:0x0344, B:244:0x0348), top: B:295:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:259:0x0360 A[Catch: all -> 0x039b, TRY_LEAVE, TryCatch #27 {all -> 0x039b, blocks: (B:201:0x02e5, B:257:0x035c, B:259:0x0360, B:242:0x0344, B:244:0x0348), top: B:295:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:268:0x0321 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:306:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:308:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v36 */
        /* JADX WARN: Type inference failed for: r0v38 */
        /* JADX WARN: Type inference failed for: r0v39 */
        /* JADX WARN: Type inference failed for: r0v40 */
        /* JADX WARN: Type inference failed for: r0v67 */
        /* JADX WARN: Type inference failed for: r0v68 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v27 */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.util.Map] */
        /* JADX WARN: Type inference failed for: r6v4 */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            final ?? r6;
            byte[] bArrZip;
            Throwable th;
            ?? r0;
            Throwable th2;
            final Map<String, Object> map;
            Throwable th3;
            Throwable th4;
            final Map map2 = null;
            final boolean z = false;
            try {
                try {
                    if (this.canceled) {
                        this.asset = null;
                        this.stream = null;
                        this.handler.removeCallbacks(this.deadline);
                        this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, map2);
                            }
                        });
                        release();
                        return;
                    }
                    String authority = this.uri.getAuthority();
                    if (authority == null || authority.isEmpty()) {
                        throw new SecurityException("Choices document has no provider");
                    }
                    String strSubstring = authority.substring(authority.lastIndexOf(64) + 1);
                    ProviderInfo providerInfoResolveContentProvider = this.context.getPackageManager().resolveContentProvider(strSubstring, 0);
                    if (providerInfoResolveContentProvider != null && (this.context.getPackageName().equals(providerInfoResolveContentProvider.packageName) || (providerInfoResolveContentProvider.applicationInfo != null && providerInfoResolveContentProvider.applicationInfo.uid == Process.myUid()))) {
                        throw new SecurityException("Choices document belongs to this app");
                    }
                    r6 = 7101;
                    r6 = 7101;
                    if (this.request == ChoicesBackup.SAVE_CHOICES) {
                        Uri uri = "media".equals(strSubstring) ? this.uri : null;
                        boolean zEquals = "com.android.providers.media.documents".equals(strSubstring);
                        Uri mediaUri = (Build.VERSION.SDK_INT < 29 || !(zEquals || "com.android.externalstorage.documents".equals(strSubstring))) ? uri : MediaStore.getMediaUri(this.context, this.uri);
                        if (zEquals && mediaUri == null) {
                            throw new SecurityException("Choices media ownership is unavailable");
                        }
                        if (mediaUri != null) {
                            if (Build.VERSION.SDK_INT < 29) {
                                throw new SecurityException("Choices media ownership is unavailable");
                            }
                            try {
                                Cursor cursorQuery = this.context.getContentResolver().query(mediaUri, new String[]{"owner_package_name"}, null, null, null, this.cancellation);
                                if (cursorQuery != null) {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("owner_package_name"));
                                            if (string == null || string.isEmpty() || this.context.getPackageName().equals(string) || cursorQuery.moveToNext()) {
                                                throw new SecurityException("Choices media is private or has unknown ownership");
                                            }
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (th4 == null) {
                                                throw th;
                                            }
                                            if (th4 != th) {
                                                th4.addSuppressed(th);
                                            }
                                            throw th4;
                                        }
                                    } catch (Throwable th5) {
                                        th4 = th5;
                                        if (cursorQuery == null) {
                                            throw th4;
                                        }
                                        try {
                                            cursorQuery.close();
                                            throw th4;
                                        } catch (Throwable th6) {
                                            th = th6;
                                        }
                                    }
                                }
                                throw new SecurityException("Choices media ownership is unavailable");
                            } catch (Throwable th7) {
                                th = th7;
                                th4 = null;
                            }
                        }
                    }
                    if (this.request == ChoicesBackup.SAVE_CHOICES) {
                        try {
                            bArrZip = this.zipped ? ChoiceFiles.zip(this.context, this.export, Settings.preferences, this.installed) : this.export.getBytes(StandardCharsets.UTF_8);
                            if (this.canceled) {
                                this.asset = null;
                                this.stream = null;
                                this.handler.removeCallbacks(this.deadline);
                                this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, map2);
                                    }
                                });
                                release();
                                return;
                            }
                        } catch (ChoiceCodec.TooLarge e) {
                            this.tooLarge = true;
                            throw e;
                        }
                    } else {
                        bArrZip = null;
                    }
                    try {
                        try {
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.context.getContentResolver().openAssetFileDescriptor(this.uri, this.request == ChoicesBackup.SAVE_CHOICES ? "wt" : "r", this.cancellation);
                            try {
                                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                                    throw new IOException("No choices document");
                                }
                                this.asset = assetFileDescriptorOpenAssetFileDescriptor;
                                if (this.canceled) {
                                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                        assetFileDescriptorOpenAssetFileDescriptor.close();
                                    }
                                    this.asset = null;
                                    this.stream = null;
                                    this.handler.removeCallbacks(this.deadline);
                                    this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, map2);
                                        }
                                    });
                                    release();
                                    return;
                                }
                                if (this.request != ChoicesBackup.SAVE_CHOICES) {
                                    if (assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength() >= 0) {
                                        try {
                                            Os.lseek(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                                        } catch (ErrnoException e2) {
                                            if (e2.errno != OsConstants.ESPIPE) {
                                                throw new IOException("Choices document seek failed", e2);
                                            }
                                            r0 = true;
                                        }
                                    }
                                    r0 = false;
                                    try {
                                        InputStream inputStreamPipeSlice = (r0 != false && (assetFileDescriptorOpenAssetFileDescriptor.getStartOffset() > 0L ? 1 : (assetFileDescriptorOpenAssetFileDescriptor.getStartOffset() == 0L ? 0 : -1)) > 0 && Build.VERSION.SDK_INT < 30) != false ? ChoicesBackup.pipeSlice(assetFileDescriptorOpenAssetFileDescriptor) : assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                                        try {
                                            this.stream = inputStreamPipeSlice;
                                            try {
                                                if (this.canceled) {
                                                    if (inputStreamPipeSlice != null) {
                                                        inputStreamPipeSlice.close();
                                                    }
                                                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                                        assetFileDescriptorOpenAssetFileDescriptor.close();
                                                    }
                                                    this.asset = null;
                                                    this.stream = null;
                                                    this.handler.removeCallbacks(this.deadline);
                                                    this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, map2);
                                                        }
                                                    });
                                                    release();
                                                    return;
                                                }
                                                try {
                                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamPipeSlice);
                                                    byte[] bArr = new byte[4];
                                                    bufferedInputStream.mark(4);
                                                    int i = 0;
                                                    while (i < 4) {
                                                        int i2 = bufferedInputStream.read(bArr, i, 4 - i);
                                                        if (i2 <= 0) {
                                                            break;
                                                        } else {
                                                            i += i2;
                                                        }
                                                    }
                                                    bufferedInputStream.reset();
                                                    if (ChoiceFiles.isZip(bArr, i)) {
                                                        this.zip = true;
                                                        ChoiceFiles.Backup backupUnzip = ChoiceFiles.unzip(bufferedInputStream);
                                                        map = ChoiceCodec.parse(backupUnzip.text);
                                                        try {
                                                            this.files = backupUnzip.files;
                                                            this.unknownFiles = backupUnzip.unknown;
                                                        } catch (ChoiceCodec.TooLarge e3) {
                                                            e = e3;
                                                            this.tooLarge = true;
                                                            throw e;
                                                        } catch (IllegalArgumentException e4) {
                                                            e = e4;
                                                            this.invalid = true;
                                                            throw e;
                                                        }
                                                    } else {
                                                        map = ChoiceCodec.parse(ChoiceCodec.read(bufferedInputStream));
                                                    }
                                                    if (inputStreamPipeSlice != null) {
                                                        try {
                                                            inputStreamPipeSlice.close();
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            th2 = null;
                                                            if (th2 != null) {
                                                                throw th;
                                                            }
                                                            if (th2 != th) {
                                                                try {
                                                                    th2.addSuppressed(th);
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                }
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (ChoiceCodec.TooLarge e5) {
                                                    e = e5;
                                                } catch (IllegalArgumentException e6) {
                                                    e = e6;
                                                }
                                            } catch (Throwable th10) {
                                                th2 = th10;
                                                if (inputStreamPipeSlice == null) {
                                                    throw th2;
                                                }
                                                try {
                                                    inputStreamPipeSlice.close();
                                                    throw th2;
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                }
                                            }
                                        } catch (Throwable th12) {
                                            th2 = th12;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        th2 = null;
                                    }
                                    if (th2 != null) {
                                        throw th;
                                    }
                                    if (th2 != th) {
                                        th2.addSuppressed(th);
                                    }
                                    throw th2;
                                }
                                if (assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength() >= 0 && assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength() < bArrZip.length) {
                                    throw new IOException("Choices document slice is too small");
                                }
                                try {
                                    FileOutputStream fileOutputStreamCreateOutputStream = assetFileDescriptorOpenAssetFileDescriptor.createOutputStream();
                                    try {
                                        this.stream = fileOutputStreamCreateOutputStream;
                                        if (this.canceled) {
                                            if (fileOutputStreamCreateOutputStream != null) {
                                                fileOutputStreamCreateOutputStream.close();
                                            }
                                            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                                assetFileDescriptorOpenAssetFileDescriptor.close();
                                            }
                                            this.asset = null;
                                            this.stream = null;
                                            this.handler.removeCallbacks(this.deadline);
                                            this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, map2);
                                                }
                                            });
                                            release();
                                            return;
                                        }
                                        fileOutputStreamCreateOutputStream.write(bArrZip);
                                        if (fileOutputStreamCreateOutputStream != null) {
                                            fileOutputStreamCreateOutputStream.close();
                                        }
                                        map = null;
                                    } catch (Throwable th14) {
                                        th3 = th14;
                                        if (fileOutputStreamCreateOutputStream == null) {
                                            throw th3;
                                        }
                                        try {
                                            fileOutputStreamCreateOutputStream.close();
                                            throw th3;
                                        } catch (Throwable th15) {
                                            th = th15;
                                            if (th3 == null) {
                                                throw th;
                                            }
                                            if (th3 != th) {
                                                th3.addSuppressed(th);
                                            }
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th16) {
                                    th = th16;
                                    th3 = null;
                                }
                                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                    try {
                                        assetFileDescriptorOpenAssetFileDescriptor.close();
                                    } catch (Throwable th17) {
                                        th = th17;
                                        th = null;
                                        if (th != null) {
                                            throw th;
                                        }
                                        if (th != th) {
                                            th.addSuppressed(th);
                                        }
                                        throw th;
                                    }
                                }
                                final boolean z2 = !this.canceled;
                                this.asset = null;
                                this.stream = null;
                                this.handler.removeCallbacks(this.deadline);
                                this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z2, map);
                                    }
                                });
                                release();
                            } catch (Throwable th18) {
                                th = th18;
                            }
                            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                                throw th;
                            }
                            try {
                                assetFileDescriptorOpenAssetFileDescriptor.close();
                                throw th;
                            } catch (Throwable th19) {
                                th = th19;
                                if (th != null) {
                                    throw th;
                                }
                                if (th != th) {
                                    th.addSuppressed(th);
                                }
                                throw th;
                            }
                        } catch (Throwable th20) {
                            th = th20;
                            th = null;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        if (!this.canceled) {
                            Log.e("MessengerLM", "Can't use choices document: " + e.getClass().getName());
                        }
                        this.asset = null;
                        this.stream = null;
                        this.handler.removeCallbacks(this.deadline);
                        this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, r6);
                            }
                        });
                    } catch (RuntimeException e8) {
                        e = e8;
                        if (!this.canceled) {
                            Log.e("MessengerLM", "Can't use choices document: " + e.getClass().getName());
                        }
                        this.asset = null;
                        this.stream = null;
                        this.handler.removeCallbacks(this.deadline);
                        this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, r6);
                            }
                        });
                    }
                } catch (Throwable th21) {
                    th = th21;
                    this.asset = null;
                    this.stream = null;
                    this.handler.removeCallbacks(this.deadline);
                    this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, map2);
                        }
                    });
                    release();
                    throw th;
                }
            } catch (IOException e9) {
                e = e9;
                r6 = 0;
            } catch (RuntimeException e10) {
                e = e10;
                r6 = 0;
            } catch (Throwable th22) {
                th = th22;
                this.asset = null;
                this.stream = null;
                this.handler.removeCallbacks(this.deadline);
                this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, map2);
                    }
                });
                release();
                throw th;
            }
            if (!this.canceled) {
                Log.e("MessengerLM", "Can't use choices document: " + e.getClass().getName());
            }
            this.asset = null;
            this.stream = null;
            this.handler.removeCallbacks(this.deadline);
            this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChoicesBackup$DocumentJob$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(z, r6);
                }
            });
            release();
        }

        /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-ChoicesBackup$DocumentJob, reason: not valid java name */
        /* synthetic */ void m89lambda$2$apphushmessengerextensionChoicesBackup$DocumentJob(boolean z, Map map) {
            ChoicesBackup choicesBackup = this.owner.get();
            if (choicesBackup == null) {
                if (this.request != ChoicesBackup.SAVE_CHOICES || this.canceled) {
                    return;
                }
                Toast.makeText(this.context, z ? this.savedMessage : this.failedMessage, 1).show();
                return;
            }
            choicesBackup.finishDocumentJob(this, z, map);
        }
    }

    static InputStream pipeSlice(AssetFileDescriptor assetFileDescriptor) throws IOException {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(assetFileDescriptor.getParcelFileDescriptor());
        byte[] bArr = new byte[8192];
        long startOffset = assetFileDescriptor.getStartOffset();
        while (startOffset > 0) {
            int i = autoCloseInputStream.read(bArr, 0, (int) Math.min(8192, startOffset));
            if (i < 0) {
                throw new EOFException("Choices document ends before its slice");
            }
            startOffset -= (long) i;
        }
        return new FilterInputStream(autoCloseInputStream, assetFileDescriptor) { // from class: app.hushmessenger.extension.ChoicesBackup.1
            long remaining;

            {
                this.remaining = assetFileDescriptor.getDeclaredLength();
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.remaining <= 0) {
                    return -1;
                }
                int i2 = super.read();
                if (i2 >= 0) {
                    this.remaining--;
                }
                return i2;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr2, int i2, int i3) throws IOException {
                if (i3 == 0) {
                    return 0;
                }
                if (this.remaining <= 0) {
                    return -1;
                }
                int i4 = super.read(bArr2, i2, (int) Math.min(i3, this.remaining));
                if (i4 > 0) {
                    this.remaining -= (long) i4;
                }
                return i4;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) throws IOException {
                if (j <= 0 || this.remaining <= 0) {
                    return 0L;
                }
                long jSkip = super.skip(Math.min(j, this.remaining));
                this.remaining -= jSkip;
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return (int) Math.min(super.available(), this.remaining);
            }
        };
    }
}
