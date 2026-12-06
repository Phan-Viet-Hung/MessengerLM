package X;

import android.graphics.drawable.ShapeDrawable;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.LsQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3398LsQ extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public FvK A03;
    public 5Hh A04;
    public Hnp A05;
    public ImmutableList A06;

    public static final int A03(1PW r3, int i) {
        csz.A0n(r3);
        return 2J6.A00(r3, Fv6.A03()) + 2J6.A00(r3, 2J6.A0c(44.0f)) + 2J6.A00(r3, Double.doubleToRawLongBits(8.0d)) + i;
    }

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        int iFZA = this.A03.FZA(0Rv.A0u);
        boolean zA1Y = 18k.A1Y(1B2.A06(), 72340293082158864L);
        int iA02 = zA1Y ? Fv5.A02(r14, 2.0d) : 0;
        int iA03 = Fv5.A02(r14, 16.0d) - iA02;
        int iA04 = Fv5.A02(r14, 8.0d);
        int i = this.A02;
        int i2 = (iA04 + i) - iA02;
        long jA0c = 2J6.A0c(44.0f);
        int iA05 = A03(r14.A0D.A0E, i);
        float fA04 = AbstractC1601L6u.A04(r14, 60.0f);
        r14.A09(207651795, 0);
        try {
            return new 2IM(20Y.A0c(4HX.A0L(Fv3.A0T(), iA05), false), (2JS) null, (2JR) null, new C6581NNe((ShapeDrawable) 2Gp.A00(r14, new C6552NMa(this, fA04, 10), new Object[]{Integer.valueOf(this.A01), Float.valueOf(fA04)}), this, iA05, iA03, i2, iFZA, jA0c, zA1Y));
        } finally {
            r14.A07();
        }
    }
}
