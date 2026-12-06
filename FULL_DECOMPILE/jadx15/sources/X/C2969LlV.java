package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LlV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2969LlV extends 1NX {
    public InterfaceC6707NSb A00;
    public C4733Mal A01;
    public Function0 A02;
    public Function1 A03;
    public C4855Mcm A04;

    public 1Jx render(2Gk r54) {
        2QA c3490Ltu;
        csz.A0q(r54, 0);
        r54.A09(-1492481455, 0);
        try {
            L9P l9pA00 = AbstractC4943MeD.A00(r54);
            r54.A09(-1492481454, 0);
            r54.A09(346717583, 0);
            try {
                Drawable drawableA01 = AbstractC5189MiZ.A01(r54, C6563NMl.A03(r54, 26), new Object[]{7HS.A1h});
                r54.A07();
                r54.A07();
                r54.A09(-1492481453, 0);
                2Vu r12 = Fv5.A0H(r54, C6563NMl.A03(l9pA00, 25));
                r54.A09(-1492481452, 0);
                C4855Mcm c4855Mcm = this.A04;
                2Vw.A00(r54, C6563NMl.A03(this, 24), new Object[]{c4855Mcm, false});
                20X r4 = Fv3.A0R(r54);
                Float fA0d = 7Bs.A0d();
                1Rt r43 = 2QL.A0Q(r4, (1S9) null, fA0d, (Float) null, (Float) null);
                ArrayList arrayListA0z = 001.A0z();
                if (c4855Mcm != null) {
                    arrayListA0z.add(AbstractC5327MmX.A06(r54, 20Y.A0d(2QL.A0Q(2H1.A02(r4), (1S9) null, fA0d, (Float) null, (Float) null), true), C6612NOj.A03(this, 26), ANS.A07(), 2J6.A0b(28.0f), true, true, false, true));
                }
                if (this.A01 == null) {
                    c3490Ltu = AbstractC1600L6t.A0P();
                } else {
                    Object objA0L = r54.A0D.A0L(NS1.class);
                    if (objA0L == null) {
                        throw 001.A0P();
                    }
                    long jA03 = Fv3.A03(C5205Mjh.A00((NS1) objA0L).FuR(MGW.A2I));
                    C6570NMs c6570NMsA00 = C6570NMs.A00(l9pA00, this, 133);
                    String strA0I = 2ZT.A0I(r54, 2132029235);
                    T1F t1f = T1F.A06;
                    C5466MqL c5466MqL = new C5466MqL(c6570NMsA00, 6);
                    boolean zA1X = 4HX.A1X(r12);
                    C6570NMs c6570NMsA01 = C6570NMs.A00(l9pA00, c6570NMsA00, 131);
                    MGW mgw = MGW.A08;
                    MGX mgx = MGX.A09;
                    7HS r29 = 7HS.A1r;
                    MGY mgy = MGY.A2U;
                    MGY mgy2 = MGY.A3c;
                    MGT mgt = MGT.A0Y;
                    String strA0I2 = 2ZT.A0I(r54, 2132029235);
                    C4036M9h c4036M9h = new C4036M9h(r29, mgy2, mgy, mgt, MGU.A1D, mgw, mgw, mgx, mgx, 0Rv.A00, 0Rv.A01, strA0I2, c6570NMsA01, zA1X);
                    C5031Mfi c5031Mfi = new C5031Mfi(drawableA01, C6563NMl.A03(l9pA00, 23), true);
                    MGT mgt2 = MGT.A0q;
                    MGW mgw2 = MGW.A2J;
                    MGY mgy3 = MGY.A3J;
                    c3490Ltu = new C3490Ltu(c5466MqL, 2H1.A0V(2H1.A0G(2H1.A09(r4, jA03), Fv5.A0l()), Fv5.A0t()), l9pA00, t1f, MGY.A07, mgy3, mgy3, mgy3, mgt2, mgw2, C6050Mzy.A0G, C6050Mzy.A0H, c4036M9h, c5031Mfi, strA0I, "", null, C6570NMs.A00(l9pA00, r12, 132), null, null, 1, true);
                }
                arrayListA0z.add(c3490Ltu);
                return new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r54.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r54.A07();
            throw th2;
        }
    }
}
