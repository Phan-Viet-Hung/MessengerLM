package X;

/* JADX INFO: renamed from: X.Mer, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4982Mer {
    public static final int[] A00 = {-16751392, -53184, -692173};

    public static final int A00(String str, String str2) {
        String strA0e;
        int length;
        csz.A0o(str2);
        if (str != null && (strA0e = QJX.A0e("#", str)) != null && (length = strA0e.length()) == 6) {
            int i = 0;
            do {
                char cCharAt = strA0e.charAt(i);
                if ('0' <= cCharAt && (cCharAt < ':' || ('A' <= cCharAt && (cCharAt < 'G' || ('a' <= cCharAt && cCharAt < 'g'))))) {
                    i++;
                }
            } while (i < length);
            return (int) (Long.parseLong(strA0e, 16) | 4278190080L);
        }
        return A00[(str2.hashCode() & Integer.MAX_VALUE) % 3];
    }
}
