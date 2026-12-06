package X;

import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LrA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3320LrA extends 1NX {
    public final String A00;
    public final Function1 A01;
    public final 7HS A02;
    public final /* synthetic */ C3137LoD A03;

    public C3320LrA(C3137LoD c3137LoD, 7HS r2, String str, Function1 function1) {
        csz.A0g(function1);
        this.A03 = c3137LoD;
        this.A02 = r2;
        this.A00 = str;
        this.A01 = function1;
    }

    public 1Jx render(2Gk r54) {
        csz.A0q(r54, 0);
        r54.A09(-1512035873, 0);
        try {
            long jA07 = AbstractC1604L6x.A07(r54, FwJ.A00(r54, 26), new Object[0]);
            C3137LoD c3137LoD = this.A03;
            2JS r40 = 2JS.A04;
            2JR r41 = 2JR.A03;
            20X r3 = 1Rt.A02;
            1Rt r10 = 2H1.A0V(20Y.A0d(AbstractC1604L6x.A0F(r54, 2H1.A02(r3), jA07), true), Fv5.A0l());
            boolean z = c3137LoD.A0A;
            1Rt r0 = 20Y.A0X(r10, new Fvp(this, 104), z);
            String str = this.A00;
            1Rt r35 = 2QL.A00((1Oi) null, AbstractC5346Mmq.A0H(r54, Fv7.A0a(r0, str), c3137LoD.A03, null));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r43 = 20Y.A0C(r3, z ? 1.0f : 0.3f);
            ArrayList arrayListA0z2 = 001.A0z();
            AbstractC1600L6t.A1L(AbstractC5346Mmq.A0E(r54, this.A02, AbstractC5346Mmq.A0N(r54, c3137LoD.A04, null)), ImageView.ScaleType.CENTER, Fv5.A0W(ANS.A0P(r3, 2J6.A08()), 2J6.A0J()), arrayListA0z2);
            arrayListA0z2.add(new C3489Ltt(null, null, ANS.A0P(r3, 2J6.A07()), 1QN.A07, null, 1RT.A03, MGY.A2d, c3137LoD.A05, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, r40, r41, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r40, r41, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r54.A07();
            throw th;
        }
    }
}
