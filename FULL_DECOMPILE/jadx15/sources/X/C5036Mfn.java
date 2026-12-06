package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Mfn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5036Mfn {
    public final 19I A00;
    public final 19I A01;
    public final 19I A02;
    public final 0Jy A03;
    public final 8vQ A04;

    public C5036Mfn(1PS r2) {
        csz.A0n(r2);
        this.A01 = 19H.A00(99193);
        this.A02 = 19H.A00(229458);
        this.A00 = 19H.A00(164757);
        this.A04 = 8vQ.A00;
        if (r2.A0B == null) {
            throw 001.A0Q("Android Context is required!");
        }
        this.A03 = 19H.A00(98844);
    }

    public C5036Mfn(Context context) {
        this.A01 = 19H.A00(99193);
        this.A02 = 19H.A00(229458);
        this.A00 = 19H.A00(164757);
        this.A04 = 8vQ.A00;
        if (context != null) {
            this.A03 = 19H.A00(98844);
            return;
        }
        throw 001.A0P();
    }
}
