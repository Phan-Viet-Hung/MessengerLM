package X;

import android.net.Uri;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MT6 {
    public static final Uri A00(LMP lmp) {
        String strA0E;
        Uri uriA04 = null;
        if (lmp != null) {
            try {
                strA0E = H1F.A00(Long.valueOf(lmp.A04("expiration_timestamp_ms")), lmp.A0E("url"), lmp.A0E("url_fallback"));
            } catch (IllegalArgumentException unused) {
                strA0E = lmp.A0E("url");
            }
            if (strA0E != null) {
                try {
                    uriA04 = 09E.A04(strA0E);
                    return uriA04;
                } catch (SecurityException | UnsupportedOperationException unused2) {
                    return uriA04;
                }
            }
        }
        return null;
    }
}
