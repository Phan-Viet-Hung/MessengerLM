package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.view.ViewOutlineProvider;
import androidx.lifecycle.LiveData;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3518LuN extends 1NX {
    public static final 2Qp A06;
    public static final Function0 A07;
    public LiveData A00;
    public LiveData A01;
    public Function0 A02;
    public Function0 A03;
    public static final CallerContext A05 = CallerContext.A0A("FbMetaAiHsdpZariSheet");
    public static final ViewOutlineProvider A04 = new L7W(9);

    static {
        2Qr r1 = AbstractC1602L6v.A0T();
        r1.A0c = true;
        A06 = Fv3.A0I(r1);
        A07 = L7B.A06(132);
    }

    public static final C2375Lay A03(Context context, int i, int i2) {
        csz.A0n(context);
        if (i != 0) {
            Resources resources = context.getResources();
            C2375Lay c2375LayA00 = AbstractC4927Mdx.A00(resources.getDisplayMetrics().density, i, i2, -1, resources.getDimensionPixelSize(2132410485), resources.getDimensionPixelSize(2132410409), resources.getDimensionPixelSize(2132410407), resources.getDimensionPixelSize(2132410373), resources.getDimensionPixelSize(2132410382), resources.getDimensionPixelSize(2132410378), resources.getDimensionPixelSize(2132410368), resources.getDimensionPixelSize(2132410690));
            List list = c2375LayA00.A01;
            if (list.size() == i && c2375LayA00.A00 > 0) {
                Iterator it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                C2468Lcc c2468Lcc = (C2468Lcc) it.next();
                float fMax = c2468Lcc.A01 + c2468Lcc.A02;
                while (it.hasNext()) {
                    C2468Lcc c2468Lcc2 = (C2468Lcc) it.next();
                    fMax = Math.max(fMax, c2468Lcc2.A01 + c2468Lcc2.A02);
                }
                int iA05 = AbstractC1600L6t.A05(fMax);
                C2375Lay c2375Lay = new C2375Lay();
                c2375Lay.A01 = list;
                c2375Lay.A00 = iA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2375Lay;
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:107:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x06b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:57:0x0316  */
    /* JADX WARN: Code duplicated, block: B:64:0x0386  */
    /* JADX WARN: Code duplicated, block: B:67:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x03df  */
    /* JADX WARN: Code duplicated, block: B:76:0x0437  */
    /* JADX WARN: Code duplicated, block: B:78:0x043b  */
    /* JADX WARN: Code duplicated, block: B:80:0x043f  */
    /* JADX WARN: Code duplicated, block: B:82:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:84:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:85:0x04b0 A[PHI: r5
      0x04b0: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v7 java.lang.String) binds: [B:58:0x0344, B:60:0x0348] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:88:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:90:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0541  */
    public 1Jx render(2Gk r131) throws 0S4, 0Up {
        List list;
        2IP r0;
        2Qs r67;
        Integer num;
        L79 l79;
        String strA0I;
        String str;
        String strA0y;
        1Rz r7;
        List list2;
        String str2;
        String str3;
        ArrayList arrayList;
        List listA1S;
        long jA0C;
        ArrayList arrayListA0z;
        int i;
        int i2;
        boolean zA0q;
        long jA0d;
        int iIntValue;
        Integer num2;
        CharSequence charSequence;
        csz.A0q(r131, 0);
        r131.A09(-588219984, 0);
        try {
            WVP wvp = (WVP) K22.A00(this.A01, r131);
            r131.A07();
            r131.A09(-588219983, 0);
            C2430Lbr c2430Lbr = (C2430Lbr) K22.A00(this.A00, r131);
            r131.A07();
            r131.A09(-588219982, 0);
            69D r1 = 69D.A0u;
            1PS r9 = r131.A0D;
            long jA0C2 = AbstractC5343Mmn.A0C(r1, r9, r131);
            r131.A09(-588219981, 0);
            long jA0C3 = AbstractC5343Mmn.A0C(69D.A0c, r9, r131);
            r131.A09(-588219980, 0);
            69D r3 = 69D.A0Z;
            long jA0C4 = AbstractC5343Mmn.A0C(r3, r9, r131);
            r131.A09(-588219979, 0);
            69D r2 = 69D.A0X;
            long jA0C5 = AbstractC5343Mmn.A0C(r2, r9, r131);
            r131.A09(-588219978, 0);
            long jA0C6 = AbstractC5343Mmn.A0C(69D.A0W, r9, r131);
            r131.A09(-588219977, 0);
            long jA0C7 = AbstractC5343Mmn.A0C(r3, r9, r131);
            r131.A09(-588219976, 0);
            long jA0C8 = AbstractC5343Mmn.A0C(69D.A0M, r9, r131);
            r131.A09(-588219975, 0);
            long jA0C9 = AbstractC5343Mmn.A0C(69D.A1S, r9, r131);
            r131.A09(-1054950241, 0);
            long jA0C10 = AbstractC5343Mmn.A0C(r2, r9, r131);
            r131.A09(-1054950240, 0);
            1js r41 = 1js.A0M;
            int iA03 = AbstractC5343Mmn.A03(r41, r9, r131);
            r131.A09(-1054950239, 0);
            Function1 function1A0r = Fv4.A0r(r131, C6611NOi.A03(this, 159));
            r131.A09(-1054950238, 0);
            Function0 function0A11 = Fv3.A11(r131, L7G.A03(this, 43));
            Context context = r9.A0B;
            boolean zA03 = 1k7.A03(context);
            r131.A09(-1054950237, 0);
            C4325MKw c4325MKw = (C4325MKw) 2Gp.A00(r131, new C6565NMn(r131, 33, zA03), new Object[]{Boolean.valueOf(zA03)});
            r131.A07();
            if (wvp == null || (list = wvp.A01) == null) {
                list = QJa.A00;
            }
            int i3 = 7Bs.A0D(context).widthPixels;
            r131.A09(-1054950236, 0);
            Integer numA0i = 7Bs.A0i(list);
            Integer numValueOf = Integer.valueOf(i3);
            C2375Lay c2375Lay = (C2375Lay) 2Gp.A00(r131, new NMI(i3, 16, list, r131), new Object[]{numA0i, numValueOf});
            r131.A07();
            r131.A09(-1054950235, 0);
            Integer num3 = (Integer) 2Gp.A00(r131, new L7X(r131, i3, 22), new Object[]{numValueOf});
            20X r38 = Fv3.A0R(r131);
            1Rt r98 = Fv6.A0S(2H1.A02(r38), jA0C3);
            ArrayList arrayListA0z2 = 001.A0z();
            2JS r92 = 2JS.A04;
            1Rt r54 = 2H1.A02(r38);
            ArrayList arrayListA0z3 = 001.A0z();
            if (c4325MKw != null) {
                1Rt r43 = ANS.A0P(r38, jA0C3);
                ArrayList arrayListA0z4 = 001.A0z();
                8f2 r4 = 8f0.A05(r9);
                r4.A27(c4325MKw.A02);
                r4.A26(A06);
                r4.A28(A05);
                r4.A18(c4325MKw.A01);
                r4.A0z(c4325MKw.A00);
                r4.A1m(2ZT.A0I(r131, 2132029361));
                ANS.A1B(r4, arrayListA0z4);
                arrayListA0z3.add(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            }
            2ZX r37 = 2ZX.A02;
            1Rt r44 = AbstractC1603L6w.A0O(2QL.A0U(r38, r37), jA0C4, jA0C6);
            ArrayList arrayListA0z5 = 001.A0z();
            ady adyVar = ady.A76;
            EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
            EnumC4148MDr enumC4148MDr = EnumC4148MDr.A06;
            EnumC4125MCu enumC4125MCu = EnumC4125MCu.A02;
            C4742Mau c4742MauA00 = C6611NOi.A00(function0A11, 2ZT.A0I(r131, 2132022447), 158);
            Integer num4 = 0Rv.A00;
            arrayListA0z5.add(new LHe(adyVar, enumC4250MHz, enumC4148MDr, enumC4125MCu, null, c4742MauA00, num4, false));
            arrayListA0z3.add(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z2.add(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, r92, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            if (c2375Lay == null) {
                if (wvp == null && num3 != null) {
                    r0 = new 2IP(4HX.A0L(ANS.A0P(r38, jA0C3), num3.intValue()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                }
                String strA0I2 = 2ZT.A0I(r131, 2132037960);
                5Hc r45 = 5Hc.A0E;
                r67 = 2Qs.A02;
                num = 0Rv.A0C;
                C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, r67, null, null, num, 0, 514047, 0L, false, false);
                l79 = L78.A00;
                arrayListA0z2.add(new FDSText(1js.A1h, (L78) AbstractC1610L7d.A04(l79, jA0C4, jA0C3).A0K(), r45, null, c2496Ld7, strA0I2));
                if (wvp != null && (charSequence = wvp.A00) != null) {
                    arrayListA0z2.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A04(l79, jA0C4, jA0C5), 5Hc.A06, null, new C2496Ld7(null, null, r67, null, null, null, 0, 516095, 0L, false, false), charSequence));
                }
                if (c2430Lbr == null) {
                    2JR r93 = 2JR.A03;
                    1Rt r88 = ANS.A0P(Fv5.A0R(2H1.A02(r38), 189.0f), jA0C3);
                    ArrayList arrayListA0z6 = 001.A0z();
                    csz.A0n(r9);
                    C1821LGn c1821LGn = new C1821LGn(r9);
                    c1821LGn.A00 = gZ6.A02;
                    LH3.A09(A05, c1821LGn, arrayListA0z6);
                    arrayList = arrayListA0z2;
                    arrayList.add(new 2IP(r88, (1S9) null, (1S9) null, (2JS) null, r92, r93, (5tT) null, (String) null, arrayListA0z6, false));
                } else {
                    1Rt r120 = Fv6.A0c(Fv6.A0O(2H1.A02(r38), jA0C2), 1S9.A06(jA0C3), jA0C3);
                    ArrayList arrayListA0z7 = 001.A0z();
                    long jA06 = Fv5.A06(i3 - (r131.Fzs(jA0C2) * 2));
                    strA0I = 2ZT.A0I(r131, 2132029360);
                    str = c2430Lbr.A01;
                    if (str == null || (str = c2430Lbr.A02) != null) {
                        strA0y = Fv5.A0y(r131, strA0I, str, 2132037968);
                    } else {
                        strA0y = strA0I;
                    }
                    1Rt r87 = 2H1.A0w(2H1.A0E(r38, jA06), 1S9.A06(jA0C8), 1S9.A06(jA0C8), 1S9.A06(jA0C9), 1S9.A06(jA0C8));
                    1Rz r15 = Fv3.A0a();
                    Float fA0d = 7Bs.A0d();
                    1Rt r110 = 2QL.A0Q(r38, (1S9) null, fA0d, fA0d, (Float) null);
                    r7 = Fv3.A0a();
                    list2 = c2430Lbr.A04;
                    if (list2.size() > 1) {
                        listA1S = QJb.A1S(list2, 4);
                        jA0C = 2J6.A0C();
                        long jA0d2 = 2J6.A0d(-2);
                        1Rt r76 = 2H1.A0q(r38, 1S9.A06(jA0d2), 1S9.A06(jA0d2), 1S9.A06(jA0d2));
                        arrayListA0z = 001.A0z();
                        csz.A0n(listA1S);
                        i = 0;
                        for (Object obj : new SRQ(listA1S)) {
                            i2 = i + 1;
                            if (i < 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            C2376Laz c2376Laz = (C2376Laz) obj;
                            zA0q = 002.A0q(i, 3Bc.A09(listA1S));
                            1Rt r5 = Fv4.A0S(r38, jA0C);
                            if (zA0q) {
                                jA0d = ANS.A07();
                            } else {
                                jA0d = 2J6.A0d(-10);
                            }
                            1Rt r100 = Fv6.A0V(r5, jA0d);
                            ArrayList arrayListA0z8 = 001.A0z();
                            arrayListA0z8.add(new 2IP(AbstractC1601L6u.A0R(A04, 20Y.A0G(2QL.A0E(2QL.A0U(r38, r37), Fv8.A0o()), iA03)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                            String str4 = c2376Laz.A01;
                            CallerContext callerContext = A05;
                            MI2 mi2 = MI2.SIZE_40;
                            EnumC4057MAc enumC4057MAc = EnumC4057MAc.ACTOR;
                            iIntValue = c2376Laz.A00.intValue();
                            if (iIntValue != 0) {
                                num2 = num4;
                            } else if (iIntValue != 1) {
                                num2 = num;
                            } else {
                                if (iIntValue == 2) {
                                    throw 18k.A1A();
                                }
                                num2 = 0Rv.A0u;
                            }
                            C5630Mt0 c5630Mt0 = new C5630Mt0();
                            c5630Mt0.A00 = num2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC1610L7d abstractC1610L7dA0M = C1836LHj.A00.A0M(r37);
                            long jA0d3 = 2J6.A0d(2);
                            arrayListA0z8.add(new FDSProfilePhoto(null, callerContext, r41, (C1836LHj) AbstractC1610L7d.A0D(abstractC1610L7dA0M, null, 1S9.A06(jA0d3), 1S9.A06(jA0d3), null, null), null, mi2, enumC4057MAc, c5630Mt0, null, str4, "", null, false));
                            arrayListA0z.add(new 2IP(r100, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                            i = i2;
                        }
                        r7.A00(new 2IP(Fv6.A0M(2QL.A03(r38), jA0C7), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(new 2JV(r76, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, true)), false));
                    } else {
                        str2 = c2430Lbr.A03;
                        if (str2 != null) {
                            CallerContext callerContext2 = A05;
                            MI2 mi3 = MI2.SIZE_40;
                            EnumC4057MAc enumC4057MAc2 = EnumC4057MAc.ACTOR;
                            str3 = c2430Lbr.A02;
                            if (str3 == null) {
                                str3 = "";
                            }
                            C5630Mt0 c5630Mt1 = new C5630Mt0();
                            c5630Mt1.A00 = num4;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r7.A00(new FDSProfilePhoto(null, callerContext2, r41, (C1836LHj) AbstractC1610L7d.A08(C1836LHj.A00, 1S9.A06(jA0C7)), null, mi3, enumC4057MAc2, c5630Mt1, null, str2, str3, null, false));
                        }
                    }
                    r15.A00(new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new LHX(Layout.Alignment.ALIGN_NORMAL, null, null, null, null, new C5072MgU(strA0I, null), str != null ? C5078Mgb.A00(str, null, num4) : null, null, MBF.ON_SURFACE, null, null, null, num, num4, false, true), r7), false));
                    2JV r86 = new 2JV(r87, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r92, (2JR) null, (5tT) null, (String) null, Fv3.A10(new C1834LHb(ady.A5t, EnumC4248MHx.SIZE_20, EnumC4250MHz.OUTLINE, 1js.A29, (L78) AbstractC1610L7d.A0A(l79, 1S9.A06(jA0C10)), true), r15), false);
                    long jA07 = 2ZT.A06(r131);
                    9A6 r6 = 9A6.A00();
                    r6.setColor(iA03);
                    r6.setCornerRadius(AbstractC1601L6u.A03(r9, 1, jA07));
                    2IP r35 = new 2IP(20Y.A02(r6, r38), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, AbstractC1601L6u.A0a(r86).A00, false);
                    C5087Mgl c5087Mgl = new C5087Mgl(strA0y, function1A0r);
                    C5621Msr c5621Msr = new C5621Msr(jA07);
                    C5622Mss c5622Mss = new C5622Mss();
                    c5622Mss.A00 = jA07;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z7.add(AbstractC4864Mcv.A00(null, null, c5087Mgl, c5621Msr, new C5022MfV(c5622Mss, null), r35, r131, "android.widget.Button", QJa.A00, null, false));
                    arrayListA0z2.add(new 2IP(r120, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                    arrayList = arrayListA0z2;
                    arrayList.add(new FDSText(1js.A2C, L78.A01(l79, 1S9.A06(jA0C2)), 5Hc.A0R, null, new C2496Ld7(null, null, r67, null, null, null, 0, 516095, 0L, false, false), c2430Lbr.A00));
                }
                return new 2IP(r98, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayList, false);
            }
            1Rt r46 = ANS.A0P(r38, jA0C3);
            ArrayList arrayListA0z9 = 001.A0z();
            Function0 function0 = A07;
            CallerContext callerContext3 = A05;
            C2937Lkz c2937Lkz = new C2937Lkz();
            c2937Lkz.A03 = list;
            c2937Lkz.A00 = i3;
            c2937Lkz.A02 = c2375Lay;
            c2937Lkz.A04 = function0;
            c2937Lkz.A01 = callerContext3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z9.add(c2937Lkz);
            r0 = new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false);
            arrayListA0z2.add(r0);
            String strA0I3 = 2ZT.A0I(r131, 2132037960);
            5Hc r47 = 5Hc.A0E;
            r67 = 2Qs.A02;
            num = 0Rv.A0C;
            C2496Ld7 c2496Ld8 = new C2496Ld7(null, null, r67, null, null, num, 0, 514047, 0L, false, false);
            l79 = L78.A00;
            arrayListA0z2.add(new FDSText(1js.A1h, (L78) AbstractC1610L7d.A04(l79, jA0C4, jA0C3).A0K(), r47, null, c2496Ld8, strA0I3));
            if (wvp != null) {
                arrayListA0z2.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A04(l79, jA0C4, jA0C5), 5Hc.A06, null, new C2496Ld7(null, null, r67, null, null, null, 0, 516095, 0L, false, false), charSequence));
            }
            if (c2430Lbr == null) {
                2JR r94 = 2JR.A03;
                1Rt r89 = ANS.A0P(Fv5.A0R(2H1.A02(r38), 189.0f), jA0C3);
                ArrayList arrayListA0z10 = 001.A0z();
                csz.A0n(r9);
                C1821LGn c1821LGn2 = new C1821LGn(r9);
                c1821LGn2.A00 = gZ6.A02;
                LH3.A09(A05, c1821LGn2, arrayListA0z10);
                arrayList = arrayListA0z2;
                arrayList.add(new 2IP(r89, (1S9) null, (1S9) null, (2JS) null, r92, r94, (5tT) null, (String) null, arrayListA0z10, false));
            } else {
                1Rt r121 = Fv6.A0c(Fv6.A0O(2H1.A02(r38), jA0C2), 1S9.A06(jA0C3), jA0C3);
                ArrayList arrayListA0z11 = 001.A0z();
                long jA08 = Fv5.A06(i3 - (r131.Fzs(jA0C2) * 2));
                strA0I = 2ZT.A0I(r131, 2132029360);
                str = c2430Lbr.A01;
                if (str == null) {
                    strA0y = Fv5.A0y(r131, strA0I, str, 2132037968);
                } else {
                    strA0y = Fv5.A0y(r131, strA0I, str, 2132037968);
                }
                1Rt r810 = 2H1.A0w(2H1.A0E(r38, jA08), 1S9.A06(jA0C8), 1S9.A06(jA0C8), 1S9.A06(jA0C9), 1S9.A06(jA0C8));
                1Rz r16 = Fv3.A0a();
                Float fA0d2 = 7Bs.A0d();
                1Rt r111 = 2QL.A0Q(r38, (1S9) null, fA0d2, fA0d2, (Float) null);
                r7 = Fv3.A0a();
                list2 = c2430Lbr.A04;
                if (list2.size() > 1) {
                    listA1S = QJb.A1S(list2, 4);
                    jA0C = 2J6.A0C();
                    long jA0d4 = 2J6.A0d(-2);
                    1Rt r77 = 2H1.A0q(r38, 1S9.A06(jA0d4), 1S9.A06(jA0d4), 1S9.A06(jA0d4));
                    arrayListA0z = 001.A0z();
                    csz.A0n(listA1S);
                    i = 0;
                    while (r17.hasNext()) {
                        i2 = i + 1;
                        if (i < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        C2376Laz c2376Laz2 = (C2376Laz) obj;
                        zA0q = 002.A0q(i, 3Bc.A09(listA1S));
                        1Rt r8 = Fv4.A0S(r38, jA0C);
                        if (zA0q) {
                            jA0d = ANS.A07();
                        } else {
                            jA0d = 2J6.A0d(-10);
                        }
                        1Rt r101 = Fv6.A0V(r8, jA0d);
                        ArrayList arrayListA0z12 = 001.A0z();
                        arrayListA0z12.add(new 2IP(AbstractC1601L6u.A0R(A04, 20Y.A0G(2QL.A0E(2QL.A0U(r38, r37), Fv8.A0o()), iA03)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                        String str5 = c2376Laz2.A01;
                        CallerContext callerContext4 = A05;
                        MI2 mi4 = MI2.SIZE_40;
                        EnumC4057MAc enumC4057MAc3 = EnumC4057MAc.ACTOR;
                        iIntValue = c2376Laz2.A00.intValue();
                        if (iIntValue != 0) {
                            num2 = num4;
                        } else if (iIntValue != 1) {
                            num2 = num;
                        } else {
                            if (iIntValue == 2) {
                                throw 18k.A1A();
                            }
                            num2 = 0Rv.A0u;
                        }
                        C5630Mt0 c5630Mt2 = new C5630Mt0();
                        c5630Mt2.A00 = num2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC1610L7d abstractC1610L7dA0M2 = C1836LHj.A00.A0M(r37);
                        long jA0d5 = 2J6.A0d(2);
                        arrayListA0z12.add(new FDSProfilePhoto(null, callerContext4, r41, (C1836LHj) AbstractC1610L7d.A0D(abstractC1610L7dA0M2, null, 1S9.A06(jA0d5), 1S9.A06(jA0d5), null, null), null, mi4, enumC4057MAc3, c5630Mt2, null, str5, "", null, false));
                        arrayListA0z.add(new 2IP(r101, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
                        i = i2;
                    }
                    r7.A00(new 2IP(Fv6.A0M(2QL.A03(r38), jA0C7), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(new 2JV(r77, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, true)), false));
                } else {
                    str2 = c2430Lbr.A03;
                    if (str2 != null) {
                        CallerContext callerContext5 = A05;
                        MI2 mi5 = MI2.SIZE_40;
                        EnumC4057MAc enumC4057MAc4 = EnumC4057MAc.ACTOR;
                        str3 = c2430Lbr.A02;
                        if (str3 == null) {
                            str3 = "";
                        }
                        C5630Mt0 c5630Mt3 = new C5630Mt0();
                        c5630Mt3.A00 = num4;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r7.A00(new FDSProfilePhoto(null, callerContext5, r41, (C1836LHj) AbstractC1610L7d.A08(C1836LHj.A00, 1S9.A06(jA0C7)), null, mi5, enumC4057MAc4, c5630Mt3, null, str2, str3, null, false));
                    }
                }
                if (str != null) {
                }
                r16.A00(new 2IP(r111, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new LHX(Layout.Alignment.ALIGN_NORMAL, null, null, null, null, new C5072MgU(strA0I, null), str != null ? C5078Mgb.A00(str, null, num4) : null, null, MBF.ON_SURFACE, null, null, null, num, num4, false, true), r7), false));
                2JV r811 = new 2JV(r810, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r92, (2JR) null, (5tT) null, (String) null, Fv3.A10(new C1834LHb(ady.A5t, EnumC4248MHx.SIZE_20, EnumC4250MHz.OUTLINE, 1js.A29, (L78) AbstractC1610L7d.A0A(l79, 1S9.A06(jA0C10)), true), r16), false);
                long jA09 = 2ZT.A06(r131);
                9A6 r10 = 9A6.A00();
                r10.setColor(iA03);
                r10.setCornerRadius(AbstractC1601L6u.A03(r9, 1, jA09));
                2IP r36 = new 2IP(20Y.A02(r10, r38), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, AbstractC1601L6u.A0a(r811).A00, false);
                C5087Mgl c5087Mgl2 = new C5087Mgl(strA0y, function1A0r);
                C5621Msr c5621Msr2 = new C5621Msr(jA09);
                C5622Mss c5622Mss2 = new C5622Mss();
                c5622Mss2.A00 = jA09;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z11.add(AbstractC4864Mcv.A00(null, null, c5087Mgl2, c5621Msr2, new C5022MfV(c5622Mss2, null), r36, r131, "android.widget.Button", QJa.A00, null, false));
                arrayListA0z2.add(new 2IP(r121, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
                arrayList = arrayListA0z2;
                arrayList.add(new FDSText(1js.A2C, L78.A01(l79, 1S9.A06(jA0C2)), 5Hc.A0R, null, new C2496Ld7(null, null, r67, null, null, null, 0, 516095, 0L, false, false), c2430Lbr.A00));
            }
            return new 2IP(r98, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayList, false);
        } catch (Throwable th) {
            r131.A07();
            throw th;
        }
    }
}
