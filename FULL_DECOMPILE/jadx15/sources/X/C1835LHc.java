package X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fds.text.FDSText;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LHc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1835LHc extends AbstractC3495Ltz {
    public final int A00;
    public final MDV A01;
    public final float A02;
    public final int A03;
    public final C1836LHj A04;
    public final C4352MLz A05;
    public final EnumC4115MCk A06;
    public final ME7 A07;
    public final String A08;
    public final boolean A09;

    public C1835LHc(C1836LHj c1836LHj, MDV mdv, C4352MLz c4352MLz, EnumC4115MCk enumC4115MCk, ME7 me7, String str, float f, int i, int i2, boolean z) {
        super("FDSSteppedProgressBar");
        this.A06 = enumC4115MCk;
        this.A07 = me7;
        this.A00 = i;
        this.A02 = f;
        this.A03 = i2;
        this.A05 = c4352MLz;
        this.A09 = z;
        this.A08 = str;
        this.A01 = mdv;
        this.A04 = c1836LHj;
    }

    private final C3667Lwn A03(4MF r15, 1PS r16, 1Rt r17) {
        long jA0d;
        69D r1;
        ME7 me7 = this.A07;
        int iA01 = Fv5.A01(me7.backgroundColor, r16);
        int iA02 = Fv5.A01(me7.foregroundColor, r16);
        int i = this.A00;
        if (i >= 20) {
            if (i < 40) {
                r1 = 69D.A0a;
            } else {
                jA0d = 2J6.A0d(1);
            }
            long jA0F = AbstractC1602L6v.A0F(r15, 4MH.A0i);
            float fA02 = 1Zw.A02(this.A02);
            int iA04 = 1Zw.A04(this.A03, 0, i);
            C4352MLz c4352MLz = this.A05;
            long jA03 = Fv3.A03(r15.A03(this.A06.stepHeight));
            C3667Lwn c3667Lwn = new C3667Lwn();
            c3667Lwn.A01 = iA01;
            c3667Lwn.A02 = iA02;
            c3667Lwn.A07 = jA0d;
            c3667Lwn.A05 = jA0F;
            c3667Lwn.A06 = jA03;
            c3667Lwn.A04 = i;
            c3667Lwn.A00 = fA02;
            c3667Lwn.A03 = iA04;
            c3667Lwn.A08 = c4352MLz;
            c3667Lwn.A09 = r17;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3667Lwn;
        }
        r1 = 69D.A0Y;
        jA0d = AbstractC1602L6v.A0G(4MF.A01(r16), r1);
        long jA0F2 = AbstractC1602L6v.A0F(r15, 4MH.A0i);
        float fA03 = 1Zw.A02(this.A02);
        int iA05 = 1Zw.A04(this.A03, 0, i);
        C4352MLz c4352MLz2 = this.A05;
        long jA04 = Fv3.A03(r15.A03(this.A06.stepHeight));
        C3667Lwn c3667Lwn2 = new C3667Lwn();
        c3667Lwn2.A01 = iA01;
        c3667Lwn2.A02 = iA02;
        c3667Lwn2.A07 = jA0d;
        c3667Lwn2.A05 = jA0F2;
        c3667Lwn2.A06 = jA04;
        c3667Lwn2.A04 = i;
        c3667Lwn2.A00 = fA03;
        c3667Lwn2.A03 = iA05;
        c3667Lwn2.A08 = c4352MLz2;
        c3667Lwn2.A09 = r17;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3667Lwn2;
    }

    private final FDSText A04(1PS r18, 65P r19) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(2ZT.A0I(r19, 2132023782), Integer.valueOf(this.A03), Integer.valueOf(this.A00));
        csz.A0a(strLocaleSafe);
        5Hc r13 = 5Hc.A0R;
        ME7 me7 = this.A07;
        1js r11 = me7.labelColor;
        MBF mbf = me7.parentContentType;
        long jA0G = AbstractC1602L6v.A0G(4MF.A01(r18), 69D.A19);
        long jA07 = jA0G;
        long jA08 = jA0G;
        L79 l79 = L78.A00;
        MDV mdv = this.A01;
        AbstractC1610L7d abstractC1610L7dA0L = l79.A0L(mdv.alignment);
        long jA09 = (mdv == MDV.A04 || mdv == MDV.A07 || mdv == MDV.A02) ? jA0G : ANS.A07();
        if (mdv != MDV.A06 && mdv != MDV.A08 && mdv != MDV.A03) {
            jA0G = ANS.A07();
        }
        if (mdv != MDV.A02 && mdv != MDV.A03) {
            jA07 = ANS.A07();
        }
        if (mdv != MDV.A07 && mdv != MDV.A08) {
            jA08 = ANS.A07();
        }
        AbstractC1610L7d abstractC1610L7dA0C = AbstractC1610L7d.A0C(abstractC1610L7dA0L, 1S9.A06(jA09), 1S9.A06(jA07), 1S9.A06(jA0G), 1S9.A06(jA08));
        20X r2 = 1Rt.A02;
        return new FDSText(r11, L78.A03((L78) abstractC1610L7dA0C.A0F(null, 20Y.A0f(r2, false)).A0F(null, 2Jv.A05(r2, 2qs.A04)), null, ANR.A0i()), r13, mbf, null, strLocaleSafe);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d A[PHI: r0 r1
      0x001d: PHI (r0v11 X.LHj) = (r0v9 X.LHj), (r0v13 X.LHj) binds: [B:10:0x0052, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r1v7 X.1Rt) = (r1v5 X.1Rt), (r1v9 X.1Rt) binds: [B:10:0x0052, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    private final 1Rt A05(4MF r6, 1PS r7) {
        1Rt r1;
        C1836LHj c1836LHj;
        boolean z = this.A09;
        1Rt r3 = null;
        Float fA0i = ANR.A0i();
        Float fA0d = 7Bs.A0d();
        20X r0 = 1Rt.A02;
        if (z) {
            r1 = 2Jv.A07(2QL.A0Q(r0, (1S9) null, fA0d, fA0i, (Float) null), this.A08);
            c1836LHj = this.A04;
            if (c1836LHj != null) {
                r3 = c1836LHj.A01;
            }
        } else {
            r1 = 2Jv.A07(AbstractC1601L6u.A0T(Fv6.A0L(2QL.A0Q(r0, (1S9) null, fA0d, fA0i, (Float) null), AbstractC1602L6v.A0G(4MF.A01(r7), 69D.A10)), r6.A03(this.A06.stepHeight) + r6.A04(69D.A17)), this.A08);
            c1836LHj = this.A04;
            if (c1836LHj != null) {
                r3 = c1836LHj.A01;
            }
        }
        return r1.A00(r3);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r20, MM5 mm5) {
        ?? A1Q = 18m.A1Q(r20, mm5);
        4MF r6 = mm5.A00();
        if (this.A00 < A1Q) {
            return null;
        }
        MDV mdv = this.A01;
        if (mdv == MDV.A05 && this.A09) {
            return A03(r6, r20.A0D, 2Jv.A07(1Rt.A02, this.A08));
        }
        MDV mdv2 = MDV.A06;
        if (mdv == mdv2 || mdv == MDV.A04) {
            1PS r5 = r20.A0D;
            1Rt r8 = A05(r6, r5);
            2JS r13 = 2JS.A04;
            1Rz r1 = Fv3.A0a();
            if (mdv == mdv2) {
                r1.A00(A04(r5, r20));
            }
            r1.A00(A03(r6, r5, null));
            if (mdv == MDV.A04) {
                r1.A00(A04(r5, r20));
            }
            return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, r1.A00, false);
        }
        1PS r7 = r20.A0D;
        1Rt r9 = A05(r6, r7);
        1Rz r2 = Fv3.A0a();
        if (mdv == MDV.A07 || mdv == MDV.A08) {
            r2.A00(A04(r7, r20));
        }
        r2.A00(A03(r6, r7, null));
        if (mdv == MDV.A02 || mdv == MDV.A03) {
            r2.A00(A04(r7, r20));
        }
        return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r2.A00, false);
    }
}
