package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Lwz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3679Lwz extends 579 {
    public final 1Rt A00;
    public final L9P A01;
    public final L9M A02;

    public C3679Lwz(1Rt r1, L9P l9p, L9M l9m) {
        csz.A0n(l9m);
        csz.A0o(l9p);
        this.A02 = l9m;
        this.A01 = l9p;
        this.A00 = r1;
    }

    public 2L5 A08(2Ks r10) {
        csz.A0q(r10, 0);
        r10.A09(471774613, 0);
        try {
            2Vu r1 = C6567NMp.A03(r10, 36);
            Context context = ((2Gk) r10).A0D.A0B;
            long jA0B = r10.A0B();
            return new 2L5(this.A00, L9I.A01(context, this.A01, this.A02, (CharSequence) r1.getValue(), C1612L7f.A03(r1, 61), jA0B));
        } catch (Throwable th) {
            r10.A07();
            throw th;
        }
    }
}
