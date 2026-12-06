package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LlL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2959LlL extends 1NX {
    public Drawable A00;
    public 1Rt A01;
    public 1Rt A02;
    public M4N A03;
    public Function1 A04;

    public 1Jx render(2Gk r69) {
        csz.A0q(r69, 0);
        M4N m4n = this.A03;
        Fqo fqoA04 = 8f3.A04(m4n.A02, (java.util.Map) null);
        20X r9 = this.A02;
        if (r9 == null) {
            r9 = 1Rt.A02;
        }
        2JS r55 = 2JS.A04;
        2JR r56 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        long jA07 = AbstractC5346Mmq.A07(r69, MGT.A0I);
        Drawable drawable = this.A00;
        long j = AbstractC5199Mjb.A00;
        2JR r44 = 2JR.A05;
        20X r3 = 1Rt.A02;
        1Rt r58 = 20Y.A02(drawable, AbstractC1603L6w.A0F(Fv5.A0Q(r3, 100.0f)));
        ArrayList arrayListA0z2 = 001.A0z();
        1Rt r8 = 2H1.A08(r3, 100.0f);
        long jA0M = 2J6.A0M();
        1Rt r39 = Fv6.A0h(r8, 1S9.A06(jA0M), 1S9.A06(2J6.A0K()), 2J6.A09());
        ArrayList arrayListA0z3 = 001.A0z();
        String str = m4n.A03;
        MGV mgv = MGV.A03;
        MGY mgy = MGY.A2f;
        long jA08 = 2J6.A07();
        C4035M9g c4035M9gA00 = C4035M9g.A00(jA08);
        1QN r18 = 1QN.A07;
        1RT r20 = 1RT.A03;
        arrayListA0z3.add(new C3489Ltt(null, null, r3, r18, null, r20, mgy, mgv, c4035M9gA00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        String strA0I = 2ZT.A0I(r69, 2132018700);
        arrayListA0z3.add(new C3489Ltt(null, null, ANS.A0P(r3, jA08), r18, null, r20, mgy, MGV.A05, C4035M9g.A00(jA08), strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r44, (5tT) null, (String) null, arrayListA0z3, false));
        2IP r38 = new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r44, (5tT) null, (String) null, arrayListA0z2, false);
        1Rt r0 = this.A01;
        C1618L7l c1618L7lA04 = C1618L7l.A04(this, 63);
        L82 l82A01 = L82.A01(101);
        arrayListA0z.add(new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, r38, r0, C6206N6k.A00, null, null, null, null, c1618L7lA04, null, null, l82A01, 150, jA07, true, false, false));
        return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r55, r56, (5tT) null, (String) null, arrayListA0z, false);
    }
}
