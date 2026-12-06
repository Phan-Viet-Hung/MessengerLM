package X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.security.MessageDigest;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class L73 {
    public final 64v A00;

    public L73(64v r1) {
        this.A00 = r1;
    }

    public static final String A00(String str) {
        if (str.length() == 0) {
            return "";
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(1Hf.A05));
        csz.A0a(bArrDigest);
        return 18r.A0B(L82.A01(80), bArrDigest);
    }

    public static final String[] A01(String str) {
        if (str.length() == 0) {
            return new String[]{"", ""};
        }
        List listA17 = QJX.A17(str, new String[]{"|"}, 2);
        return new String[]{(String) (listA17.size() > 0 ? listA17.get(0) : ""), (String) (1 < listA17.size() ? listA17.get(1) : "")};
    }

    public final String A02() {
        String strA0s = A01(7Bs.A0s((FbSharedPreferences) 195.A02(163914), 64v.A01))[0];
        if (strA0s.length() <= 0) {
            strA0s = 7Bs.A0s((FbSharedPreferences) 195.A02(163914), 64v.A00);
        }
        5fr.A00(strA0s);
        return strA0s;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (X.csz.areEqual(r1, r2) != false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String A03(java.lang.Integer r9, java.lang.String r10, java.lang.String r11) {
        /*
            r8 = this;
            monitor-enter(r8)
            r6 = 0
            r3 = 1
            X.csz.A0f(r11)     // Catch: java.lang.Throwable -> L8b
            r7 = 163914(0x2804a, float:2.29692E-40)
            java.lang.Object r0 = X.195.A02(r7)     // Catch: java.lang.Throwable -> L8b
            com.facebook.prefs.shared.FbSharedPreferences r0 = (com.facebook.prefs.shared.FbSharedPreferences) r0     // Catch: java.lang.Throwable -> L8b
            X.1Dh r4 = X.64v.A01     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = X.7Bs.A0s(r0, r4)     // Catch: java.lang.Throwable -> L8b
            java.lang.String[] r2 = A01(r0)     // Catch: java.lang.Throwable -> L8b
            r5 = r2[r6]     // Catch: java.lang.Throwable -> L8b
            int r0 = r5.length()     // Catch: java.lang.Throwable -> L8b
            if (r0 != 0) goto L2d
            java.lang.Object r1 = X.195.A02(r7)     // Catch: java.lang.Throwable -> L8b
            com.facebook.prefs.shared.FbSharedPreferences r1 = (com.facebook.prefs.shared.FbSharedPreferences) r1     // Catch: java.lang.Throwable -> L8b
            X.1Dh r0 = X.64v.A00     // Catch: java.lang.Throwable -> L8b
            java.lang.String r5 = X.7Bs.A0s(r1, r0)     // Catch: java.lang.Throwable -> L8b
        L2d:
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L8b
            int r3 = r9.intValue()     // Catch: java.lang.Throwable -> L8b
            if (r3 == r6) goto L3a
            if (r10 != 0) goto L38
            goto L47
        L38:
            r0 = r10
            goto L49
        L3a:
            int r0 = r5.length()     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L59
            int r0 = r11.length()     // Catch: java.lang.Throwable -> L8b
            if (r0 <= 0) goto L86
            goto L59
        L47:
            java.lang.String r0 = ""
        L49:
            java.lang.String r1 = A00(r0)     // Catch: java.lang.Throwable -> L8b
            int r0 = r5.length()     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L59
            boolean r0 = X.csz.areEqual(r1, r2)     // Catch: java.lang.Throwable -> L8b
            if (r0 != 0) goto L86
        L59:
            java.lang.String r2 = X.18l.A0f()     // Catch: java.lang.Throwable -> L8b
            if (r3 == r6) goto L68
            if (r10 != 0) goto L63
            java.lang.String r10 = ""
        L63:
            java.lang.String r1 = A00(r10)     // Catch: java.lang.Throwable -> L8b
            goto L6a
        L68:
            java.lang.String r1 = ""
        L6a:
            java.lang.String r0 = "|"
            java.lang.String r1 = X.0SF.A0o(r2, r0, r1)     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r0 = X.195.A02(r7)     // Catch: java.lang.Throwable -> L8b
            com.facebook.prefs.shared.FbSharedPreferences r0 = (com.facebook.prefs.shared.FbSharedPreferences) r0     // Catch: java.lang.Throwable -> L8b
            X.5jn r0 = r0.edit()     // Catch: java.lang.Throwable -> L8b
            r0.FOy(r4, r1)     // Catch: java.lang.Throwable -> L8b
            r0.commit()     // Catch: java.lang.Throwable -> L8b
            X.5fr.A00(r2)     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r8)
            return r2
        L86:
            X.5fr.A00(r5)     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r8)
            return r5
        L8b:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L8b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.L73.A03(java.lang.Integer, java.lang.String, java.lang.String):java.lang.String");
    }
}
