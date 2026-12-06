package X;

import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lrw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3368Lrw extends 1NX {
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public C6403NEb A00;
    public N6L A01;
    public String A02;
    public Function0 A03;
    public Function1 A04;

    static {
        long jA0E = 2J6.A0E();
        A05 = jA0E;
        A07 = 2J6.A07();
        A08 = jA0E;
        A06 = 2J6.A0J();
    }

    public 1Jx render(2Gk r41) {
        csz.A0q(r41, 0);
        float fA02 = AbstractC5346Mmq.A02(r41, MGW.A1J);
        float fA03 = AbstractC5346Mmq.A02(r41, MGW.A1I);
        float fA00 = AbstractC5346Mmq.A00(r41, MGT.A0S);
        float fA04 = AbstractC5346Mmq.A02(r41, MGW.A1F);
        boolean zA0P = AbstractC5346Mmq.A0P(r41, MGU.A0j);
        boolean zA0P2 = AbstractC5346Mmq.A0P(r41, MGU.A0X);
        N6L n6l = this.A01;
        String str = n6l.A0K;
        boolean zA0p = 002.A0p(str.length());
        long jA03 = Fv3.A03(fA00);
        float fA01 = Fv3.A00(r41, jA03);
        r41.A09(-1117962542, 0);
        try {
            int[] iArr = (int[]) 2Gp.A00(r41, C6562NMk.A04(r41, 14), new Object[0]);
            r41.A07();
            r41.A09(-1117962541, 0);
            8f6 r23 = (8f6) 2Gp.A00(r41, new NMA(fA01, 11), new Object[0]);
            r41.A07();
            r41.A09(-1117962540, 0);
            2Vu r13 = Fv5.A0H(r41, C1655L8w.A01(2));
            r41.A09(-1117962539, 0);
            Unit unit = Unit.INSTANCE;
            Drawable drawableA00 = AbstractC5189MiZ.A00(r41, new C6568NMq(r41, this, 27), new Object[]{unit});
            r41.A09(-1117962538, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r41, C6562NMk.A04(r41, 15), new Object[]{unit});
            r41.A09(-1117962537, 0);
            Drawable drawableA02 = AbstractC5189MiZ.A02(r41, new C6568NMq(r41, this, 28), new Object[]{n6l});
            r41.A07();
            MGY mgy = zA0p ? MGY.A06 : MGY.A2d;
            PorterDuffColorFilter porterDuffColorFilterA0A = zA0p ? AbstractC5346Mmq.A0A(r41, MGY.A06) : null;
            r41.A09(-1117962536, 0);
            Drawable drawableA03 = AbstractC5189MiZ.A00(r41, new C6568NMq(r41, this, 26), new Object[]{n6l.A06});
            r41.A09(-1117962535, 0);
            V6Z v6z = (V6Z) 2Gp.A00(r41, C6565NMn.A00(r13, 48, zA0P), new Object[0]);
            r41.A07();
            int i = zA0p ? 3 : Integer.MAX_VALUE;
            r41.A09(-1117962534, 0);
            Float fValueOf = Float.valueOf(fA03);
            Float fValueOf2 = Float.valueOf(fA02);
            Boolean boolValueOf = Boolean.valueOf(zA0p);
            C6403NEb c6403NEb = this.A00;
            Fqo fqoA0U = AbstractC1602L6v.A0U(r41, new C6521NKv(this, fA03, fA02, zA0p), new Object[]{str, fValueOf, fValueOf2, boolValueOf, c6403NEb != null ? c6403NEb.A0V : null});
            String str2 = n6l.A0O;
            String str3 = n6l.A0D;
            if (str3 == null) {
                str3 = "";
            }
            String strA0g = AbstractC1604L6x.A0g(str2, str3);
            1Rt r2 = 20Y.A0d(AbstractC1603L6w.A0H(1Rt.A02, fA02, fA03), true);
            if (!zA0p) {
                r2 = 2QL.A0F(r2, 1S9.A06(jA03), AbstractC5346Mmq.A06(r41, MGY.A1N, null), 2J6.A0d(1));
            }
            return new C3322LrC(r2, null, new NM8(porterDuffColorFilterA0A, drawableA01, drawableA00, drawableA02, drawableA03, r23, fqoA0U, r41, r13, v6z, this, mgy, strA0g, iArr, fA02, fA03, fA04, fA00, i, zA0P, zA0P2, zA0p), jA03);
        } catch (Throwable th) {
            r41.A07();
            throw th;
        }
    }
}
