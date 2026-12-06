package X;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: X.Mku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5268Mku {
    public static final Set A00 = 18r.A0O(new String[]{"fbcdn.net", "cdninstagram.com"});

    /* JADX WARN: Code duplicated, block: B:9:0x0012  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
    
        if (r8 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String A00(java.lang.Long r6, java.lang.String r7, java.lang.String r8, kotlin.jvm.functions.Function3 r9) {
        /*
            r5 = 0
            if (r7 == 0) goto L19
            boolean r0 = A02(r7)
            if (r0 == 0) goto L19
        L9:
            if (r8 == 0) goto L12
            boolean r0 = A02(r8)
            r4 = r8
            if (r0 != 0) goto L13
        L12:
            r4 = r5
        L13:
            if (r7 == 0) goto L79
            if (r8 == 0) goto L57
            r3 = 0
            goto L1b
        L19:
            r7 = r5
            goto L9
        L1b:
            android.net.Uri r3 = X.09E.A04(r8)     // Catch: java.lang.Throwable -> L1f
        L1f:
            r2 = 0
            if (r3 == 0) goto L52
            java.lang.String r0 = "entity_id"
            java.lang.String r0 = r3.getQueryParameter(r0)     // Catch: java.lang.RuntimeException -> L52
            if (r0 == 0) goto L52
            boolean r0 = X.QJX.A19(r0)     // Catch: java.lang.RuntimeException -> L52
            if (r0 != 0) goto L52
            java.lang.String r0 = r3.getUserInfo()
            if (r0 != 0) goto L52
            int r1 = r3.getPort()
            r0 = -1
            if (r1 != r0) goto L52
            boolean r0 = r3.isRelative()
            if (r0 == 0) goto L5b
            java.lang.String r1 = r3.getPath()
            r0 = 34
            java.lang.String r0 = X.000.A00(r0)
            boolean r2 = r0.equals(r1)
        L52:
            if (r2 != 0) goto L55
            r8 = r5
        L55:
            if (r8 != 0) goto L60
        L57:
            if (r4 == 0) goto L78
            r8 = r4
            goto L60
        L5b:
            boolean r2 = A02(r8)
            goto L52
        L60:
            java.lang.Object r1 = r9.invoke(r7, r8, r6)     // Catch: java.lang.RuntimeException -> L79
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.RuntimeException -> L79
            boolean r0 = r7.equals(r1)
            if (r0 != 0) goto L78
            if (r1 == 0) goto L79
            boolean r0 = A02(r1)
            if (r0 == 0) goto L75
            r5 = r1
        L75:
            if (r5 == 0) goto L79
            return r5
        L78:
            return r7
        L79:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC5268Mku.A00(java.lang.Long, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3):java.lang.String");
    }

    public static final boolean A01(String str) {
        String host;
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 != null) {
            String scheme = uriA04.getScheme();
            if ("https".equals(scheme != null ? 4HW.A15(scheme) : null) && uriA04.getPort() == -1 && uriA04.getUserInfo() == null && (host = uriA04.getHost()) != null) {
                String strA15 = 4HW.A15(host);
                Set set = A00;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        String strA0n = 001.A0n(it);
                        if (strA15.equals(strA0n) || strA15.endsWith(0SF.A0b(".", strA0n))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A02(String str) {
        String path;
        String strA00;
        if (A01(str)) {
            return true;
        }
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 != null) {
            String scheme = uriA04.getScheme();
            if ("https".equals(scheme != null ? 4HW.A15(scheme) : null) && uriA04.getPort() == -1 && uriA04.getUserInfo() == null) {
                try {
                    String queryParameter = uriA04.getQueryParameter("entity_id");
                    if (queryParameter != null && !QJX.A19(queryParameter)) {
                        String host = uriA04.getHost();
                        String strA15 = host != null ? 4HW.A15(host) : null;
                        if ("i.instagram.com".equals(strA15)) {
                            path = uriA04.getPath();
                            strA00 = "/api/v1/direct_v2/media_fallback/";
                        } else if (ANQ.A00(373).equals(strA15)) {
                            path = uriA04.getPath();
                            strA00 = 000.A00(34);
                        }
                        return strA00.equals(path);
                    }
                } catch (RuntimeException unused2) {
                }
            }
        }
        return false;
    }
}
