package X;

import com.facebook.fds.text.FDSText;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LiO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2776LiO extends 1NX {
    public C4674MYw A00;
    public MBK A01;
    public boolean A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d0 A[PHI: r12
      0x01d0: PHI (r12v2 float) = (r12v1 float), (r12v19 float) binds: [B:77:0x01a4, B:79:0x01a8] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r57) throws 0Up {
        boolean z;
        1Jx lhq;
        Integer num;
        int i;
        C2410LbX c2410LbX;
        1Rt r12;
        1Rt r16;
        ady adyVar;
        float f;
        5Hc r44;
        1js r42;
        EnumC4092MBm enumC4092MBm;
        1js r51;
        1js r13;
        csz.A0q(r57, 0);
        r57.A09(-547072209, 0);
        try {
            MBK mbk = this.A01;
            1PS r6 = r57.A0D;
            4MF r4 = 4MF.A01(r6);
            r57.A09(-762521146, 0);
            try {
                int iA02 = AbstractC5343Mmn.A02(1js.A1b, 4sq.A01(r6), r57);
                r57.A07();
                r57.A09(-762521145, 0);
                int iA03 = AbstractC5343Mmn.A02(1js.A1T, 4sq.A01(r6), r57);
                r57.A07();
                r57.A09(-762521144, 0);
                int iA04 = AbstractC5343Mmn.A02(1js.A2N, 4sq.A01(r6), r57);
                r57.A07();
                int iA07 = 7Br.A07(mbk, 0);
                if (iA07 == 0) {
                    iA03 = iA02;
                } else if (iA07 != 1) {
                    if (iA07 != 2) {
                        throw 18k.A1A();
                    }
                    iA03 = 1xk.A05(iA02, 1xk.A06(iA04, 255));
                }
                r57.A09(-762521143, 0);
                int iA05 = AbstractC5343Mmn.A02((iA07 == 0 || iA07 != 1) ? 1js.A1y : 1js.A20, 4sq.A01(r6), r57);
                r57.A07();
                if (iA07 != 0 && iA07 != 1) {
                    iA05 = 1xk.A05(iA05, 1xk.A06(iA04, 255));
                }
                r57.A09(-762521142, 0);
                int iA06 = AbstractC5343Mmn.A06(4MH.A0C, r6, r57);
                r57.A07();
                float fA03 = r4.A03(5vf.A0P);
                float fA04 = r4.A04(69D.A0T);
                float fA05 = r4.A04(69D.A0S);
                r57.A09(-762521141, 0);
                C4333MLe c4333MLe = (C4333MLe) 2Gp.A00(r57, new NLO(mbk, fA03, fA04, fA05, iA03, iA05, iA06), new Object[]{mbk, Integer.valueOf(iA03), Integer.valueOf(iA05), Integer.valueOf(iA06), Float.valueOf(fA03), Float.valueOf(fA04), Float.valueOf(fA05)});
                r57.A07();
                r57.A07();
                if (this.A02) {
                    z = this.A00.A01 == 0Rv.A00;
                }
                C4674MYw c4674MYw = this.A00;
                InterfaceC6668NQn interfaceC6668NQn = c4674MYw.A00;
                if (interfaceC6668NQn instanceof C5835MwJ) {
                    ady adyVar2 = ((C5835MwJ) interfaceC6668NQn).A00;
                    csz.A0q(adyVar2, 0);
                    EnumC4250MHz enumC4250MHz = z ? EnumC4250MHz.FILLED : EnumC4250MHz.OUTLINE;
                    EnumC4248MHx enumC4248MHx = iA07 != 0 ? EnumC4248MHx.SIZE_20 : EnumC4248MHx.SIZE_16;
                    MBK mbk2 = MBK.ON_MEDIA;
                    if (z) {
                        r13 = mbk == mbk2 ? 1js.A1W : 1js.A1c;
                    } else {
                        r13 = mbk == mbk2 ? 1js.A1g : 1js.A22;
                    }
                    lhq = new C1834LHb(adyVar2, enumC4248MHx, enumC4250MHz, r13, null, false);
                } else if (interfaceC6668NQn instanceof C5834MwI) {
                    NQN nqn = ((C5834MwI) interfaceC6668NQn).A00;
                    csz.A0q(nqn, 0);
                    lhq = new LHQ(nqn, iA07 != 0 ? 0Rv.A01 : 0Rv.A00);
                } else if (interfaceC6668NQn instanceof C5833MwH) {
                    lhq = ((C5833MwH) interfaceC6668NQn).A00;
                } else {
                    if (interfaceC6668NQn != null) {
                        throw 18k.A1A();
                    }
                    lhq = null;
                }
                if (z) {
                    num = c4674MYw.A03;
                    i = c4333MLe.A04;
                } else {
                    num = c4674MYw.A02;
                    i = c4333MLe.A05;
                }
                r57.A09(-547072208, 0);
                Integer numValueOf = Integer.valueOf(i);
                int i2 = c4333MLe.A03;
                9A6 r15 = AbstractC1602L6v.A0g(r57, L7X.A00(c4333MLe, i, 21), new Object[]{numValueOf, Integer.valueOf(i2)});
                MBK mbk3 = c4333MLe.A06;
                boolean zA1T = 001.A1T(lhq);
                float f2 = c4333MLe.A02;
                float f3 = c4333MLe.A01;
                csz.A0q(mbk3, 0);
                MBK mbk4 = MBK.DEFAULT;
                if (mbk3 != mbk4) {
                    f3 = 6.0f;
                    if (zA1T) {
                        f2 = 10.0f;
                        c2410LbX = new C2410LbX();
                        c2410LbX.A02 = 8.0f;
                    } else {
                        c2410LbX = new C2410LbX();
                        c2410LbX.A02 = f2;
                    }
                } else {
                    c2410LbX = new C2410LbX();
                    c2410LbX.A02 = f2;
                }
                c2410LbX.A00 = f2;
                c2410LbX.A01 = f3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                long jA03 = Fv3.A03(f3);
                boolean zA1O = 18m.A1O(mbk3, mbk4);
                Function0 function0 = c4674MYw.A08;
                if (function0 != null) {
                    r16 = 1Rt.A02;
                    r57.A09(-547072207, 0);
                    r12 = 2QR.A04(r16, Fv4.A0r(r57, C6611NOi.A03(function0, 45)));
                } else {
                    r12 = 1Rt.A02;
                    r16 = r12;
                }
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    adyVar = iIntValue != 1 ? ady.ALo : ady.A5t;
                } else {
                    adyVar = null;
                }
                2JS r40 = 2JS.A04;
                Float fA0i = ANR.A0i();
                1Rt r14 = 2H1.A0D(2QL.A0Q(r12, (1S9) null, fA0i, fA0i, (Float) null), 2J6.A0c(62.0f));
                float f4 = c4333MLe.A00;
                1Rt r17 = 20Y.A02(r15, 2QL.A03(AbstractC1601L6u.A0T(r14, f4)));
                int iOrdinal = mbk3.ordinal();
                if (iOrdinal == 0) {
                    f = 44.0f;
                } else {
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        throw 18k.A1A();
                    }
                    f = 48.0f;
                }
                1Rt r35 = 2H1.A0h(20Y.A0N(r17, Fv7.A0w(AbstractC1600L6t.A00(f, f4))), Fv7.A0w(c2410LbX.A02), Fv7.A0w(c2410LbX.A00));
                1Rz r11 = AbstractC1601L6u.A0a(lhq);
                String str = c4674MYw.A06;
                if (mbk3 != mbk4) {
                    r44 = 5Hc.A0C;
                } else {
                    r44 = z ? 5Hc.A0B : 5Hc.A06;
                }
                MBK mbk5 = MBK.ON_MEDIA;
                if (z) {
                    r42 = mbk3 == mbk5 ? 1js.A1a : 1js.A1d;
                } else {
                    r42 = mbk3 == mbk5 ? 1js.A1j : 1js.A26;
                }
                C2496Ld7 c2496Ld7 = zA1O ? new C2496Ld7(null, null, null, null, null, null, 1, 524223, 0L, false, false) : null;
                1S9 r8 = 1S9.A06(jA03);
                if (interfaceC6668NQn == null) {
                    r8 = null;
                }
                1S9 r9 = 1S9.A06(jA03);
                if (adyVar == null) {
                    r9 = null;
                }
                L78 l78A03 = zA1O ? L78.A03(L78.A00, null, 7Bs.A0d()) : null;
                if (r8 != null || r9 != null) {
                    if (l78A03 == null) {
                        l78A03 = L78.A00;
                    }
                    l78A03 = (L78) AbstractC1610L7d.A0C(l78A03, r8, null, r9, null);
                }
                r11.A00(new FDSText(r42, l78A03, r44, null, c2496Ld7, str));
                if (adyVar != null) {
                    EnumC4250MHz enumC4250MHz2 = EnumC4250MHz.FILLED;
                    EnumC4248MHx enumC4248MHx2 = EnumC4248MHx.SIZE_16;
                    if (z) {
                        r51 = mbk3 == mbk5 ? 1js.A1W : 1js.A1c;
                    } else {
                        r51 = mbk3 == mbk5 ? 1js.A1g : 1js.A22;
                    }
                    r11.A00(new C1834LHb(adyVar, enumC4248MHx2, enumC4250MHz2, r51, null, num == 0Rv.A01));
                }
                2JV r34 = new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r40, (2JR) null, (5tT) null, (String) null, r11.A00, false);
                String str2 = c4674MYw.A01 == 0Rv.A00 ? "android.widget.RadioButton" : "android.widget.Button";
                if (!c4674MYw.A09) {
                    return new 2JV(20Y.A0e(20Y.A0g(2Jv.A09(2Jv.A07(r16, c4674MYw.A05), str2), z), false), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, AbstractC1601L6u.A0a(r34).A00, false);
                }
                C5087Mgl c5087Mgl = new C5087Mgl(c4674MYw.A05, C6611NOi.A03(this, 44));
                C5621Msr c5621Msr = new C5621Msr(Fv3.A04(i2));
                C5022MfV c5022MfV = new C5022MfV(C5623Mst.A00, 0Rv.A01);
                if (iOrdinal == 0) {
                    enumC4092MBm = EnumC4092MBm.NON_MEDIA;
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw 18k.A1A();
                    }
                    enumC4092MBm = EnumC4092MBm.NON_MEDIA;
                } else {
                    enumC4092MBm = EnumC4092MBm.MEDIA;
                }
                return AbstractC4864Mcv.A00(null, new C5208Mjk(enumC4092MBm), c5087Mgl, c5621Msr, c5022MfV, r34, r57, str2, QJa.A00, null, z);
            } catch (Throwable th) {
                r57.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r57.A07();
            throw th2;
        }
    }
}
