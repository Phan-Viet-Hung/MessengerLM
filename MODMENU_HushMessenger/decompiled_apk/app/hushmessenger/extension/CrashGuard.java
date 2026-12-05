package app.hushmessenger.extension;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.AtomicFile;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class CrashGuard {
    private static final String CRASHED = "crashed";
    static final String CRASH_STREAK = "hushmessenger-start-crashes";
    static final String START_RECORD = "hushmessenger-start";
    static final int THRESHOLD = 3;
    static final long WINDOW_MS = 60000;
    private static volatile File filesDir;
    private static volatile boolean safeModeActive;
    private static volatile long startElapsed;
    private static final AtomicBoolean STARTED = new AtomicBoolean();
    private static final AtomicBoolean CRASH_MARKED = new AtomicBoolean();
    static Function<File, AtomicFile> atomicFiles = new CrashGuard$$ExternalSyntheticLambda0();
    static StagedInput stagedInput = new CrashGuard$$ExternalSyntheticLambda1();

    interface StagedInput {
        FileInputStream open(File file) throws IOException;
    }

    static void onProcessStart(Context context) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (context == null || sharedPreferences == null || !STARTED.compareAndSet(false, true)) {
            return;
        }
        startElapsed = SystemClock.elapsedRealtime();
        try {
            safeModeActive = sharedPreferences.getBoolean("safe_mode", false);
            filesDir = context.getFilesDir();
            countLastStart(context, sharedPreferences);
        } catch (RuntimeException e) {
            persistenceFailure("reading the last start", e);
            if (e instanceof ClassCastException) {
                throw new IllegalStateException("Invalid crash guard preference");
            }
        }
    }

    static boolean isSafeMode() {
        return safeModeActive;
    }

    static boolean clearSafeMode() {
        synchronized (CrashGuard.class) {
            SharedPreferences sharedPreferences = Settings.preferences;
            File file = filesDir;
            if (file == null) {
                persistenceFailure("clearing safe mode", null);
                return false;
            }
            if (sharedPreferences != null) {
                try {
                    if (sharedPreferences.edit().putBoolean("safe_mode", false).commit()) {
                        if (!write(new File(file, CRASH_STREAK), "0")) {
                            try {
                                if (!sharedPreferences.edit().putBoolean("safe_mode", true).commit()) {
                                    persistenceFailure("restoring safe mode", null);
                                }
                            } catch (RuntimeException e) {
                                persistenceFailure("restoring safe mode", e);
                            }
                            return false;
                        }
                        safeModeActive = false;
                        if (HostScreens.started && !HostScreens.failed && Settings.installed.contains("material_you")) {
                            MaterialYouTheme.bind();
                        }
                        if (HostScreens.started && !HostScreens.failed && Settings.installed.contains("text_style")) {
                            TextStyleActivity.refresh();
                        }
                        return true;
                    }
                } catch (RuntimeException e2) {
                    persistenceFailure("clearing safe mode", e2);
                    return false;
                }
                throw th;
            }
            persistenceFailure("clearing safe mode", null);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065 A[Catch: NumberFormatException -> 0x007c, all -> 0x011c, TryCatch #4 {NumberFormatException -> 0x007c, blocks: (B:28:0x0058, B:30:0x0065, B:31:0x0076, B:32:0x007b), top: B:74:0x0058, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0076 A[Catch: NumberFormatException -> 0x007c, all -> 0x011c, TryCatch #4 {NumberFormatException -> 0x007c, blocks: (B:28:0x0058, B:30:0x0065, B:31:0x0076, B:32:0x007b), top: B:74:0x0058, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0087 A[Catch: all -> 0x011c, TryCatch #3 {, blocks: (B:4:0x0003, B:8:0x0009, B:16:0x0035, B:19:0x0040, B:20:0x0045, B:28:0x0058, B:30:0x0065, B:31:0x0076, B:32:0x007b, B:36:0x0087, B:38:0x008e, B:41:0x009b, B:42:0x009d, B:44:0x00af, B:54:0x00cb, B:61:0x00e1, B:48:0x00b9, B:52:0x00c3, B:60:0x00db, B:34:0x007e, B:22:0x0049), top: B:73:0x0003, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008e A[Catch: all -> 0x011c, TryCatch #3 {, blocks: (B:4:0x0003, B:8:0x0009, B:16:0x0035, B:19:0x0040, B:20:0x0045, B:28:0x0058, B:30:0x0065, B:31:0x0076, B:32:0x007b, B:36:0x0087, B:38:0x008e, B:41:0x009b, B:42:0x009d, B:44:0x00af, B:54:0x00cb, B:61:0x00e1, B:48:0x00b9, B:52:0x00c3, B:60:0x00db, B:34:0x007e, B:22:0x0049), top: B:73:0x0003, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b A[Catch: all -> 0x011c, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:8:0x0009, B:16:0x0035, B:19:0x0040, B:20:0x0045, B:28:0x0058, B:30:0x0065, B:31:0x0076, B:32:0x007b, B:36:0x0087, B:38:0x008e, B:41:0x009b, B:42:0x009d, B:44:0x00af, B:54:0x00cb, B:61:0x00e1, B:48:0x00b9, B:52:0x00c3, B:60:0x00db, B:34:0x007e, B:22:0x0049), top: B:73:0x0003, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9 A[Catch: RuntimeException -> 0x00c0, all -> 0x011c, TRY_ENTER, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00c0, blocks: (B:42:0x009d, B:48:0x00b9), top: B:71:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00db A[Catch: all -> 0x011c, TryCatch #3 {, blocks: (B:4:0x0003, B:8:0x0009, B:16:0x0035, B:19:0x0040, B:20:0x0045, B:28:0x0058, B:30:0x0065, B:31:0x0076, B:32:0x007b, B:36:0x0087, B:38:0x008e, B:41:0x009b, B:42:0x009d, B:44:0x00af, B:54:0x00cb, B:61:0x00e1, B:48:0x00b9, B:52:0x00c3, B:60:0x00db, B:34:0x007e, B:22:0x0049), top: B:73:0x0003, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static synchronized void countLastStart(Context context, SharedPreferences sharedPreferences) {
        boolean z;
        String strTrim;
        int iMin;
        RuntimeException e;
        File file = filesDir;
        if (file == null) {
            return;
        }
        File file2 = new File(file, START_RECORD);
        File file3 = new File(file, CRASH_STREAK);
        boolean zHasRecord = hasRecord(file2);
        boolean zHasRecord2 = hasRecord(file3);
        String str = read(file2);
        String str2 = read(file3);
        int i = 0;
        boolean z2 = str2 == null && zHasRecord2;
        if (str2 != null) {
            try {
                if (Integer.parseInt(str2.trim()) < 0) {
                    throw new NumberFormatException();
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (str != null) {
                    try {
                        strTrim = str.trim();
                        if (strTrim.matches("[0-9]+ [0-9]+(?: crashed)?")) {
                            throw new NumberFormatException();
                        }
                        String[] strArrSplit = strTrim.split(" ");
                        Integer.parseInt(strArrSplit[0]);
                        Long.parseLong(strArrSplit[1]);
                    } catch (NumberFormatException e2) {
                        persistenceFailure("reading the start record", e2);
                        z = false;
                    }
                }
                if (z) {
                    if (diedYoungFromACrash(context, str)) {
                        iMin = Math.min(THRESHOLD, parseCount(str2)) + 1;
                    } else {
                        iMin = 0;
                    }
                    if (iMin >= THRESHOLD) {
                        safeModeActive = true;
                        try {
                            if (sharedPreferences.edit().putBoolean("safe_mode", true).commit()) {
                                persistenceFailure("saving safe mode", null);
                                i = iMin;
                            } else {
                                try {
                                    Log.w("MessengerLM", "CrashGuard: safe mode activated after 3 crashes");
                                } catch (RuntimeException e3) {
                                    e = e3;
                                    persistenceFailure("saving safe mode", e);
                                }
                            }
                        } catch (RuntimeException e4) {
                            i = iMin;
                            e = e4;
                        }
                    } else {
                        i = iMin;
                    }
                    write(file3, Integer.toString(i));
                } else if (z2 || (!zHasRecord && !zHasRecord2)) {
                    write(file3, "0");
                }
                write(file2, Process.myPid() + " " + System.currentTimeMillis());
                installCrashMark();
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: app.hushmessenger.extension.CrashGuard$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        CrashGuard.survivedTheStart();
                    }
                }, WINDOW_MS);
                return;
            } catch (NumberFormatException e5) {
                persistenceFailure("reading the crash count", e5);
                z2 = true;
                str2 = null;
            }
        } else {
            if (str != null) {
                z = true;
            } else {
                z = false;
            }
            if (str != null) {
                strTrim = str.trim();
                if (strTrim.matches("[0-9]+ [0-9]+(?: crashed)?")) {
                    throw new NumberFormatException();
                }
                String[] strArrSplit2 = strTrim.split(" ");
                Integer.parseInt(strArrSplit2[0]);
                Long.parseLong(strArrSplit2[1]);
            }
            if (z) {
                if (diedYoungFromACrash(context, str)) {
                    iMin = Math.min(THRESHOLD, parseCount(str2)) + 1;
                } else {
                    iMin = 0;
                }
                if (iMin >= THRESHOLD) {
                    safeModeActive = true;
                    if (sharedPreferences.edit().putBoolean("safe_mode", true).commit()) {
                        persistenceFailure("saving safe mode", null);
                        i = iMin;
                    } else {
                        Log.w("MessengerLM", "CrashGuard: safe mode activated after 3 crashes");
                    }
                } else {
                    i = iMin;
                }
                write(file3, Integer.toString(i));
            } else if (z2) {
                write(file3, "0");
            } else {
                write(file3, "0");
            }
            write(file2, Process.myPid() + " " + System.currentTimeMillis());
            installCrashMark();
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: app.hushmessenger.extension.CrashGuard$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CrashGuard.survivedTheStart();
                }
            }, WINDOW_MS);
            return;
        }
        throw th;
    }

    static synchronized void survivedTheStart() {
        File file = filesDir;
        if (file == null) {
            return;
        }
        if (CRASH_MARKED.get()) {
            return;
        }
        if (write(new File(file, CRASH_STREAK), "0")) {
            File file2 = new File(file, START_RECORD);
            try {
                atomicFiles.apply(file2).delete();
                if (hasRecord(file2)) {
                    persistenceFailure("clearing the start record", null);
                }
            } catch (RuntimeException e) {
                persistenceFailure("clearing the start record", e);
            }
        }
    }

    static boolean diedYoungFromACrash(Context context, String str) {
        ApplicationExitInfo applicationExitInfoFirstExitSince;
        String[] strArrSplit = str.trim().split(" ");
        try {
            int i = Integer.parseInt(strArrSplit[0]);
            long j = strArrSplit.length > 1 ? Long.parseLong(strArrSplit[1]) : 0L;
            boolean z = strArrSplit.length > 2 && CRASHED.equals(strArrSplit[2]);
            if (Build.VERSION.SDK_INT >= 30 && (applicationExitInfoFirstExitSince = firstExitSince(context, i, j)) != null) {
                int reason = applicationExitInfoFirstExitSince.getReason();
                return (reason == 4 || reason == 5 || reason == 6) && applicationExitInfoFirstExitSince.getTimestamp() - j <= WINDOW_MS;
            }
            return z;
        } catch (RuntimeException e) {
            return false;
        }
    }

    private static ApplicationExitInfo firstExitSince(Context context, int i, long j) {
        ActivityManager activityManager;
        List<ApplicationExitInfo> historicalProcessExitReasons;
        ApplicationExitInfo applicationExitInfo = null;
        if (Build.VERSION.SDK_INT < 30 || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || (historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, i, 16)) == null) {
            return null;
        }
        for (ApplicationExitInfo applicationExitInfo2 : historicalProcessExitReasons) {
            if (applicationExitInfo2.getPid() == i && applicationExitInfo2.getTimestamp() >= j && (applicationExitInfo == null || applicationExitInfo2.getTimestamp() < applicationExitInfo.getTimestamp())) {
                applicationExitInfo = applicationExitInfo2;
            }
        }
        return applicationExitInfo;
    }

    private static void installCrashMark() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler instanceof CrashMark) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new CrashMark(defaultUncaughtExceptionHandler));
    }

    static synchronized void markCrash() {
        File file = filesDir;
        if (file != null && SystemClock.elapsedRealtime() - startElapsed <= WINDOW_MS) {
            if (CRASH_MARKED.compareAndSet(false, true)) {
                File file2 = new File(file, START_RECORD);
                String str = read(file2);
                if (str != null && !str.trim().endsWith(CRASHED)) {
                    write(file2, str.trim() + " crashed");
                }
            }
        }
    }

    private static final class CrashMark implements Thread.UncaughtExceptionHandler {
        private final Thread.UncaughtExceptionHandler delegate;

        CrashMark(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.delegate = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            try {
                LastCrash.record(CrashGuard.filesDir, th, System.currentTimeMillis());
            } catch (Throwable th2) {
            }
            try {
                CrashGuard.markCrash();
            } catch (Throwable th3) {
            }
            if (this.delegate != null) {
                this.delegate.uncaughtException(thread, th);
            }
        }
    }

    static int parseCount(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Math.max(0, Integer.parseInt(str.trim()));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static boolean hasRecord(File file) {
        if (file.exists()) {
            return true;
        }
        if (new File(file.getPath() + ".bak").exists()) {
            return true;
        }
        return new File(new StringBuilder().append(file.getPath()).append(".new").toString()).exists();
    }

    private static void persistenceFailure(String str, Throwable th) {
        String str2;
        if (th == null) {
            str2 = "";
        } else {
            str2 = " (" + th.getClass().getName() + ")";
        }
        Log.e("MessengerLM", "CrashGuard: persistence failed while " + str + str2);
    }

    static synchronized String read(File file) throws Throwable {
        Throwable th;
        boolean zHasRecord = hasRecord(file);
        try {
            FileInputStream fileInputStreamOpenRead = atomicFiles.apply(file).openRead();
            try {
                byte[] bArr = new byte[65];
                int i = 0;
                while (i < 65) {
                    int i2 = fileInputStreamOpenRead.read(bArr, i, 65 - i);
                    if (i2 < 0) {
                        break;
                    }
                    if (i2 == 0) {
                        throw new IOException("No record data");
                    }
                    i += i2;
                }
                if (i == 0 || i > 64) {
                    throw new IOException("Invalid record size");
                }
                for (int i3 = 0; i3 < i; i3++) {
                    int i4 = bArr[i3] & 255;
                    if (i4 >= 127 || (i4 < 32 && i4 != 9 && i4 != 10 && i4 != 13)) {
                        throw new IOException("Invalid record text");
                    }
                }
                String str = new String(bArr, 0, i, StandardCharsets.US_ASCII);
                if (fileInputStreamOpenRead != null) {
                    fileInputStreamOpenRead.close();
                }
                return str;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStreamOpenRead != null) {
                    try {
                        fileInputStreamOpenRead.close();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = null;
        }
        if (th == null) {
            throw th;
        }
        if (th == th) {
            throw th;
        }
        try {
            th.addSuppressed(th);
            throw th;
        } catch (FileNotFoundException e) {
            if (zHasRecord) {
                persistenceFailure("reading a record", e);
            }
            return null;
        } catch (IOException e2) {
            e = e2;
            persistenceFailure("reading a record", e);
            return null;
        } catch (RuntimeException e3) {
            e = e3;
            persistenceFailure("reading a record", e);
            return null;
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x013d A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v5 */
    static synchronized boolean write(File file, String str) {
        FileOutputStream fileOutputStreamStartWrite;
        boolean z;
        File file2 = new File(file.getPath() + ".bak");
        File file3 = new File(file.getPath() + ".new");
        boolean z2 = false;
        AtomicFile atomicFile = 0;
        AtomicFile atomicFile2 = null;
        if (str != null) {
            try {
                if (!str.isEmpty() && str.length() <= 64 && !str.chars().anyMatch(new IntPredicate() { // from class: app.hushmessenger.extension.CrashGuard$$ExternalSyntheticLambda2
                    @Override // java.util.function.IntPredicate
                    public final boolean test(int i) {
                        return CrashGuard.lambda$3(i);
                    }
                })) {
                    AtomicFile atomicFileApply = atomicFiles.apply(file);
                    try {
                        if (Build.VERSION.SDK_INT <= 29 && file.exists() && !file2.exists() && !file.renameTo(file2)) {
                            throw new IOException("Could not preserve the previous record");
                        }
                        fileOutputStreamStartWrite = atomicFileApply.startWrite();
                        try {
                            byte[] bytes = str.getBytes(StandardCharsets.US_ASCII);
                            fileOutputStreamStartWrite.write(bytes);
                            fileOutputStreamStartWrite.getFD().sync();
                            if (file3.exists()) {
                                file = file3;
                            }
                            try {
                                FileInputStream fileInputStreamOpen = stagedInput.open(file);
                                try {
                                    for (byte b : bytes) {
                                        if (fileInputStreamOpen.read() != (b & 255)) {
                                            throw new IOException("Invalid staged record");
                                        }
                                    }
                                    if (fileInputStreamOpen.read() != -1) {
                                        throw new IOException("Invalid staged record size");
                                    }
                                    if (fileInputStreamOpen != null) {
                                        fileInputStreamOpen.close();
                                    }
                                    try {
                                        atomicFileApply.finishWrite(fileOutputStreamStartWrite);
                                        if (file2.exists() || file3.exists()) {
                                            throw new IOException("Record replacement did not finish");
                                        }
                                        return true;
                                    } catch (IOException e) {
                                        e = e;
                                        Throwable th = e;
                                        z = true;
                                        e = th;
                                        atomicFile2 = atomicFileApply;
                                        try {
                                            persistenceFailure("writing a record", e);
                                            if (atomicFile2 != null) {
                                                if (z) {
                                                    try {
                                                        fileOutputStreamStartWrite.close();
                                                    } catch (IOException | RuntimeException e2) {
                                                        persistenceFailure("closing a record", e2);
                                                    }
                                                } else {
                                                    try {
                                                        atomicFile2.failWrite(fileOutputStreamStartWrite);
                                                    } catch (RuntimeException e3) {
                                                        persistenceFailure("restoring a record", e3);
                                                    }
                                                }
                                            }
                                            return false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z2 = z;
                                            atomicFile = atomicFile2;
                                            if (atomicFile != 0 && fileOutputStreamStartWrite != null) {
                                                if (z2) {
                                                    try {
                                                        fileOutputStreamStartWrite.close();
                                                    } catch (IOException | RuntimeException e4) {
                                                        persistenceFailure("closing a record", e4);
                                                    }
                                                } else {
                                                    try {
                                                        atomicFile.failWrite(fileOutputStreamStartWrite);
                                                    } catch (RuntimeException e5) {
                                                        persistenceFailure("restoring a record", e5);
                                                    }
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (RuntimeException e6) {
                                        e = e6;
                                        Throwable th3 = e;
                                        z = true;
                                        e = th3;
                                        atomicFile2 = atomicFileApply;
                                        persistenceFailure("writing a record", e);
                                        if (atomicFile2 != null) {
                                            if (z) {
                                                fileOutputStreamStartWrite.close();
                                            } else {
                                                atomicFile2.failWrite(fileOutputStreamStartWrite);
                                            }
                                        }
                                        return false;
                                    } catch (Throwable th4) {
                                        z2 = true;
                                        th = th4;
                                        atomicFile = atomicFileApply;
                                        if (atomicFile != 0) {
                                            if (z2) {
                                                fileOutputStreamStartWrite.close();
                                            } else {
                                                atomicFile.failWrite(fileOutputStreamStartWrite);
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    if (fileInputStreamOpen == null) {
                                        throw th5;
                                    }
                                    fileInputStreamOpen.close();
                                    throw th5;
                                }
                            } catch (Throwable th6) {
                                if (0 == 0) {
                                    throw th6;
                                }
                                if (null != th6) {
                                    atomicFile.addSuppressed(th6);
                                }
                                throw null;
                            }
                        } catch (IOException e7) {
                            e = e7;
                            z = false;
                            atomicFile2 = atomicFileApply;
                            persistenceFailure("writing a record", e);
                            if (atomicFile2 != null) {
                                if (z) {
                                    fileOutputStreamStartWrite.close();
                                } else {
                                    atomicFile2.failWrite(fileOutputStreamStartWrite);
                                }
                            }
                            return false;
                        } catch (RuntimeException e8) {
                            e = e8;
                            z = false;
                            atomicFile2 = atomicFileApply;
                            persistenceFailure("writing a record", e);
                            if (atomicFile2 != null) {
                                if (z) {
                                    fileOutputStreamStartWrite.close();
                                } else {
                                    atomicFile2.failWrite(fileOutputStreamStartWrite);
                                }
                            }
                            return false;
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    } catch (IOException e9) {
                        e = e9;
                        z = false;
                        fileOutputStreamStartWrite = null;
                        atomicFile2 = atomicFileApply;
                        persistenceFailure("writing a record", e);
                        if (atomicFile2 != null) {
                            if (z) {
                                fileOutputStreamStartWrite.close();
                            } else {
                                atomicFile2.failWrite(fileOutputStreamStartWrite);
                            }
                        }
                        return false;
                    } catch (RuntimeException e10) {
                        e = e10;
                        z = false;
                        fileOutputStreamStartWrite = null;
                        atomicFile2 = atomicFileApply;
                        persistenceFailure("writing a record", e);
                        if (atomicFile2 != null) {
                            if (z) {
                                fileOutputStreamStartWrite.close();
                            } else {
                                atomicFile2.failWrite(fileOutputStreamStartWrite);
                            }
                        }
                        return false;
                    } catch (Throwable th8) {
                        th = th8;
                        fileOutputStreamStartWrite = null;
                    }
                }
            } catch (IOException e11) {
                e = e11;
                z = false;
                fileOutputStreamStartWrite = null;
                persistenceFailure("writing a record", e);
                if (atomicFile2 != null && fileOutputStreamStartWrite != null) {
                    if (z) {
                        fileOutputStreamStartWrite.close();
                    } else {
                        atomicFile2.failWrite(fileOutputStreamStartWrite);
                    }
                }
                return false;
            } catch (RuntimeException e12) {
                e = e12;
                z = false;
                fileOutputStreamStartWrite = null;
                persistenceFailure("writing a record", e);
                if (atomicFile2 != null) {
                    if (z) {
                        fileOutputStreamStartWrite.close();
                    } else {
                        atomicFile2.failWrite(fileOutputStreamStartWrite);
                    }
                }
                return false;
            } catch (Throwable th9) {
                th = th9;
                fileOutputStreamStartWrite = null;
            }
        }
        throw new IOException("Invalid record text");
    }

    static /* synthetic */ boolean lambda$3(int i) {
        return i >= 127 || !(i >= 32 || i == 9 || i == 10 || i == 13);
    }

    static void resetForTests() {
        STARTED.set(false);
        HostScreens.started = false;
        HostScreens.failed = false;
        CRASH_MARKED.set(false);
        safeModeActive = false;
        filesDir = null;
        atomicFiles = new CrashGuard$$ExternalSyntheticLambda0();
        stagedInput = new CrashGuard$$ExternalSyntheticLambda1();
    }

    private CrashGuard() {
    }
}
