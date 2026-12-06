package X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHW extends AbstractC3495Ltz {
    public final 1Pz A00;
    public final String A01;
    public final Function1 A02;
    public final Function1 A03;
    public final int A04;
    public final C1836LHj A05;
    public final aZM A06;
    public final Integer A07;
    public final Function1 A08;
    public final boolean A09;

    public LHW(C1836LHj c1836LHj, aZM azm, 1Pz r4, Integer num, String str, Function1 function1, Function1 function2, Function1 function3, int i, boolean z) {
        super("FDSSearchBar");
        this.A01 = str;
        this.A07 = num;
        this.A03 = function1;
        this.A02 = function2;
        this.A09 = z;
        this.A05 = c1836LHj;
        this.A00 = r4;
        this.A08 = function3;
        this.A04 = i;
        this.A06 = azm;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:171:0x0530  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r78, MM5 mm5) throws 0Up {
        1js r74;
        1js r3;
        1js r2;
        1js r11;
        1js r1;
        1Rt r12;
        1Rt r0;
        boolean zA1Q = 18m.A1Q(r78, mm5);
        boolean z = this.A09;
        if (z) {
            r74 = 1js.A0f;
        } else {
            int iIntValue = this.A07.intValue();
            if (iIntValue == zA1Q) {
                r74 = 1js.A2B;
            } else if (iIntValue == 2) {
                r74 = 1js.A2A;
            } else {
                if (iIntValue != 0 && iIntValue != 3) {
                    throw 18k.A1A();
                }
                r74 = 1js.A29;
            }
        }
        if (z) {
            r3 = 1js.A0i;
        } else {
            int iIntValue2 = this.A07.intValue();
            if (iIntValue2 == zA1Q) {
                r3 = 1js.A1j;
            } else if (iIntValue2 == 2) {
                r3 = 1js.A1i;
            } else {
                if (iIntValue2 != 0 && iIntValue2 != 3) {
                    throw 18k.A1A();
                }
                r3 = 1js.A1h;
            }
        }
        int iIntValue3 = this.A07.intValue();
        if (z) {
            if (iIntValue3 == zA1Q) {
                r2 = 1js.A0k;
            } else if (iIntValue3 == 2) {
                r2 = 1js.A0j;
            } else {
                if (iIntValue3 != 0 && iIntValue3 != 3) {
                    throw 18k.A1A();
                }
                r2 = 1js.A0i;
            }
            if (iIntValue3 == zA1Q) {
                r11 = 1js.A2b;
            } else if (iIntValue3 == 2) {
                r11 = 1js.A2Z;
            } else if (iIntValue3 != 0) {
                r11 = 1js.A2Y;
            } else {
                if (iIntValue3 == 3) {
                    throw 18k.A1A();
                }
                r11 = 1js.A2a;
            }
        } else if (iIntValue3 == zA1Q) {
            r2 = 1js.A1O;
            r11 = 1js.A2b;
        } else if (iIntValue3 == 2) {
            r2 = 1js.A1N;
            r11 = 1js.A2Z;
        } else {
            if (iIntValue3 != 0 && iIntValue3 != 3) {
                throw 18k.A1A();
            }
            r2 = 1js.A1M;
            if (iIntValue3 != 0) {
                r11 = 1js.A2Y;
            } else {
                if (iIntValue3 == 3) {
                    throw 18k.A1A();
                }
                r11 = 1js.A2a;
            }
        }
        if (z) {
            if (iIntValue3 == zA1Q) {
                r1 = 1js.A0k;
            } else if (iIntValue3 == 2) {
                r1 = 1js.A0j;
            } else {
                if (iIntValue3 != 0 && iIntValue3 != 3) {
                    throw 18k.A1A();
                }
                r1 = 1js.A0i;
            }
        } else if (iIntValue3 == zA1Q) {
            r1 = 1js.A2E;
        } else if (iIntValue3 == 2) {
            r1 = 1js.A2D;
        } else {
            if (iIntValue3 != 0 && iIntValue3 != 3) {
                throw 18k.A1A();
            }
            r1 = 1js.A2C;
        }
        r78.A09(-371220125, 0);
        try {
            1PS r7 = r78.A0D;
            int iA03 = AbstractC5343Mmn.A03(r2, r7, r78);
            r78.A09(-371220124, 0);
            int iA04 = AbstractC5343Mmn.A03(r3, r7, r78);
            r78.A09(-371220123, 0);
            int iA05 = AbstractC5343Mmn.A04(r1, r7, r78);
            r78.A09(-371220122, 0);
            long jA0C = AbstractC5343Mmn.A0C(69D.A0n, r7, r78);
            r78.A09(-371220121, 0);
            long jA0C2 = AbstractC5343Mmn.A0C(69D.A0o, r7, r78);
            r78.A09(-371220120, 0);
            long jA0C3 = AbstractC5343Mmn.A0C(69D.A0f, r7, r78);
            r78.A09(-371220119, 0);
            long jA0B = AbstractC5343Mmn.A0B(69D.A0A, r7, r78);
            r78.A09(-371220118, 0);
            long jA0B2 = AbstractC5343Mmn.A0B(69D.A0m, r7, r78);
            r78.A09(-371220117, 0);
            long jA07 = AbstractC5343Mmn.A07(mm5, 5vf.A0z, r78);
            r78.A07();
            r78.A09(-371220116, 0);
            Typeface typeface = (Typeface) 2Gp.A00(r78, C6569NMr.A03(mm5, r78, 26), new Object[]{mm5.A00().A00});
            r78.A07();
            r78.A09(1377078092, 0);
            C6557NMf c6557NMfA02 = C6557NMf.A02(this, 100);
            Object[] objArr = 1OA.A00;
            2Vu r68 = Fv5.A0I(r78, c6557NMfA02, objArr);
            r78.A09(1377078093, 0);
            2Vu r58 = C6566NMo.A04(r78, objArr, 94);
            r78.A09(1377078094, 0);
            2Vu r39 = C6566NMo.A03(r78, objArr, 91);
            r78.A09(1377078095, 0);
            2Vu r38 = C6566NMo.A03(r78, objArr, 88);
            r78.A09(1377078096, 0);
            2Vu r37 = C6566NMo.A04(r78, objArr, 89);
            r78.A09(1377078097, 0);
            2Vu r36 = ANR.A0U(r78, C6557NMf.A02(this, 99), objArr);
            r78.A09(1377078098, 0);
            2Vu r47 = C6566NMo.A04(r78, objArr, 93);
            r78.A09(1377078099, 0);
            2Vu r28 = C6566NMo.A04(r78, objArr, 92);
            r78.A09(1377078100, 0);
            2Vu r15 = C6566NMo.A03(r78, objArr, 95);
            r78.A09(1377078101, 0);
            2Vu r4 = C6566NMo.A03(r78, objArr, 96);
            r78.A09(1377078123, 0);
            2Vu r35 = ANR.A0U(r78, C6557NMf.A02(this, 98), objArr);
            r78.A09(1377078124, 0);
            2Vu r34 = C6566NMo.A03(r78, objArr, 90);
            r78.A09(1377078125, 0);
            CharSequence charSequence = (CharSequence) 2Gp.A00(r78, L7X.A00(this, iA05, 7), new Object[]{null, null});
            r78.A07();
            feb febVar = new feb(zA1Q ? 1 : 0, r36, r34, r78);
            L7M l7mA00 = L7M.A00(r35, r78, r36, febVar, 5);
            Q4g q4g = new Q4g(iA05, 0, r35, febVar, this);
            r78.A09(1377078126, 0);
            2Vw.A00(r78, new C1633L8a(zA1Q ? 1 : 0, q4g, r15, r47, r35, febVar, r36, this, r78), new Object[]{Integer.valueOf(iA05), null});
            r78.A07();
            L8U l8uA00 = L8U.A00(r37, r15, this, r4, 5);
            L7Q l7q = new L7Q(0, r15, r35, r47, r36, q4g, r78, r28, this);
            L89 l89A00 = L89.A00(r37, r4, l7q, 13);
            r78.A09(1377078127, 0);
            Function1 function1A0r = Fv4.A0r(r78, L8U.A00(r39, r28, l89A00, l8uA00, 4));
            r78.A09(1377078128, 0);
            Function1 function1A0r2 = Fv4.A0r(r78, C6616NOn.A02(r36, r78, 24));
            r78.A09(1377078129, 0);
            Function1 function1A0r3 = Fv4.A0r(r78, C6616NOn.A02(r36, r78, 25));
            r78.A09(1377078130, 0);
            2Vw.A00(r78, new Hqg(zA1Q ? 1 : 0, r38, r4, r37), new Object[]{Unit.INSTANCE});
            r78.A07();
            boolean z2 = !z && 4HX.A1X(r68) && (4HX.A1X(r58) || 4HX.A1X(r39));
            long jA0C4 = 2J6.A0C();
            1PW r16 = r7.A0E;
            int iMax = Math.max(0, AbstractC1600L6t.A08(r16, zA1Q ? 1 : 0, jA0C4) - AbstractC1600L6t.A08(r16, zA1Q ? 1 : 0, jA07));
            if (z) {
                r12 = null;
            } else {
                int i = iMax / 2;
                r12 = 2Jv.A03(20Y.A0f(20Y.A0Q(20Y.A0T(1Rt.A02, function1A0r3), (1S9) null, (1S9) null, (1S9) null, (1S9) null, AbstractC1600L6t.A0Z(i), (1S9) null, Fv4.A0d(iMax - i)), false));
            }
            20X r9 = 1Rt.A02;
            1Rt r17 = AbstractC1603L6w.A0M(Fv8.A0W(20Y.A02(new APF(Fv5.A01(r11, r7), 0, 15, false, mm5.A00().A06(r7.A0B, 4MH.A0P), 0), 2QL.A0Q(2H1.A0C(r9, jA07), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), jA0C, jA0C2), jA0C3, 2J6.A09()).A00(r12);
            ArrayList arrayListA0z = 001.A0z();
            ady adyVar = this.A06.fbIconName;
            EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
            EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_20;
            L79 l79 = L78.A00;
            Float fValueOf = Float.valueOf(0.0f);
            AbstractC1610L7d abstractC1610L7dA09 = AbstractC1610L7d.A09(L78.A03(l79, null, fValueOf), 1S9.A06(jA0B));
            2JS r13 = 2JS.A04;
            arrayListA0z.add(new C1834LHb(adyVar, enumC4248MHx, enumC4250MHz, r74, (L78) abstractC1610L7dA09.A0L(r13).A0H("search_icon").A0F(null, 2Jv.A05(r9, 2qs.A04)).A0G(r16.A09(2132017929)), false));
            APr aPrA04 = APp.A04(r7, 0);
            String str = this.A01;
            if (str == null) {
                str = null;
            }
            aPrA04.A2A(str);
            aPrA04.A01.A0g = charSequence;
            aPrA04.A24(MEL.BODY2.A00(r7));
            if (typeface != null) {
                aPrA04.A01.A0D = typeface;
            }
            aPrA04.A01.A0B = ColorStateList.valueOf(iA03);
            aPrA04.A26(ColorStateList.valueOf(iA04));
            aPrA04.A1x(!z);
            aPrA04.A0i(-5.0f);
            aPrA04.A0j(-5.0f);
            int i2 = this.A04;
            APp aPp = aPrA04.A01;
            aPp.A03 = i2;
            aPp.A0E = null;
            aPrA04.A1D((Drawable) null);
            aPrA04.A1V((1Pz) r36.getValue());
            aPrA04.A0H();
            Function1 function1 = this.A08;
            aPrA04.A01.A0J = function1 != null ? new 2LP((1PS) null, (Function0) null, new SyW(function1, 41)) : null;
            1Rt r5 = null;
            aPrA04.A1J(new 2LP((1PS) null, (Function0) null, new C0602Klt(0, r47, r58, l8uA00, l7mA00, l89A00, l7q, z2)));
            aPrA04.A29(new 2LP((1PS) null, (Function0) null, new NNX(3, r35, r38, r68, this, r37, r34)));
            aPrA04.A1P(new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 115)));
            C1836LHj c1836LHj = this.A05;
            if (c1836LHj != null) {
                r5 = c1836LHj.A01;
            }
            2Ii.A00(aPrA04, r5);
            APp aPpA23 = aPrA04.A23();
            if (aPpA23 != null) {
                arrayListA0z.add(aPpA23);
            }
            if (z2) {
                ady adyVar2 = ady.A78;
                AbstractC4857Mco abstractC4857McoA0F = ((AbstractC1610L7d) AbstractC1610L7d.A0A(L78.A03(l79, null, fValueOf), 1S9.A06(jA0B2)).A0L(r13).A0F(null, 20Y.A0O(r9, Fv5.A0o()))).A0N("android.widget.Button").A0F(null, 20Y.A0f(r9, zA1Q));
                csz.A0q(function1A0r, 0);
                if (04s.defaultInstance.A0i) {
                    r0 = r9.A00(Fv8.A0X(r9, 8fz.A04, new C5905MxS(function1A0r), new Object[]{function1A0r}, C6566NMo.A07(101)));
                } else {
                    r0 = r9.A01(new 38p(20Z.A0F, function1A0r));
                }
                arrayListA0z.add(new C1834LHb(adyVar2, enumC4248MHx, enumC4250MHz, r74, ((L78) abstractC4857McoA0F.A0F(null, r0).A0G(r16.A09(2132017930))).A0R(function1A0r2), false));
            }
            return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r78.A07();
            throw th;
        }
    }

    public LHW() {
        this(null, aZM.A02, null, 0Rv.A00, null, null, null, null, 6, false);
    }
}
