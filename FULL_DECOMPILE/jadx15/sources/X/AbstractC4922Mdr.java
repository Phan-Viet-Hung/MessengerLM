package X;

/* JADX INFO: renamed from: X.Mdr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4922Mdr {
    public static final String A00(String str, int i, int i2) {
        csz.A0q(str, 0);
        StringBuilder sbA0q = 001.A0q();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (A01(cCharAt)) {
                sbA0q.append(cCharAt);
            }
        }
        String string = sbA0q.toString();
        int length2 = string.length();
        if (length2 < i) {
            if (length2 + i2 < i) {
                return string;
            }
            i -= i2;
        }
        return string.substring(0, i);
    }

    public static final boolean A01(char c) {
        char c2;
        if ('a' <= c) {
            c2 = '{';
        } else if ('A' <= c) {
            c2 = '[';
        } else {
            if ('0' > c) {
                return false;
            }
            c2 = ':';
        }
        return c < c2;
    }
}
