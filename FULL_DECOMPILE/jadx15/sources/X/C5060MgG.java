package X;

import android.net.Uri;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5060MgG {
    public static final C5060MgG A00 = new C5060MgG();

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:9:0x0022 A[PHI: r1
      0x0022: PHI (r1v5 java.lang.String) = (r1v1 java.lang.String), (r1v6 java.lang.String) binds: [B:15:0x0034, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    public final C6173N5d A00(LKL lkl) {
        String strA0F;
        String strA0E;
        Uri uriA04;
        String scheme;
        String scheme2;
        L76 l76A05 = lkl.A05(LKK.class, "cta");
        C1887LJo c1887LJo = l76A05 != null ? new C1887LJo(l76A05.A00) : null;
        C4380MNh c4380MNh = null;
        if (c1887LJo == null) {
            strA0F = null;
            if (c1887LJo != null) {
                strA0E = c1887LJo.A0E("android_deeplink_url");
                if (strA0E != null) {
                    strA0E = c1887LJo.A0F("deeplink_url");
                    if (!QJX.A19(strA0E)) {
                        uriA04 = null;
                        uriA04 = 09E.A04(strA0E);
                        if (uriA04 != null) {
                        }
                    }
                } else {
                    strA0E = c1887LJo.A0F("deeplink_url");
                    if (!QJX.A19(strA0E)) {
                        uriA04 = null;
                        uriA04 = 09E.A04(strA0E);
                        if (uriA04 != null) {
                        }
                    }
                }
            }
            String strA0F2 = lkl.A0F("local_identifier");
            String strA0F3 = lkl.A0F("device_id");
            String strA0F4 = lkl.A0F("media_type");
            if (strA0F != null) {
                c4380MNh = new C4380MNh();
                c4380MNh.A01 = strA0F;
                c4380MNh.A00 = strA0E;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            C6173N5d c6173N5d = new C6173N5d();
            c6173N5d.A02 = strA0F2;
            c6173N5d.A01 = strA0F3;
            c6173N5d.A03 = strA0F4;
            c6173N5d.A00 = c4380MNh;
            c6173N5d.A04 = QJa.A00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c6173N5d;
        }
        strA0F = c1887LJo.A0F("text");
        if (QJX.A19(strA0F)) {
            strA0F = null;
            if (c1887LJo != null) {
                strA0E = c1887LJo.A0E("android_deeplink_url");
                if (strA0E != null) {
                    strA0E = c1887LJo.A0F("deeplink_url");
                    if (!QJX.A19(strA0E)) {
                        uriA04 = null;
                        uriA04 = 09E.A04(strA0E);
                        if (uriA04 != null) {
                        }
                    }
                } else {
                    strA0E = c1887LJo.A0F("deeplink_url");
                    if (!QJX.A19(strA0E)) {
                        uriA04 = null;
                        uriA04 = 09E.A04(strA0E);
                        if (uriA04 != null) {
                        }
                    }
                }
            }
        } else {
            strA0E = c1887LJo.A0E("android_deeplink_url");
            if (strA0E != null || QJX.A19(strA0E)) {
                strA0E = c1887LJo.A0F("deeplink_url");
                if (!QJX.A19(strA0E)) {
                    uriA04 = null;
                    try {
                        uriA04 = 09E.A04(strA0E);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null || (scheme = uriA04.getScheme()) == null || QJX.A19(scheme)) {
                    }
                }
            } else {
                Uri uriA05 = null;
                try {
                    uriA05 = 09E.A04(strA0E);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                if (uriA05 == null || (scheme2 = uriA05.getScheme()) == null || QJX.A19(scheme2)) {
                    strA0E = c1887LJo.A0F("deeplink_url");
                    if (!QJX.A19(strA0E)) {
                        uriA04 = null;
                        uriA04 = 09E.A04(strA0E);
                        if (uriA04 != null) {
                        }
                    }
                }
            }
        }
        String strA0F5 = lkl.A0F("local_identifier");
        String strA0F6 = lkl.A0F("device_id");
        String strA0F7 = lkl.A0F("media_type");
        if (strA0F != null && strA0E != null) {
            c4380MNh = new C4380MNh();
            c4380MNh.A01 = strA0F;
            c4380MNh.A00 = strA0E;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C6173N5d c6173N5d2 = new C6173N5d();
        c6173N5d2.A02 = strA0F5;
        c6173N5d2.A01 = strA0F6;
        c6173N5d2.A03 = strA0F7;
        c6173N5d2.A00 = c4380MNh;
        c6173N5d2.A04 = QJa.A00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6173N5d2;
        strA0E = null;
        String strA0F8 = lkl.A0F("local_identifier");
        String strA0F9 = lkl.A0F("device_id");
        String strA0F10 = lkl.A0F("media_type");
        if (strA0F != null) {
            c4380MNh = new C4380MNh();
            c4380MNh.A01 = strA0F;
            c4380MNh.A00 = strA0E;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C6173N5d c6173N5d3 = new C6173N5d();
        c6173N5d3.A02 = strA0F8;
        c6173N5d3.A01 = strA0F9;
        c6173N5d3.A03 = strA0F10;
        c6173N5d3.A00 = c4380MNh;
        c6173N5d3.A04 = QJa.A00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6173N5d3;
    }
}
