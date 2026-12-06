package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lmy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3060Lmy extends 1NX {
    public 1Rt A00;
    public CharSequence A01;
    public String A02;
    public Function1 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Code duplicated, block: B:15:0x00ce  */
    public 1Jx render(2Gk r69) {
        boolean z;
        csz.A0q(r69, 0);
        int iA06 = AbstractC5346Mmq.A06(r69, MGY.A3l, null);
        r69.A09(1527375226, 0);
        try {
            L9P l9pA00 = AbstractC4943MeD.A00(r69);
            r69.A09(1527375227, 0);
            Unit unit = Unit.INSTANCE;
            2Vw.A00(r69, C6563NMl.A03(l9pA00, 9), new Object[]{unit});
            r69.A07();
            r69.A09(1527375228, 0);
            2nS.A00(r69, new NIF(l9pA00, null, 25), new Object[]{unit});
            r69.A07();
            long jA0J = 2J6.A0J();
            2JR r63 = 2JR.A05;
            2JS r61 = 2JS.A07;
            1Rt r7 = 20Y.A0d(20Y.A0G(Fv5.A0V(this.A00, 128), iA06), true);
            long jA0d = 2J6.A0d(28);
            1Rt r58 = Fv4.A0M(new G2i(r69.Fzs(jA0d), r69.Fzs(jA0d), 0, 0, false), r7);
            ArrayList arrayListA0z = 001.A0z();
            2JR r53 = 2JR.A03;
            2JS r51 = 2JS.A04;
            20X r12 = 1Rt.A02;
            1Rt r48 = 2H1.A02(r12);
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r69, 2132029508);
            String str = this.A02;
            if (str == null) {
                str = "";
            }
            boolean z2 = this.A06;
            T1F t1f = T1F.A03;
            MGW mgw = MGW.A2B;
            1S9 r1 = 4HX.A0R(Double.longBitsToDouble(jA0J) + Double.longBitsToDouble(2J6.A0G()));
            long jA0E = 2J6.A0E();
            1Rt r19 = Fv6.A0b(r12, r1, jA0E);
            MGY mgy = MGY.A3c;
            MGT mgt = MGT.A0r;
            MGW mgw2 = MGW.A2C;
            7HS r34 = 7HS.A1K;
            if (this.A05) {
                z = z2;
            }
            Integer num = 0Rv.A00;
            Integer num2 = 0Rv.A0C;
            C6570NMs c6570NMsA00 = C6570NMs.A00(l9pA00, this, 129);
            MGY mgy2 = MGY.A3Y;
            MGY mgy3 = MGY.A3Z;
            MGT mgt2 = MGT.A0m;
            MGX mgx = MGX.A2N;
            arrayListA0z2.add(new C3490Ltu(new C5468MqN(l9pA00, this, 5), r19, l9pA00, t1f, mgy, mgy, mgy, mgy, mgt, mgw, C6050Mzy.A0G, C6050Mzy.A0H, new C4036M9h(r34, mgy2, mgy3, mgt2, MGU.A1D, mgw2, mgw, mgx, mgx, num, num2, "Submit Prompt", c6570NMsA00, z), null, strA0I, str, null, C6570NMs.A00(l9pA00, this, 130), null, null, 8, z2));
            arrayListA0z.add(new 2IP(r48, (1S9) null, (1S9) null, r51, r51, r53, (5tT) null, (String) null, arrayListA0z2, false));
            CharSequence charSequence = this.A01;
            if (charSequence != null) {
                1Rt r2 = 2H1.A02(Fv5.A0U(r12, 1));
                Float fA0i = ANR.A0i();
                arrayListA0z.add(new 2JV(AbstractC5346Mmq.A0H(r69, 2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, (Float) null), MGY.A2i, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                MGV mgv = MGV.A0A;
                arrayListA0z.add(new C3489Ltt(null, null, 2QL.A0Q(AbstractC1603L6w.A0M(2H1.A02(r12), jA0J, jA0E), (1S9) null, (Float) null, fA0i, (Float) null), 1QN.A03, null, 1RT.A03, MGY.A2p, mgv, GqK.A00, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            return new 2IP(r58, (1S9) null, (1S9) null, r61, r61, r63, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r69.A07();
            throw th;
        }
    }
}
