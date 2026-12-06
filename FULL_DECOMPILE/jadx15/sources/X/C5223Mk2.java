package X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* JADX INFO: renamed from: X.Mk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5223Mk2 {
    public String A00;
    public boolean A01;
    public final 0MK A02 = AbstractC1601L6u.A0O();

    public static final QuickPerformanceLogger A00(C5223Mk2 c5223Mk2) {
        return AbstractC1602L6v.A0n(c5223Mk2.A02);
    }

    public static final void A01(C5223Mk2 c5223Mk2, short s) {
        c5223Mk2.A01 = false;
        c5223Mk2.A00 = null;
        AbstractC1602L6v.A0n(c5223Mk2.A02).markerEnd(755121316, s);
    }

    public final void A02() {
        if (!AbstractC1602L6v.A0n(this.A02).isMarkerOn(755121316) || this.A01) {
            return;
        }
        this.A01 = true;
        AbstractC1602L6v.A0n(this.A02).markerPoint(755121316, "normal_avatar_stickers_loaded");
    }
}
