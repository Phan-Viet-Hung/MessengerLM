package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHK extends AbstractC3495Ltz {
    public final ady A00;
    public final EnumC4250MHz A01;
    public final MDS A02;
    public final EnumC4104MBy A03;
    public final C1836LHj A04;
    public final C5087Mgl A05;
    public final Integer A06;
    public final boolean A07;

    public LHK(ady adyVar, EnumC4250MHz enumC4250MHz, MDS mds, EnumC4104MBy enumC4104MBy, C1836LHj c1836LHj, C5087Mgl c5087Mgl, Integer num, boolean z) {
        super("FDSContainedIconButton");
        this.A00 = adyVar;
        this.A01 = enumC4250MHz;
        this.A02 = mds;
        this.A03 = enumC4104MBy;
        this.A06 = num;
        this.A07 = z;
        this.A05 = c5087Mgl;
        this.A04 = c1836LHj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f9  */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r8, MM5 mm5) throws 0Up {
        MI0 mi0;
        C1823LGp c1823LGp;
        ady adyVar;
        C5077MgZ c5077MgZA0A;
        EnumC4151MDu enumC4151MDu;
        String str;
        csz.A0q(r8, 0);
        switch (this.A03.ordinal()) {
            case 0:
                int iIntValue = this.A06.intValue();
                if (iIntValue == 0) {
                    mi0 = MI0.A08;
                } else if (iIntValue == 1) {
                    mi0 = MI0.A0D;
                } else {
                    if (iIntValue != 2) {
                        throw 18k.A1A();
                    }
                    mi0 = MI0.A0C;
                }
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl.A03, c5087Mgl.A00, 18v.A00(65598), 10));
                str = c5087Mgl.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz = this.A01;
                csz.A0q(enumC4250MHz, 0);
                c1823LGp.A01 = enumC4250MHz;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj = this.A04;
                c1823LGp.A0J(c1836LHj != null ? c1836LHj.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case TonePalette.NEUTRAL /* 1 */:
                int iIntValue2 = this.A06.intValue();
                if (iIntValue2 == 0) {
                    mi0 = MI0.A09;
                } else if (iIntValue2 == 1) {
                    mi0 = MI0.A0B;
                } else {
                    if (iIntValue2 != 2) {
                        throw 18k.A1A();
                    }
                    mi0 = MI0.A0A;
                }
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl2 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl2.A03, c5087Mgl2.A00, 18v.A00(65598), 10));
                str = c5087Mgl2.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz2 = this.A01;
                csz.A0q(enumC4250MHz2, 0);
                c1823LGp.A01 = enumC4250MHz2;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj2 = this.A04;
                c1823LGp.A0J(c1836LHj2 != null ? c1836LHj2.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int iIntValue3 = this.A06.intValue();
                if (iIntValue3 == 0) {
                    mi0 = MI0.A0E;
                } else if (iIntValue3 != 1) {
                    if (iIntValue3 != 2) {
                        throw 18k.A1A();
                    }
                    mi0 = MI0.A0F;
                } else {
                    mi0 = MI0.A0G;
                }
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl3 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl3.A03, c5087Mgl3.A00, 18v.A00(65598), 10));
                str = c5087Mgl3.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz3 = this.A01;
                csz.A0q(enumC4250MHz3, 0);
                c1823LGp.A01 = enumC4250MHz3;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj3 = this.A04;
                c1823LGp.A0J(c1836LHj3 != null ? c1836LHj3.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case 3:
                int iIntValue4 = this.A06.intValue();
                if (iIntValue4 == 0) {
                    mi0 = MI0.A0H;
                } else if (iIntValue4 != 1) {
                    if (iIntValue4 != 2) {
                        throw 18k.A1A();
                    }
                    mi0 = MI0.A0F;
                } else {
                    mi0 = MI0.A0G;
                }
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl4 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl4.A03, c5087Mgl4.A00, 18v.A00(65598), 10));
                str = c5087Mgl4.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz4 = this.A01;
                csz.A0q(enumC4250MHz4, 0);
                c1823LGp.A01 = enumC4250MHz4;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj4 = this.A04;
                c1823LGp.A0J(c1836LHj4 != null ? c1836LHj4.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case 4:
                int iIntValue5 = this.A06.intValue();
                if (iIntValue5 == 0) {
                    mi0 = MI0.A05;
                } else if (iIntValue5 != 1) {
                    if (iIntValue5 != 2) {
                        throw 18k.A1A();
                    }
                    mi0 = MI0.A06;
                } else {
                    mi0 = MI0.A07;
                }
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl5 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl5.A03, c5087Mgl5.A00, 18v.A00(65598), 10));
                str = c5087Mgl5.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz5 = this.A01;
                csz.A0q(enumC4250MHz5, 0);
                c1823LGp.A01 = enumC4250MHz5;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj5 = this.A04;
                c1823LGp.A0J(c1836LHj5 != null ? c1836LHj5.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case 5:
                mi0 = MI0.A02;
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl6 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl6.A03, c5087Mgl6.A00, 18v.A00(65598), 10));
                str = c5087Mgl6.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz6 = this.A01;
                csz.A0q(enumC4250MHz6, 0);
                c1823LGp.A01 = enumC4250MHz6;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj6 = this.A04;
                c1823LGp.A0J(c1836LHj6 != null ? c1836LHj6.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case 6:
                mi0 = MI0.A03;
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl7 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl7.A03, c5087Mgl7.A00, 18v.A00(65598), 10));
                str = c5087Mgl7.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz7 = this.A01;
                csz.A0q(enumC4250MHz7, 0);
                c1823LGp.A01 = enumC4250MHz7;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj7 = this.A04;
                c1823LGp.A0J(c1836LHj7 != null ? c1836LHj7.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case 7:
                mi0 = MI0.A04;
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl8 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl8.A03, c5087Mgl8.A00, 18v.A00(65598), 10));
                str = c5087Mgl8.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz8 = this.A01;
                csz.A0q(enumC4250MHz8, 0);
                c1823LGp.A01 = enumC4250MHz8;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj8 = this.A04;
                c1823LGp.A0J(c1836LHj8 != null ? c1836LHj8.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case 8:
                mi0 = MI0.A07;
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl9 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl9.A03, c5087Mgl9.A00, 18v.A00(65598), 10));
                str = c5087Mgl9.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz9 = this.A01;
                csz.A0q(enumC4250MHz9, 0);
                c1823LGp.A01 = enumC4250MHz9;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj9 = this.A04;
                c1823LGp.A0J(c1836LHj9 != null ? c1836LHj9.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            case 9:
                mi0 = MI0.A06;
                c1823LGp = new C1823LGp(r8.A0D);
                adyVar = this.A00;
                if (!18m.A1O(adyVar, ady.ACR)) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                }
                c5077MgZA0A = c1823LGp.A0A(adyVar);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                enumC4151MDu = this.A02.adaptation;
                if (enumC4151MDu == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    enumC4151MDu = null;
                }
                c1823LGp.A03 = enumC4151MDu;
                c1823LGp.A02 = mi0;
                C5087Mgl c5087Mgl10 = this.A05;
                c1823LGp.A04 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl10.A03, c5087Mgl10.A00, 18v.A00(65598), 10));
                str = c5087Mgl10.A01;
                if (str == null) {
                    str = null;
                }
                c1823LGp.A05 = str;
                c1823LGp.A07 = !this.A07;
                EnumC4250MHz enumC4250MHz10 = this.A01;
                csz.A0q(enumC4250MHz10, 0);
                c1823LGp.A01 = enumC4250MHz10;
                c1823LGp.A06 = null;
                C1836LHj c1836LHj10 = this.A04;
                c1823LGp.A0J(c1836LHj10 != null ? c1836LHj10.A01 : null);
                return c1823LGp.A0D(CallerContext.A08);
            default:
                throw 18k.A1A();
        }
    }
}
