package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LsI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3390LsI extends 1NX {
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public static final long A09;
    public static final Integer A0A;
    public C6403NEb A00;
    public N6L A01;
    public String A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;

    static {
        long jA0E = 2J6.A0E();
        A08 = jA0E;
        A07 = jA0E;
        A06 = 2J6.A09();
        A09 = jA0E;
        A0A = 0Rv.A04;
    }

    public 1Jx render(2Gk r43) {
        csz.A0q(r43, 0);
        float fA02 = AbstractC5346Mmq.A02(r43, MGW.A1J);
        float fA03 = AbstractC5346Mmq.A02(r43, MGW.A1I);
        boolean zA0P = AbstractC5346Mmq.A0P(r43, MGU.A0j);
        r43.A09(622832919, 0);
        try {
            2Vu r21 = C6564NMm.A01(r43, 108);
            r43.A09(622832920, 0);
            Unit unit = Unit.INSTANCE;
            Drawable drawableA00 = AbstractC5189MiZ.A00(r43, new C6568NMq(r43, this, 4), new Object[]{unit});
            MO3 mo3A00 = AbstractC4549MUa.A00(MC9.REELS_PREVIEW);
            r43.A09(622832921, 0);
            N6L n6l = this.A01;
            Drawable drawableA02 = AbstractC5189MiZ.A02(r43, new C6568NMq(r43, this, 5), new Object[]{n6l});
            r43.A07();
            r43.A09(622832922, 0);
            String str = n6l.A0K;
            Float fValueOf = Float.valueOf(fA03);
            Float fValueOf2 = Float.valueOf(fA02);
            C6403NEb c6403NEb = this.A00;
            Fqo fqoA0U = AbstractC1602L6v.A0U(r43, new C6520NKu(this, mo3A00, fA03, fA02), new Object[]{mo3A00, str, fValueOf, fValueOf2, c6403NEb != null ? c6403NEb.A0V : null});
            r43.A09(622832923, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r43, C6563NMl.A03(r43, 145), new Object[]{unit});
            float fA00 = AbstractC5346Mmq.A00(r43, MGT.A0S);
            float fA04 = AbstractC5346Mmq.A02(r43, MGW.A0t);
            String str2 = n6l.A0O;
            String str3 = n6l.A0D;
            if (str3 == null) {
                str3 = "";
            }
            String strA0g = AbstractC1604L6x.A0g(str2, str3);
            float fA05 = AbstractC5346Mmq.A02(r43, MGW.A1H);
            r43.A09(622832924, 0);
            G2f g2f = (G2f) 2Gp.A00(r43, new C6552NMa(r43, fA00, 18), new Object[]{Float.valueOf(fA00)});
            20X r6 = Fv3.A0R(r43);
            1Rt r7 = Fv5.A0P(r6, 4.0f + fA02);
            long jA03 = Fv3.A03(fA03);
            1Rt r31 = 2H1.A09(r7, jA03);
            ArrayList arrayListA0z = 001.A0z();
            long jA04 = Fv3.A03(fA00);
            arrayListA0z.add(new C3322LrC(20Y.A0d(2QL.A0F(AbstractC5346Mmq.A0H(r43, 2H1.A09(Fv5.A0P(r6, fA02), jA03), MGY.A1d, null), 1S9.A06(jA04), AbstractC5346Mmq.A06(r43, MGY.A2S, null), Fv3.A03(fA05)), true), null, new C6551NLz(drawableA01, drawableA00, drawableA02, fqoA0U, r43, r21, g2f, this, mo3A00, strA0g, fA02, fA03, fA00, fA04, zA0P), jA04));
            return new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
