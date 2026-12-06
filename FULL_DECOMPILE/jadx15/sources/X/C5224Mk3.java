package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Mk3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5224Mk3 {
    public final int A00;
    public final int A01;
    public final 1js A02;

    public C5224Mk3(1js r2) {
        csz.A0q(r2, 0);
        this.A02 = r2;
        this.A01 = 0;
        this.A00 = 0;
    }

    public static void A00(C5174MiE c5174MiE, int i) {
        c5174MiE.A06 = new C5224Mk3(i, i);
    }

    public final int A01(Context context) {
        csz.A0n(context);
        1js r0 = this.A02;
        return r0 == null ? 1k7.A00(context, this.A01, this.A00) : Fv3.A01(context, r0);
    }

    public C5224Mk3(int i, int i2) {
        this.A02 = null;
        this.A01 = i;
        this.A00 = i2;
    }
}
