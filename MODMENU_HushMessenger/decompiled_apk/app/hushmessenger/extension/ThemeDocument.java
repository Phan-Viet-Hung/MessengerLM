package app.hushmessenger.extension;

import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ThemeDocument {
    static final int MAX_BYTES = 16384;
    static final String MIME = "application/json";
    static Executor worker = new Executor() { // from class: app.hushmessenger.extension.ThemeDocument$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ThemeDocument.lambda$0(runnable);
        }
    };
    private long generation;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final SettingsActivity page;
    private String saving;
    private final Consumer<ThemeFile> use;

    static /* synthetic */ void lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMThemeFile");
        thread.setDaemon(true);
        thread.start();
    }

    ThemeDocument(SettingsActivity settingsActivity, Consumer<ThemeFile> consumer) {
        this.page = settingsActivity;
        this.use = consumer;
    }

    void destroy() {
        this.generation++;
        this.saving = null;
    }

    void save(ThemeFile themeFile) {
        this.saving = themeFile.encode();
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType(MIME).putExtra("android.intent.extra.TITLE", fileName(themeFile.name)), 7109);
        } catch (ActivityNotFoundException | SecurityException e) {
            this.saving = null;
            this.page.feedback(this.page.text.get("theme_file_no_picker", new Object[0]), 1);
        }
    }

    void open() {
        try {
            this.page.startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("*/*").putExtra("android.intent.extra.MIME_TYPES", new String[]{MIME, "text/*", "application/octet-stream"}), 7110);
        } catch (ActivityNotFoundException | SecurityException e) {
            this.page.feedback(this.page.text.get("theme_file_no_picker", new Object[0]), 1);
        }
    }

    void result(int i, int i2, Intent intent) {
        Uri data = (i2 != -1 || intent == null) ? null : intent.getData();
        if (i == 7109) {
            String str = this.saving;
            this.saving = null;
            if (data == null || str == null) {
                return;
            }
            write(data, str);
            return;
        }
        if (i != 7110 || data == null) {
            return;
        }
        read(data);
    }

    private void write(final Uri uri, final String str) {
        final long j = this.generation;
        final ContentResolver contentResolver = this.page.getContentResolver();
        worker.execute(new Runnable() { // from class: app.hushmessenger.extension.ThemeDocument$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m277lambda$1$apphushmessengerextensionThemeDocument(contentResolver, uri, str, j);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-ThemeDocument, reason: not valid java name */
    /* synthetic */ void m277lambda$1$apphushmessengerextensionThemeDocument(ContentResolver contentResolver, Uri uri, String str, final long j) {
        int i;
        Throwable th = null;
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri, "wt");
            try {
                if (outputStreamOpenOutputStream == null) {
                    throw new IOException("no stream");
                }
                outputStreamOpenOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
                i = 1;
                final String str2 = i != 0 ? "theme_file_saved" : "theme_file_save_failed";
                final int i2 = i ^ 1;
                this.main.post(new Runnable() { // from class: app.hushmessenger.extension.ThemeDocument$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m278lambda$2$apphushmessengerextensionThemeDocument(j, str2, i2);
                    }
                });
            } catch (Throwable th2) {
                if (outputStreamOpenOutputStream == null) {
                    throw th2;
                }
                outputStreamOpenOutputStream.close();
                throw th2;
            }
        } catch (Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (IOException | RuntimeException e) {
                    Log.w("MessengerLM", "Can't save the theme file: " + e.getClass().getSimpleName());
                    i = 0;
                }
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-ThemeDocument, reason: not valid java name */
    /* synthetic */ void m278lambda$2$apphushmessengerextensionThemeDocument(long j, String str, int i) {
        if (j != this.generation || this.page.isFinishing()) {
            return;
        }
        this.page.feedback(this.page.text.get(str, new Object[0]), i);
    }

    private void read(final Uri uri) {
        final long j = this.generation;
        final ContentResolver contentResolver = this.page.getContentResolver();
        worker.execute(new Runnable() { // from class: app.hushmessenger.extension.ThemeDocument$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.m279lambda$3$apphushmessengerextensionThemeDocument(contentResolver, uri, j);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-ThemeDocument, reason: not valid java name */
    /* synthetic */ void m279lambda$3$apphushmessengerextensionThemeDocument(ContentResolver contentResolver, Uri uri, final long j) throws Throwable {
        Throwable th;
        Throwable th2;
        String str;
        String str2;
        final String str3;
        final ThemeFile themeFile;
        try {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                if (inputStreamOpenInputStream == null) {
                    throw new IOException("no stream");
                }
                String text = readText(inputStreamOpenInputStream);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th3) {
                        th = th3;
                        str = text;
                        th2 = null;
                        if (th2 != null) {
                            throw th;
                        }
                        if (th2 != th) {
                            try {
                                th2.addSuppressed(th);
                            } catch (IOException e) {
                                e = e;
                                Log.w("MessengerLM", "Can't open the theme file: " + e.getClass().getSimpleName());
                                str2 = "theme_file_unreadable";
                                text = str;
                                if (str2 == null) {
                                    try {
                                        str3 = str2;
                                        themeFile = ThemeFile.parse(text);
                                    } catch (RuntimeException e2) {
                                        Log.w("MessengerLM", "That file isn't a theme: " + e2.getClass().getSimpleName());
                                        str3 = "theme_file_invalid";
                                        themeFile = null;
                                    }
                                } else {
                                    str3 = str2;
                                    themeFile = null;
                                }
                                this.main.post(new Runnable() { // from class: app.hushmessenger.extension.ThemeDocument$$ExternalSyntheticLambda2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m280lambda$4$apphushmessengerextensionThemeDocument(j, str3, themeFile);
                                    }
                                });
                            } catch (SecurityException e3) {
                                e = e3;
                                Log.w("MessengerLM", "Can't open the theme file: " + e.getClass().getSimpleName());
                                str2 = "theme_file_unreadable";
                                text = str;
                                if (str2 == null) {
                                    str3 = str2;
                                    themeFile = ThemeFile.parse(text);
                                } else {
                                    str3 = str2;
                                    themeFile = null;
                                }
                                this.main.post(new Runnable() { // from class: app.hushmessenger.extension.ThemeDocument$$ExternalSyntheticLambda2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m280lambda$4$apphushmessengerextensionThemeDocument(j, str3, themeFile);
                                    }
                                });
                            } catch (RuntimeException e4) {
                                Log.w("MessengerLM", "That file isn't a theme: " + e4.getClass().getSimpleName());
                                str2 = "theme_file_invalid";
                                text = str;
                            }
                        }
                        throw th2;
                    }
                }
                str2 = null;
                if (str2 == null) {
                    str3 = str2;
                    themeFile = ThemeFile.parse(text);
                } else {
                    str3 = str2;
                    themeFile = null;
                }
                this.main.post(new Runnable() { // from class: app.hushmessenger.extension.ThemeDocument$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m280lambda$4$apphushmessengerextensionThemeDocument(j, str3, themeFile);
                    }
                });
            } catch (Throwable th4) {
                th2 = th4;
                if (inputStreamOpenInputStream == null) {
                    throw th2;
                }
                try {
                    inputStreamOpenInputStream.close();
                    throw th2;
                } catch (Throwable th5) {
                    th = th5;
                    str = null;
                    if (th2 != null) {
                        throw th;
                    }
                    if (th2 != th) {
                        th2.addSuppressed(th);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            th2 = null;
            str = null;
        }
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-ThemeDocument, reason: not valid java name */
    /* synthetic */ void m280lambda$4$apphushmessengerextensionThemeDocument(long j, String str, ThemeFile themeFile) {
        if (j != this.generation || this.page.isFinishing()) {
            return;
        }
        if (str == null) {
            this.use.accept(themeFile);
        } else {
            this.page.feedback(this.page.text.get(str, new Object[0]), 1);
        }
    }

    static String readText(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        do {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                return str.startsWith("\ufeff") ? str.substring(1) : str;
            }
        } while (byteArrayOutputStream.size() <= MAX_BYTES);
        throw new IllegalArgumentException("too big for a theme");
    }

    static String fileName(String str) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            for (int i = 0; i < str.length() && sb.length() < 40; i++) {
                char cCharAt = str.charAt(i);
                if (!Character.isLetterOrDigit(cCharAt) && cCharAt != ' ' && cCharAt != '-' && cCharAt != '_') {
                    cCharAt = ' ';
                }
                sb.append(cCharAt);
            }
        }
        String strReplaceAll = sb.toString().trim().replaceAll(" +", " ");
        if (strReplaceAll.isEmpty()) {
            strReplaceAll = "MessengerLM theme";
        }
        return strReplaceAll + ".json";
    }
}
