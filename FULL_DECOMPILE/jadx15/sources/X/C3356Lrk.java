package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lrk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3356Lrk extends 1NX {
    public MQL A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public static final Gad A03(65P r10, 1wq r11, 7HS r12, Integer num, String str, Function0 function0) {
        return new Gad(Fv4.A0S(1Rt.A02, 2J6.A0C()), r12, num, Integer.valueOf(AbstractC5346Mmq.A06(r10, num != null ? MGY.A1R : MGY.A2b, null)), str, C6615NOm.A04(r11, function0, 159), 50, 1, true);
    }

    public 1Jx render(2Gk r28) {
        7HS r20;
        String strA0I;
        7HS r21;
        String strA0I2;
        csz.A0q(r28, 0);
        r28.A09(-1278889274, 0);
        try {
            Unit unit = Unit.INSTANCE;
            1wq r19 = (1wq) 2Gp.A00(r28, NMD.A00(r28, 18), new Object[]{unit});
            r28.A07();
            r28.A09(-1278889273, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r28, C6568NMq.A01(r28, this, 86), new Object[]{unit});
            20X r5 = 1Rt.A02;
            1Rt r4 = Fv5.A0U(20Y.A02(drawableA00, r5), 68);
            1Rt r7 = 2QL.A06(r5);
            long jA07 = ANS.A07();
            1Rt r17 = 2H1.A0W(AbstractC5346Mmq.A0H(r28, 2QL.A0K(r7, 1S9.A06(jA07), (1S9) null, 1S9.A06(jA07)), MGY.A1R, null), Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            2JR r11 = 2JR.A08;
            2JS r10 = 2JS.A04;
            1Rt r6 = 2H1.A0W(r4, Fv5.A0l());
            1Rz r2 = Fv3.A0a();
            if (this.A03) {
                r2.A00(A03(r28, r19, 7HS.A1y, null, 2ZT.A0I(r28, 2132029956), NMD.A00(this, 13)));
            }
            if (this.A01) {
                r2.A00(A03(r28, r19, 7HS.A2D, null, 2ZT.A0I(r28, 2132029893), NMD.A00(this, 14)));
            }
            if (this.A02) {
                r20 = 7HS.A09;
                strA0I = 2ZT.A0I(r28, 2132029959);
            } else {
                r20 = 7HS.A0A;
                strA0I = 2ZT.A0I(r28, 2132029917);
            }
            r2.A00(A03(r28, r19, r20, null, strA0I, NMD.A00(this, 15)));
            if (this.A04) {
                r21 = 7HS.A29;
                strA0I2 = 2ZT.A0I(r28, 2132029958);
            } else {
                r21 = 7HS.A26;
                strA0I2 = 2ZT.A0I(r28, 2132029916);
            }
            r2.A00(A03(r28, r19, r21, null, strA0I2, NMD.A00(this, 16)));
            arrayListA0z.add(new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, r11, (5tT) null, (String) null, Fv3.A10(A03(r28, r19, 7HS.A15, AbstractC5346Mmq.A0N(r28, MGY.A1O, null), 2ZT.A0I(r28, 2132029949), NMD.A00(this, 17)), r2), false));
            return new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
