package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2693Lh3 extends 1NX {
    public 1Rt A00;
    public CharSequence A01;

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        NTV ntv = (NTV) AbstractC1601L6u.A0y(r5, AbstractC4597MVw.A01);
        r5.A09(355800769, 0);
        try {
            C6017MzR c6017MzR = (C6017MzR) L7G.A01(r5, ntv, new Object[]{ntv}, 100);
            r5.A07();
            L7G l7gA03 = L7G.A03(this, 99);
            csz.A0q(c6017MzR, 0);
            C2695Lh5 c2695Lh5 = new C2695Lh5();
            c2695Lh5.A00 = c6017MzR;
            c2695Lh5.A01 = l7gA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2695Lh5;
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
