package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: X.Lsy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3432Lsy extends 1NX {
    public final int A00;
    public final C4796Mbn A01;
    public final Integer A02;
    public final 1Rt A03;
    public final 1S9 A04;
    public final 1S9 A05;
    public final 1S9 A06;
    public final Float A07;
    public final Float A08;

    public C3432Lsy(1Rt r1, 1S9 r2, 1S9 r3, 1S9 r4, C4796Mbn c4796Mbn, Float f, Float f2, Integer num, int i) {
        this.A00 = i;
        this.A02 = num;
        this.A04 = r2;
        this.A06 = r3;
        this.A05 = r4;
        this.A08 = f;
        this.A07 = f2;
        this.A03 = r1;
        this.A01 = c4796Mbn;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r22) throws 0Up {
        L96 l96;
        1Rt r6;
        1Rt r5;
        csz.A0q(r22, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r22);
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1A00);
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            l96 = L96.RECTANGLE;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            l96 = L96.CIRCLE;
        }
        int iA05 = AbstractC5346Mmq.A05(r22, MGY.A1Z);
        02y r9 = 02y.A00(MCQ.GlimmerMinOpacity, MCQ.GlimmerMaxOpacity);
        1S9 r0 = this.A04;
        long jA07 = r0 != null ? r0.A00 : AbstractC5346Mmq.A07(r22, MGT.A0H);
        Float f = this.A07;
        1S9 r1 = (f == null && this.A05 == null) ? Fv7.A0w(AbstractC5346Mmq.A02(r22, MGW.A0s)) : this.A05;
        r22.A09(546670399, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r22, new NLZ(ns1A00, r22, l96, interfaceC7005NbaA00, this, r9, iA05, jA07), new Object[]{ns1A00, interfaceC7005NbaA00, l96, Integer.valueOf(this.A00), Integer.valueOf(iA05), 1S9.A06(jA07), r9.first, r9.second});
            1S9 r2 = this.A06;
            if (r2 != null) {
                long j = r2.A00;
                r5 = 1Rt.A02;
                r6 = 2H1.A0E(r5, j);
            } else {
                r6 = 1Rt.A02;
                r5 = r6;
            }
            Float f2 = this.A08;
            1Rt r3 = f2 != null ? 2H1.A08(r5, f2.floatValue()) : r5;
            1Rt r4 = r1 != null ? 2H1.A09(r5, r1.A00) : r5;
            1Rt r7 = f != null ? 2H1.A03(r5, f.floatValue()) : r5;
            1Rt r8 = this.A03;
            if (r8 == null) {
                r8 = r5;
            }
            return new C3678Lwy(drawableA00, ImageView.ScaleType.CENTER_CROP, AbstractC1601L6u.A0V(AbstractC1601L6u.A0V(r8, r6, r3), r4, r7));
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
