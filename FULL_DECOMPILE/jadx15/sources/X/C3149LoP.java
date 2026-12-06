package X;

import android.graphics.drawable.ColorDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3149LoP extends 1NX {
    public 1Rt A00;
    public NSE A01;
    public C4840McX A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public 1Jx render(2Gk r26) {
        C3291Lqh c3291Lqh;
        boolean z = false;
        csz.A0q(r26, 0);
        r26.A09(59628033, 0);
        try {
            ColorDrawable colorDrawable = (ColorDrawable) 2Gp.A00(r26, C6558NMg.A02(r26, 121), new Object[0]);
            r26.A07();
            r26.A09(59628034, 0);
            long jA07 = AbstractC1604L6x.A07(r26, C6558NMg.A02(r26, 120), new Object[0]);
            1Rt r5 = this.A00;
            boolean z2 = this.A0B;
            1Rt r10 = r5.A00(z2 ? 20Y.A02(colorDrawable, 1Rt.A02) : null);
            ArrayList arrayListA0z = 001.A0z();
            20X r3 = 1Rt.A02;
            if (z2) {
                c3291Lqh = new C3291Lqh(Fv7.A0W(2QL.A06(r3)), C6219N6x.A00, false);
            } else {
                1Rt r8 = 2QL.A06(r3);
                long jA0E = 2J6.A0E();
                String str = null;
                1Rt r12 = 2QL.A0I(r8, 1S9.A06(jA0E), 1S9.A06(jA0E));
                ArrayList arrayListA0z2 = 001.A0z();
                if (this.A09 && this.A04 != null) {
                    String strA0I = 2ZT.A0I(r26, 2132029366);
                    arrayListA0z2.add(new C3572LvF(Fv5.A0W(r3, jA07), AbstractC1604L6x.A0J(r3, 2J6.A0A()), 7HS.A0j, MGY.A3e, MGY.A3d, strA0I, str, C6613NOk.A04(this, 152), 3744, z));
                }
                String strA0I2 = 2ZT.A0I(r26, 2132029405);
                arrayListA0z2.add(new C3572LvF(Fv5.A0W(r3, jA07), Fv5.A0W(r3, 2J6.A0A()), 7HS.A1x, MGY.A3e, MGY.A3d, strA0I2, "meta_ai_canvas_report_button", C6615NOm.A04(r26, this, 77), 1696, z));
                c3291Lqh = new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            arrayListA0z.add(c3291Lqh);
            return 7Bs.A0L(r10, arrayListA0z, false);
        } catch (Throwable th) {
            r26.A07();
            throw th;
        }
    }
}
