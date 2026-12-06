package X;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3614Lvv extends 1NX {
    public static final Integer A0C = 0Rv.A05;
    public final InterfaceC6707NSb A00;
    public final Hq8 A01;
    public final C6403NEb A02;
    public final MGY A03;
    public final MGV A04;
    public final Integer A05;
    public final String A06;
    public final List A07;
    public final C5309Mm7 A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public C3614Lvv(InterfaceC6707NSb interfaceC6707NSb, Hq8 hq8, C6403NEb c6403NEb, MGY mgy, MGV mgv, Integer num, String str, List list, C5309Mm7 c5309Mm7, boolean z, boolean z2, boolean z3) {
        18m.A19(c6403NEb, interfaceC6707NSb, c5309Mm7);
        csz.A0j(mgv);
        this.A06 = str;
        this.A07 = list;
        this.A02 = c6403NEb;
        this.A00 = interfaceC6707NSb;
        this.A08 = c5309Mm7;
        this.A04 = mgv;
        this.A09 = z;
        this.A0A = z2;
        this.A05 = num;
        this.A01 = hq8;
        this.A0B = z3;
        this.A03 = mgy;
    }

    public static final SpannableString A03(65P r4, HBt hBt) {
        csz.A0q(r4, 0);
        String strA0I = hBt.A06;
        if (strA0I == null) {
            strA0I = 2ZT.A0I(r4, 2132029879);
        }
        Integer num = hBt.A05;
        SpannableString spannableStringValueOf = SpannableString.valueOf(AbstractC1605L6y.A01(SpannableString.valueOf(strA0I), r4, new LBI(num != null ? num.intValue() : AbstractC5346Mmq.A05(r4, MGY.A1y)), strA0I));
        csz.A0a(spannableStringValueOf);
        return spannableStringValueOf;
    }

    public static final 1NX A04(65P r19, 2Vu r20, 2Vu r21, 1Rt r22, C3614Lvv c3614Lvv, CharSequence charSequence, Hq6 hq6, boolean z) {
        1Rt r0;
        1Rt r8;
        HBt hBt;
        HBt hBt2;
        MGN mgn;
        if (z) {
            C6403NEb c6403NEb = c3614Lvv.A02;
            if (!c6403NEb.A1R && !c3614Lvv.A0B) {
                csz.A0n(c6403NEb);
                if (!4HX.A1X(r20) && (mgn = c6403NEb.A0j) == MGN.A0A) {
                    csz.A0q(charSequence, 0);
                    if (charSequence instanceof Spanned) {
                        Object[] spans = ((Spanned) charSequence).getSpans(0, charSequence.length(), LB5.class);
                        csz.A0a(spans);
                        if (spans.length != 0) {
                            C6632NPd c6632NPd = new C6632NPd(2, r21, hq6, c3614Lvv, r22, r20);
                            C2820Lj6 c2820Lj6 = new C2820Lj6();
                            c2820Lj6.A00 = charSequence;
                            c2820Lj6.A02 = mgn;
                            c2820Lj6.A01 = c6632NPd;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c2820Lj6;
                        }
                    }
                }
            }
        }
        C6403NEb c6403NEb2 = c3614Lvv.A02;
        MGV mgv = c3614Lvv.A04;
        csz.A0n(c6403NEb2);
        if (!4HX.A1X(r20) || (hBt2 = c6403NEb2.A07) == null) {
            r0 = 1Rt.A02;
            r8 = r0;
        } else {
            SpannableString spannableStringA03 = A03(r19, hBt2);
            r8 = 1Rt.A02;
            r0 = Fv8.A0X(r8, 8fz.A03, new C5924Mxl(spannableStringA03, hq6), new Object[]{charSequence}, C1655L8w.A01(12));
        }
        1Rt r1 = r22.A00(r0);
        csz.A0q(c6403NEb2, 0);
        1Rt r7 = r1.A00(r8);
        MGY mgy = c3614Lvv.A03;
        if (mgy == null) {
            mgy = c3614Lvv.A0A ? MGY.A2g : MGY.A2d;
        }
        SpannableString spannableStringA04 = null;
        C5961MyM c5961MyM = c3614Lvv.A09 ? new C5961MyM() : null;
        String str = c6403NEb2.A0S;
        csz.A0n(c3614Lvv.A02);
        4HX.A1X(r20);
        csz.A0n(c3614Lvv.A02);
        if (4HX.A1X(r20) && (hBt = c6403NEb2.A07) != null) {
            spannableStringA04 = A03(r19, hBt);
        }
        csz.A0n(c3614Lvv.A02);
        return new C3489Ltt(null, null, r7, 1QN.A07, c5961MyM, 1RT.A03, mgy, mgv, GqK.A00, charSequence, spannableStringA04, 0, null, null, str, 0, 0, 0, 4HX.A1X(r20), false, false, c3614Lvv.A0B);
    }

    public 1Jx render(2Gk r50) {
        Hq6 hq6;
        Object objA04;
        boolean z;
        csz.A0q(r50, 0);
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        csz.A0q(interfaceC6707NSb, 1);
        19I r7 = 1DJ.A01(interfaceC6707NSb, 131211);
        r50.A09(2140517499, 0);
        try {
            C6403NEb c6403NEb = this.A02;
            java.util.Map map = c6403NEb.A0V;
            boolean z2 = c6403NEb.A14;
            C4658MYg c4658MYg = (C4658MYg) 2Gp.A00(r50, C6568NMq.A01(r7, this, 44), new Object[]{interfaceC6707NSb, map, Boolean.valueOf(z2)});
            r50.A07();
            r50.A09(2140517500, 0);
            2Vw.A00(r50, C6562NMk.A04(c4658MYg, 39), new Object[]{c4658MYg});
            r50.A07();
            Iterator itA0i = Fv9.A0i(Hq6.class, this.A08);
            while (true) {
                if (!itA0i.hasNext()) {
                    hq6 = null;
                    break;
                }
                java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                5wd r4 = Fv3.A15(entryA1A);
                Object value = entryA1A.getValue();
                if (Fv4.A1b(Hq6.class, r4)) {
                    if (!(value instanceof Hq6)) {
                        value = null;
                    }
                    hq6 = (Hq6) value;
                    break;
                }
            }
            boolean z3 = this.A0A;
            MGY mgy = z3 ? MGY.A2g : MGY.A2d;
            String str = c6403NEb.A0S;
            int iA06 = AbstractC5346Mmq.A06(r50, mgy, str);
            int iA07 = AbstractC5346Mmq.A06(r50, z3 ? MGY.A0T : MGY.A0S, str);
            int iA08 = AbstractC5346Mmq.A06(r50, MGY.A0U, str);
            int iA09 = AbstractC5346Mmq.A06(r50, MGY.A2b, str);
            int iA010 = AbstractC5346Mmq.A06(r50, MGY.A2p, str);
            int iA011 = AbstractC5346Mmq.A06(r50, MGY.A1x, str);
            1PS r5 = r50.A0D;
            7HR r6 = (7HR) r5.A0L(7HR.class);
            NTI nti = r6 != null ? r6.A01 : null;
            float f = AbstractC5346Mmq.A0F(r50, this.A04).A00;
            float f2 = Fv5.A0A(r5).scaledDensity * f;
            Float fValueOf = z2 ? Float.valueOf(r5.A0E.A04(f)) : null;
            float f3 = c6403NEb.A02;
            float f4 = c6403NEb.A01;
            if (AbstractC5253Mkf.A03(r50)) {
                f3 = f4;
            }
            r50.A09(2140517501, 0);
            RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl = (RichResponseInlineEntityManagerImpl) 2Gp.A00(r50, new C6546NLu(r50, c4658MYg, nti, this, fValueOf, f2, f3, iA06, iA07, iA08, iA09, iA010, iA011), new Object[]{Integer.valueOf(iA06), Float.valueOf(f3), Integer.valueOf(iA07), Integer.valueOf(iA08), Integer.valueOf(iA09), Integer.valueOf(iA010), Integer.valueOf(iA011), Float.valueOf(f2), fValueOf, c4658MYg});
            r50.A07();
            r50.A09(2140517502, 0);
            C6562NMk c6562NMkA04 = C6562NMk.A04(this, 42);
            Object[] objArr = 1OA.A00;
            2Vu r28 = Fv5.A0I(r50, c6562NMkA04, objArr);
            r50.A09(2140517503, 0);
            2Vu r29 = Fv5.A0I(r50, C1655L8w.A01(15), objArr);
            r50.A09(2140517504, 0);
            Unit unit = Unit.INSTANCE;
            boolean zA1X = Fv8.A1X(r50, C6562NMk.A04(this, 41), new Object[]{unit});
            int iA012 = AbstractC5346Mmq.A06(r50, z3 ? MGY.A2g : MGY.A2d, str);
            r50.A09(2140517505, 0);
            C6060N0i c6060N0i = (C6060N0i) C6568NMq.A00(r50, this, new Object[]{unit}, 45);
            r50.A07();
            r50.A09(2140517506, 0);
            InterfaceC6690NRk interfaceC6690NRk = (InterfaceC6690NRk) 2Gp.A00(r50, new NMI(iA012, 27, c6060N0i, this), new Object[]{Integer.valueOf(iA012)});
            r50.A07();
            csz.A0p(interfaceC6690NRk);
            boolean z4 = c6403NEb.A1U;
            r50.A09(2140517507, 0);
            String str2 = this.A06;
            List list = this.A07;
            SpannedString spannedString = (SpannedString) 2Gp.A00(r50, new NMV(r50, richResponseInlineEntityManagerImpl, this, interfaceC6690NRk, c6060N0i, 6, zA1X, z4), new Object[]{str2, list, richResponseInlineEntityManagerImpl, Boolean.valueOf(z4)});
            r50.A07();
            r50.A09(2140517508, 0);
            2Vu r10 = Fv5.A0I(r50, C6562NMk.A04(spannedString, 40), objArr);
            r50.A09(1931533108, 0);
            2Vu r16 = Fv5.A0I(r50, C1655L8w.A01(14), objArr);
            r50.A09(1931533109, 0);
            2nS.A00(r50, new NI8(spannedString, r50, r10, c4658MYg, richResponseInlineEntityManagerImpl, this, null), new Object[]{spannedString, list, richResponseInlineEntityManagerImpl});
            SpannedString spannedString2 = (SpannedString) Fv4.A0i(r50, r10);
            boolean zA00 = 1VG.A00(r5.A0B);
            r50.A09(1931533110, 0);
            SpannedString spannedString3 = (SpannedString) 2Gp.A00(r50, new C6524NKy(27, spannedString2, this, zA00), new Object[]{spannedString2, this.A05, c6403NEb.A0j, Boolean.valueOf(zA00)});
            r50.A07();
            C4830McM c4830McM = c6403NEb.A0i;
            boolean z5 = c4830McM.A08;
            boolean z6 = c6403NEb.A1R;
            if (z5) {
                long j = c4830McM.A02;
                boolean z7 = c4830McM.A09;
                long j2 = c4830McM.A01;
                if (c4830McM.A07 || z2) {
                    z = true;
                } else {
                    if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next() instanceof C3984M7h) {
                                    z = true;
                                }
                            }
                        }
                    }
                    z = false;
                }
                int i = c4830McM.A05;
                MGY mgy2 = this.A03;
                if (mgy2 == null) {
                    mgy2 = z3 ? MGY.A2g : MGY.A2d;
                }
                int iA013 = AbstractC5346Mmq.A06(r50, mgy2, str);
                int i2 = c4830McM.A00;
                NP2 np2 = new NP2(2, hq6, r29, this, r28, r50);
                csz.A0q(spannedString3, 0);
                C3128Lo4 c3128Lo4 = new C3128Lo4();
                c3128Lo4.A05 = spannedString3;
                c3128Lo4.A07 = z6;
                c3128Lo4.A04 = j;
                c3128Lo4.A09 = z7;
                c3128Lo4.A03 = j2;
                c3128Lo4.A08 = z;
                c3128Lo4.A01 = i;
                c3128Lo4.A02 = iA013;
                c3128Lo4.A00 = i2;
                c3128Lo4.A06 = np2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA04 = c3128Lo4;
            } else if (z6) {
                MGY mgy3 = this.A03;
                if (mgy3 == null) {
                    mgy3 = z3 ? MGY.A2g : MGY.A2d;
                }
                objA04 = new C3379Ls7(spannedString3, interfaceC6707NSb, new C6606NOd(21, r29, r28, this, r50, hq6), AbstractC5346Mmq.A06(r50, mgy3, str), 24, 0L);
            } else {
                objA04 = A04(r50, r28, r29, 1Rt.A02, this, spannedString3, hq6, true);
            }
            return new 2IP(2QR.A07(2QL.A0Q(1Rt.A02, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), L8U.A00(r16, spannedString3, this, r50, 53), 0.0f, 0.0f), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(objA04), false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
