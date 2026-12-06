package X;

import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHY extends AbstractC3495Ltz {
    public final MCX A00;
    public final C1836LHj A01;
    public final Integer A02;
    public final String A03;
    public final Function1 A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHY(MCX mcx, C1836LHj c1836LHj, Integer num, String str, Function1 function1, boolean z) {
        super("FDSActionTextButton");
        csz.A0n(str);
        this.A03 = str;
        this.A00 = mcx;
        this.A04 = function1;
        this.A05 = z;
        this.A02 = num;
        this.A01 = c1836LHj;
    }

    public static long A03(LHY lhy, 2Gk r2, 2J8 r3, long j) {
        return r2.Fzs(lhy.A04(r3)) - r2.Fzs(j);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020 A[PHI: r1
      0x0020: PHI (r1v1 X.2J8) = (r1v0 X.2J8), (r1v2 X.2J8) binds: [B:13:0x001e, B:24:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0042, code lost:
    
        if (r2.get(r4) != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long A04(X.2J8 r4) {
        /*
            r3 = this;
            X.LHj r0 = r3.A01
            if (r0 == 0) goto L49
            X.L7A r0 = r0.A00
            java.util.Map r2 = r0.A06
            if (r2 == 0) goto L49
            java.lang.Object r0 = r2.get(r4)
            if (r0 != 0) goto L44
            X.2J8 r0 = X.2J8.A09
            if (r4 == r0) goto L18
            X.2J8 r0 = X.2J8.A03
            if (r4 != r0) goto L2b
        L18:
            X.2J8 r1 = X.2J8.A0A
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto L2b
        L20:
            java.lang.Object r0 = r2.get(r1)
        L24:
            X.1S9 r0 = (X.1S9) r0
            if (r0 == 0) goto L49
            long r0 = r0.A00
            return r0
        L2b:
            X.2J8 r0 = X.2J8.A08
            if (r4 == r0) goto L33
            X.2J8 r0 = X.2J8.A04
            if (r4 != r0) goto L3c
        L33:
            X.2J8 r1 = X.2J8.A05
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto L3c
            goto L20
        L3c:
            X.2J8 r4 = X.2J8.A02
            java.lang.Object r0 = r2.get(r4)
            if (r0 == 0) goto L49
        L44:
            java.lang.Object r0 = r2.get(r4)
            goto L24
        L49:
            long r0 = X.ANS.A07()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.LHY.A04(X.2J8):long");
    }

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r38, MM5 mm5) {
        boolean zA1Q = 18m.A1Q(r38, mm5);
        1Rt r2 = 2QL.A0Q(1Rt.A02, (1S9) null, ANR.A0i(), (Float) null, (Float) null);
        long jA09 = 2J6.A09();
        long jA0M = 2J6.A0M();
        1Rt r0 = 20Y.A0P(2H1.A0v(Fv8.A0W(r2, jA0M, jA09), 1S9.A06(A03(this, r38, 2J8.A08, jA0M) | 9221401712017801216L), 1S9.A06(A03(this, r38, 2J8.A09, jA09) | 9221401712017801216L), 1S9.A06(A03(this, r38, 2J8.A04, jA0M) | 9221401712017801216L), 1S9.A06(A03(this, r38, 2J8.A03, jA09) | 9221401712017801216L)), 1S9.A06(jA09), 1S9.A06(2J6.A07()));
        boolean z = this.A05;
        1Rt r1 = 20Y.A0e(r0, z);
        C1836LHj c1836LHj = this.A01;
        1Rt r23 = r1.A00(c1836LHj != null ? c1836LHj.A01 : null);
        2JS r28 = 2JS.A04;
        2JR r29 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A03;
        arrayListA0z.add(new FDSText(z ? 1js.A0E : 1js.A0i, null, this.A00.textStyle, null, new C2496Ld7(null, null, 2Qs.A03, null, null, null, 1 - this.A02.intValue() != 0 ? 1 : 2, 516030, 0L, zA1Q, false), str));
        return C5208Mjk.A00(new C5087Mgl(str, new C6604NOb(this)), new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, r29, (5tT) null, (String) null, arrayListA0z, false), r38, 2J6.A08());
    }
}
