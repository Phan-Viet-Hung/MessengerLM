package app.hushmessenger.extension;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class LastCrash {
    static final String FILE = "hushmessenger-last-crash";
    static final int FRAMES = 5;
    static final long KEEP_MS = 259200000;
    static final int MAX = 400;

    private LastCrash() {
    }

    static String summary(Throwable th) {
        if (th == null) {
            return "";
        }
        int i = 0;
        Throwable cause = th;
        for (int i2 = 0; i2 < 16 && cause.getCause() != null && cause.getCause() != cause; i2++) {
            cause = cause.getCause();
        }
        StringBuilder sb = new StringBuilder(th.getClass().getName());
        if (cause != th) {
            sb.append(" caused by ").append(cause.getClass().getName());
        }
        StackTraceElement[] stackTrace = cause.getStackTrace();
        while (stackTrace != null && i < Math.min(FRAMES, stackTrace.length)) {
            StackTraceElement stackTraceElement = stackTrace[i];
            sb.append(i == 0 ? " at " : " < ").append(stackTraceElement.getClassName()).append('.').append(stackTraceElement.getMethodName());
            if (stackTraceElement.getLineNumber() >= 0) {
                sb.append('(').append(stackTraceElement.getLineNumber()).append(')');
            }
            i++;
        }
        return clean(sb.toString());
    }

    static String clean(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length() && sb.length() < MAX; i++) {
            char cCharAt = str.charAt(i);
            if (!((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z') || ((cCharAt >= '0' && cCharAt <= '9') || "_$.<>() -".indexOf(cCharAt) >= 0))) {
                cCharAt = '?';
            }
            sb.append(cCharAt);
        }
        return sb.toString().trim();
    }

    static void record(File file, Throwable th, long j) {
        if (file == null) {
            return;
        }
        String strSummary = summary(th);
        if (strSummary.isEmpty()) {
            return;
        }
        Throwable th2 = null;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, FILE));
            try {
                fileOutputStream.write((j + "\n" + strSummary).getBytes(StandardCharsets.US_ASCII));
            } finally {
                fileOutputStream.close();
            }
        } catch (Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th2.addSuppressed(th3);
                } catch (IOException | RuntimeException e) {
                    return;
                }
            }
            throw null;
        }
    }

    static String read(File file, long j) {
        if (file == null) {
            return "";
        }
        File file2 = new File(file, FILE);
        if (!file2.isFile() || file2.length() > 2048) {
            return "";
        }
        int length = (int) file2.length();
        byte[] bArr = new byte[length];
        Throwable th = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file2);
            int i = 0;
            while (i < length) {
                try {
                    int i2 = fileInputStream.read(bArr, i, length - i);
                    if (i2 < 0) {
                        break;
                    }
                    i += i2;
                } catch (Throwable th2) {
                    fileInputStream.close();
                    throw th2;
                }
            }
            String[] strArrSplit = new String(bArr, 0, i, StandardCharsets.US_ASCII).split("\n", 2);
            if (strArrSplit.length >= 2) {
                long j2 = Long.parseLong(strArrSplit[0].trim());
                String strClean = (j2 > j || j - j2 > KEEP_MS) ? "" : clean(strArrSplit[1]);
                fileInputStream.close();
                return strClean;
            }
            fileInputStream.close();
            return "";
        } catch (Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (IOException | RuntimeException e) {
                    return "";
                }
            }
            throw null;
        }
    }
}
