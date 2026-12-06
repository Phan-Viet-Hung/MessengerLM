package X;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHT extends AbstractC3495Ltz {
    public final int A00;
    public final L78 A01;
    public final EnumC4112MCh A02;
    public final Integer A03;
    public final boolean A04;

    public LHT(L78 l78, EnumC4112MCh enumC4112MCh, Integer num, int i, boolean z) {
        super("FDSDivider");
        this.A02 = enumC4112MCh;
        this.A03 = num;
        this.A00 = i;
        this.A04 = z;
        this.A01 = l78;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0070 A[PHI: r0 r1
      0x0070: PHI (r0v14 X.L78) = (r0v13 X.L78), (r0v17 X.L78) binds: [B:19:0x00a7, B:12:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r1v4 X.1Rt) = (r1v2 X.1Rt), (r1v5 X.1Rt) binds: [B:19:0x00a7, B:12:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r25, MM5 mm5) {
        1Rt r1;
        L78 l78;
        boolean zA1U = 18m.A1U(r25, mm5);
        float fA00 = AbstractC1600L6t.A00(this.A00, 0.5f);
        Float fValueOf = Float.valueOf(0.0f);
        long jA03 = Fv3.A03(Math.max(0.0f, fA00));
        r25.A09(-266694589, zA1U ? 1 : 0);
        try {
            69D r0 = 69D.A0e;
            1Rt r3 = null;
            1PS r4 = r25.A0D;
            long jA0B = AbstractC5343Mmn.A0B(r0, r4, r25);
            r25.A09(-266694588, zA1U ? 1 : 0);
            int iA04 = AbstractC5343Mmn.A04(this.A02.backgroundColor, r4, r25);
            if (!this.A04) {
                jA0B = ANS.A07();
            }
            Integer num = this.A03;
            Integer num2 = 0Rv.A00;
            1Rt r2 = 2QL.A0Q(1Rt.A02, (1S9) null, Float.valueOf(1.0f), fValueOf, (Float) null);
            if (num == num2) {
                1Rt r5 = AbstractC1603L6w.A0M(r2, jA0B, jA03);
                long jA0c = 2J6.A0c(0.5f);
                r1 = 20Y.A0G(2H1.A0A(2H1.A09(r5, jA0c), jA0c), iA04);
                l78 = this.A01;
                if (l78 != null) {
                    r3 = l78.A01;
                }
            } else {
                1Rt r6 = AbstractC1603L6w.A0M(r2, jA03, jA0B);
                long jA0c2 = 2J6.A0c(0.5f);
                r1 = 20Y.A0G(2H1.A0B(2H1.A0E(r6, jA0c2), jA0c2), iA04);
                l78 = this.A01;
                if (l78 != null) {
                    r3 = l78.A01;
                }
            }
            1Rt r13 = r1.A00(r3);
            ArrayList arrayListA0z = 001.A0z();
            return num == num2 ? new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, zA1U) : new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, zA1U);
        } catch (Throwable th) {
            r25.A07();
            throw th;
        }
    }

    public LHT() {
        this(null, EnumC4112MCh.A02, 0Rv.A00, 1, false);
    }
}
