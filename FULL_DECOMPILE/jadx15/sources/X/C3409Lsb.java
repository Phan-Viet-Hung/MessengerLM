package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lsb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3409Lsb extends 1NX {
    public int A00;
    public int A01;
    public C6403NEb A02;
    public N6H A03;
    public String A04;
    public Function0 A05;
    public Function1 A06;
    public static final long A08 = 2J6.A07();
    public static final long A07 = 2J6.A0E();
    public static final Integer A09 = 0Rv.A03;

    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    public 1Jx render(2Gk r33) {
        java.util.Map mapA0N;
        int i;
        String strA0I;
        1G5 r4;
        1Rt r3;
        int i2;
        fum fumVar;
        csz.A0q(r33, 0);
        float fA02 = AbstractC5346Mmq.A02(r33, MGW.A1d);
        float fA03 = AbstractC5346Mmq.A02(r33, MGW.A1c);
        r33.A09(-1278390057, 0);
        try {
            Unit unit = Unit.INSTANCE;
            Drawable drawableA00 = AbstractC5189MiZ.A00(r33, new C6568NMq(r33, this, 6), new Object[]{unit});
            N6H n6h = this.A03;
            Uri uriA04 = 09E.A04(n6h.A06);
            C6403NEb c6403NEb = this.A02;
            if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
                mapA0N = 4NS.A0N();
            }
            Fqo fqoA03 = 8f3.A03(uriA04, 4NS.A0B(mapA0N, 39C.A04("meta_ai_max_width", Float.valueOf(fA02), 02y.A00("meta_ai_max_height", Float.valueOf(fA03)))));
            r33.A09(-1278390056, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r33, C6563NMl.A03(r33, 146), new Object[]{unit});
            r33.A09(-1278390055, 0);
            Drawable drawableA02 = AbstractC5189MiZ.A02(r33, new C6568NMq(r33, this, 8), new Object[]{n6h});
            r33.A07();
            r33.A09(-1278390054, 0);
            EnumC4084MBe enumC4084MBe = n6h.A00;
            Drawable drawableA03 = AbstractC5189MiZ.A00(r33, new C6568NMq(r33, this, 7), new Object[]{enumC4084MBe});
            float fA00 = AbstractC5346Mmq.A00(r33, MGT.A0W);
            float fA04 = AbstractC5346Mmq.A02(r33, MGW.A1b);
            float fA05 = AbstractC5346Mmq.A02(r33, enumC4084MBe != null ? MGW.A1e : MGW.A1f);
            float fA06 = enumC4084MBe != null ? 12.0f : AbstractC5346Mmq.A03(r33, MGX.A1i);
            boolean zA0P = AbstractC5346Mmq.A0P(r33, MGU.A0l);
            int iA0L = Dhi.A0L(enumC4084MBe);
            String str = null;
            if (iA0L == 0) {
                i = 2132029708;
            } else {
                if (iA0L != 1) {
                    if (iA0L != 2) {
                        strA0I = null;
                    } else {
                        i = 2132029710;
                    }
                    if (c6403NEb != null && c6403NEb.A1W && (i2 = this.A01) > 1 && (fumVar = c6403NEb.A0e) != null) {
                        str = (String) fumVar.invoke(Integer.valueOf(this.A00), Integer.valueOf(i2));
                    }
                    r4 = 7Br.A1D();
                    20X r7 = 1Rt.A02;
                    r3 = Fv7.A0a(C6615NOm.A01(C6615NOm.A00(AbstractC1603L6w.A0H(r7, fA02, fA03), r33, this, 109), r33, this, 110), n6h.A04);
                    r4.element = r3;
                    if (str != null) {
                        r4.element = 2Jv.A06(r3, str);
                    }
                    return new C3322LrC(r7, null, new C6550NLy(drawableA01, drawableA00, drawableA02, drawableA03, fqoA03, r33, this, strA0I, r4, fA00, fA06, fA04, fA05, zA0P), 2J6.A0d(2));
                }
                i = 2132029709;
            }
            strA0I = 2ZT.A0I(r33, i);
            if (c6403NEb != null) {
                str = (String) fumVar.invoke(Integer.valueOf(this.A00), Integer.valueOf(i2));
            }
            r4 = 7Br.A1D();
            20X r8 = 1Rt.A02;
            r3 = Fv7.A0a(C6615NOm.A01(C6615NOm.A00(AbstractC1603L6w.A0H(r8, fA02, fA03), r33, this, 109), r33, this, 110), n6h.A04);
            r4.element = r3;
            if (str != null) {
                r4.element = 2Jv.A06(r3, str);
            }
            return new C3322LrC(r8, null, new C6550NLy(drawableA01, drawableA00, drawableA02, drawableA03, fqoA03, r33, this, strA0I, r4, fA00, fA06, fA04, fA05, zA0P), 2J6.A0d(2));
        } catch (Throwable th) {
            r33.A07();
            throw th;
        }
    }
}
