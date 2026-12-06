package X;

import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHD extends AbstractC3495Ltz {
    public C4439MPo A00;
    public NQO A01;
    public NQP A02;
    public C5210Mjm A03;
    public MWO A04;
    public LI7 A05;
    public Integer A06;

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r17, MM5 mm5) {
        boolean zA1U = 18m.A1U(r17, mm5);
        C4439MPo c4439MPo = this.A00;
        4MF r6 = c4439MPo.A04;
        4sq r7 = r6.A00;
        r17.A09(1780844670, zA1U ? 1 : 0);
        try {
            5vf r3 = 5vf.A0j;
            1PS r8 = r17.A0D;
            long jA09 = AbstractC5343Mmn.A09(4sq.A01(r8), r3, r17);
            r17.A07();
            r17.A09(1780844671, zA1U ? 1 : 0);
            long jA010 = AbstractC5343Mmn.A09(4sq.A01(r8), 5vf.A0i, r17);
            r17.A07();
            r17.A09(1780844672, zA1U ? 1 : 0);
            4MH r4 = 4MH.A0U;
            int iA05 = AbstractC5343Mmn.A05(r7, r4, r17);
            r17.A07();
            r17.A09(1780844673, zA1U ? 1 : 0);
            C1661L9c c1661L9cA0E = AbstractC5343Mmn.A0E(r7, 5LO.A04, r17);
            r17.A07();
            float fA08 = r6.A08(r4);
            if (this.A05.A02 == null) {
                return null;
            }
            C4697Ma5 c4697Ma5A02 = c4439MPo.A02();
            c4697Ma5A02.A02 = EnumC4090MBk.LEVEL_3;
            1k7 r1 = c4697Ma5A02.A03;
            if (r1 == null) {
                Context context = c4697Ma5A02.A06.A0B;
                csz.A0q(context, zA1U ? 1 : 0);
                r1 = new 1k7(context, (SparseIntArray) null);
            }
            c4697Ma5A02.A03 = new 1k7(1k7.A02(r1.A00), r1.A01);
            return AbstractC1600L6t.A0T(new NP4(c1661L9cA0E, c4697Ma5A02.A00(), this, fA08, iA05, jA09, jA010));
        } catch (Throwable th) {
            r17.A07();
            throw th;
        }
    }
}
