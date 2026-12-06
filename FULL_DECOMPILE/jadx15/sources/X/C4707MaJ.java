package X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: renamed from: X.MaJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4707MaJ {
    public final 0MK A00 = ANR.A0P();

    public final void A00() {
        5jn r1 = ((FbSharedPreferences) this.A00.DRE()).edit();
        r1.FOt(1FI.A0C, 0);
        r1.commit();
    }

    public final boolean A01() {
        return ((FbSharedPreferences) this.A00.DRE()).BzP(1FI.A0C, 0) >= 6;
    }
}
