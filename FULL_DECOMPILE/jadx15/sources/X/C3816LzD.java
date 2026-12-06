package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LzD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3816LzD extends 3DI {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public CallerContext A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C5172MiB A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MQS A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public RrW A04;

    @Comparable(type = 12)
    @Prop(resType = iHq.A09)
    public 5nA A05;

    @Comparable(type = 12)
    @Prop(resType = iHq.A09)
    public 5nA A06;

    @Comparable(type = 12)
    @Prop(resType = iHq.A09)
    public 5nA A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 1Pz A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 5nu A09;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A0A;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09)
    public List A0B;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0D;

    public C3816LzD() {
        super("FDSMultiSelectPatternSection");
    }

    public static final PaginableList A00(C5172MiB c5172MiB, RrW rrW, String str) {
        ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(rrW.list.size());
        DPY dpyA0V = 18l.A0V(rrW.list);
        while (dpyA0V.hasNext()) {
            Object next = dpyA0V.next();
            csz.A0p(next);
            C4716MaT c4716MaTA00 = LHp.A00(((NUJ) next).ADY());
            Boolean bool = (Boolean) c5172MiB.A00.get(c4716MaTA00);
            boolean z = bool == null ? c5172MiB.A01.intValue() == 1 : bool.booleanValue();
            C2416Lbd c2416Lbd = new C2416Lbd();
            c2416Lbd.A00 = c4716MaTA00;
            c2416Lbd.A02 = str;
            c2416Lbd.A01 = next;
            c2416Lbd.A03 = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            builderBuilderWithExpectedSize.add(c2416Lbd);
        }
        return PaginableList.withMetadata(builderBuilderWithExpectedSize.build(), rrW);
    }

    public static void A01(1Jx r0, 2CX r1, 2kY r2) {
        r2.A05(r0);
        r1.A01(r2.A03());
    }

    public static final boolean A04(MQS mqs, 5nA r3) {
        LHp lHp = (LHp) mqs;
        return (lHp.A0E.getValue() == null || r3 == null || lHp.A0E.getValue() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0169  */
    /* JADX WARN: Code duplicated, block: B:43:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x021b  */
    /* JADX WARN: Code duplicated, block: B:48:0x022e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0236  */
    /* JADX WARN: Code duplicated, block: B:51:0x0295 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0297  */
    /* JADX WARN: Code duplicated, block: B:57:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x0360  */
    /* JADX WARN: Code duplicated, block: B:88:0x0386  */
    /* JADX WARN: Code duplicated, block: B:90:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:93:0x042a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0434  */
    /* JADX WARN: Code duplicated, block: B:99:0x043e  */
    public 2CY A0H(2Ae r39) {
        LH6 lh6;
        LHC lhc;
        int i;
        1Jx r14;
        2kY r1;
        C3269LqL c3269LqL;
        int i2;
        2CX r2;
        boolean zA00;
        1Jx r7;
        Tnn idl;
        List list;
        RrW rrW;
        Tnf tnf;
        boolean z;
        1Jx r8;
        C1826LGs c1826LGs;
        String quantityString;
        1QV r0;
        1QV r3;
        1QV r4;
        2kY r9;
        2IP r5;
        C3773LyW c3773LyW = (C3773LyW) ((3DI) this).A03;
        QN9 qn9 = this.A09;
        CallerContext callerContext = this.A01;
        MQS mqs = this.A03;
        C5172MiB c5172MiB = this.A02;
        List<C4302MJz> list2 = this.A0B;
        5nA r6 = this.A06;
        5nA r10 = this.A05;
        boolean z2 = this.A0D;
        int i3 = this.A00;
        1Pz r11 = this.A08;
        String str = this.A0A;
        RrW rrW2 = this.A04;
        5nA r12 = this.A07;
        C4351MLy c4351MLy = c3773LyW.A00;
        csz.A0q(r39, 0);
        4HW.A1H(2, callerContext, mqs, c5172MiB);
        csz.A0d(r11);
        csz.A0q(c4351MLy, 15);
        c4351MLy.A01 = r6;
        c4351MLy.A00 = r10;
        Context context = ((1PS) r39).A0B;
        2CX r13 = new 2CX();
        LHp lHp = (LHp) ((AbstractC1838LHq) mqs);
        csz.A0q(context, 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) context.getString(2132021007));
        if (lHp.A07 == 0Rv.A0C) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) context.getString(2132021008));
        }
        spannableStringBuilder.append((CharSequence) " ");
        String string = context.getString(2132021002);
        C3889M2d c3889M2d = new C3889M2d(context, lHp);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(c3889M2d, length, spannableStringBuilder.length(), 33);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1829LGv c1829LGv = new C1829LGv(r39);
        c1829LGv.A00 = EnumC4090MBk.LEVEL_4;
        c1829LGv.A07 = "";
        c1829LGv.A06 = spannableStringBuilder;
        LH3.A08(c1829LGv).A15(((LH3) c1829LGv).A03.A03(20.0f));
        c1829LGv.A0L(2J8.A05, 16.0f);
        c1829LGv.A0L(2J8.A0A, 10.0f);
        1Jx r20 = c1829LGv.A0D(callerContext);
        if (i3 <= 0 || c5172MiB.A00() != i3) {
            lh6 = null;
        } else {
            String string2 = context.getString(2132023771);
            String string3 = context.getString(2132023770);
            C2365Lao c2365Lao = new C2365Lao();
            c2365Lao.A01 = string2;
            c2365Lao.A00 = string3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lh6 = new LH6("FDSPeoplePickerPatternLimitInfoComponent");
            lh6.A00 = callerContext;
            lh6.A01 = c2365Lao;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (r12 == null || !A04(mqs, r12)) {
            lhc = null;
        } else {
            C6610NOh c6610NOhA03 = C6610NOh.A03(r12, 107);
            C6610NOh c6610NOhA04 = C6610NOh.A03(r39, 108);
            lhc = new LHC("FDSMultiSelectPatternSearchBarComponent");
            lhc.A00 = mqs;
            lhc.A03 = c6610NOhA03;
            lhc.A04 = z2;
            lhc.A01 = r11;
            lhc.A02 = c6610NOhA04;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        MK0 mk0 = mqs.A03;
        csz.A0h(mk0);
        if (lHp.A0A == null && !lHp.A0H) {
            ArrayList arrayListA02 = lHp.A05().A02();
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = arrayListA02.iterator();
            while (it.hasNext()) {
                C4716MaT.A00(arrayListA0z, it);
            }
            boolean z3 = !csz.areEqual(QJb.A1Z(arrayListA0z), lHp.A0D);
            lHp.A0H = z3;
            i = z3 ? 2132021012 : 2132038786;
        }
        String strA0x = 4HW.A0x(context, Integer.valueOf(lHp.A05().A00()), i);
        boolean z4 = false;
        if ((mk0 instanceof LHo) && ((LHo) mk0).A00) {
            z4 = true;
        }
        1Jx c2988Llo = new C2988Llo();
        c2988Llo.A01 = c5172MiB;
        c2988Llo.A04 = strA0x;
        c2988Llo.A00 = callerContext;
        c2988Llo.A02 = c4351MLy;
        c2988Llo.A03 = r39;
        c2988Llo.A05 = z4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean zA01 = AbstractC4863Mcu.A01(str);
        if (r20 == null || !zA01) {
            r14 = null;
        } else {
            2kY r18 = 2kX.A00(r39);
            r18.A07("ACTION_CELLS_SECTION");
            r14 = null;
            A01(new 2IP(Fv6.A0S(AbstractC5343Mmn.A0F(1js.A2N, r39, 1Rt.A02), 2J6.A0c(10.0f)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r20), false), r13, r18);
        }
        if (!iNd.A00(list2)) {
            if (lh6 != null) {
                r1 = 2kX.A00(r39);
                r1.A07("SEARCH_SECTION");
                c3269LqL = new C3269LqL();
                c3269LqL.A01 = r14;
            }
            if (!AbstractC4863Mcu.A01(str)) {
                if (rrW2 == null) {
                    r9 = 2kX.A00(r39);
                    r9.A07("SEARCH_RESULTS_LOADING_SECTION");
                    r5 = AbstractC4863Mcu.A00(callerContext, r39);
                } else if (rrW2.list.isEmpty()) {
                    r9 = 2kX.A00(r39);
                    r9.A07("SEARCH_RESULTS_EMPTY_SECTION");
                    20X r15 = 1Rt.A02;
                    69D r16 = 69D.A0f;
                    1Rt r17 = 2H1.A0l(r15, AbstractC1603L6w.A0W(4MF.A01(r39), r16), AbstractC1603L6w.A0W(4MF.A01(r39), r16));
                    ArrayList arrayListA0z2 = 001.A0z();
                    C1826LGs c1826LGs2 = new C1826LGs(r39);
                    c1826LGs2.A06 = 4HW.A0x(context, str, 2132023765);
                    AbstractC5347Mmr.A0W(1js.A2C, c1826LGs2, AbstractC5347Mmr.A0K(c1826LGs2, MEL.BODY3));
                    c1826LGs2.A05 = true;
                    LH3.A09(callerContext, c1826LGs2, arrayListA0z2);
                    r5 = new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                } else {
                    int size = rrW2.list.size();
                    2kY r19 = 2kX.A00(r39);
                    1Rt r25 = 20Y.A0f(2H1.A0l(1Rt.A02, AbstractC1603L6w.A0W(4MF.A01(r39), 69D.A0f), Fv6.A0o()), false);
                    ArrayList arrayListA0z3 = 001.A0z();
                    c1826LGs = new C1826LGs(r39);
                    quantityString = context.getResources().getQuantityString(2131886201, size, Integer.valueOf(size), str);
                    if (quantityString == null) {
                        ((AbstractC5347Mmr) c1826LGs).A00 = true;
                    }
                    c1826LGs.A06 = quantityString;
                    c1826LGs.A03 = MEL.HEADLINE3_EMPHASIZED;
                    c1826LGs.A0T(true);
                    c1826LGs.A0U(true);
                    LH3.A09(callerContext, c1826LGs, arrayListA0z3);
                    A01(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), r13, r19);
                    idl = new Tnn();
                    ((3DI) idl).A07 = "SEARCH_RESULTS_SECTION";
                    idl.A0F = T2w.A04;
                    idl.A06 = A00(c5172MiB, rrW2, str);
                    idl.A09 = 61V.A08(r39, C3816LzD.class, "FDSMultiSelectPatternSection");
                    idl.A08 = 61V.A09(r39, C3816LzD.class, "FDSMultiSelectPatternSection");
                    idl.A0B = 61V.A0A(r39, C3816LzD.class, "FDSMultiSelectPatternSection");
                    list = r13.A00.A00;
                    r0 = idl.A0E;
                    if (r0 == null) {
                        r0 = Tnn.A04(idl, r39);
                    }
                    idl.A0E = r0;
                    r3 = idl.A0C;
                    if (r3 == null) {
                        r3 = Tnn.A00(idl, r39);
                    }
                    idl.A0C = r3;
                    r4 = idl.A0D;
                    if (r4 == null) {
                        r4 = Tnn.A01(idl, r39);
                    }
                    idl.A0D = r4;
                    list.add(idl);
                }
                A01(r5, r13, r9);
            } else if (qn9 != null) {
                i2 = ((5nu) qn9).A02;
                r2 = new 2CX();
                if (i2 != 0 && i2 != 1) {
                    zA00 = iNd.A00(list2);
                    if (i2 != 2) {
                        if (!zA00 && (r8 = mqs.A0C(r39).A0D(callerContext)) != null) {
                            A01(r8, r13, 2kX.A00(r39));
                        }
                    } else if (!zA00 && (r7 = mqs.A0C(r39).A0D(callerContext)) != null) {
                        A01(r7, r13, 2kX.A00(r39));
                    }
                    boolean zA04 = A04(mqs, r12);
                    if (list2 != null) {
                        boolean z5 = true;
                        for (C4302MJz c4302MJz : list2) {
                            rrW = c4302MJz.A01;
                            if (rrW == null && !rrW.list.isEmpty()) {
                                MWQ mwq = c4302MJz.A00;
                                if (mwq != null) {
                                    2kY r110 = 2kX.A00(r39);
                                    20X r27 = 1Rt.A02;
                                    ArrayList arrayListA0z4 = 001.A0z();
                                    String str2 = mwq.A00;
                                    if (z5) {
                                        z = zA04;
                                    }
                                    C2750Lhy c2750Lhy = new C2750Lhy();
                                    c2750Lhy.A00 = callerContext;
                                    c2750Lhy.A02 = z;
                                    c2750Lhy.A01 = str2;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z4.add(c2750Lhy);
                                    A01(new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false), r2, r110);
                                }
                                if (QN9.class.isAssignableFrom(qn9.getClass())) {
                                    tnf = new Tnf();
                                    tnf.A04 = qn9;
                                    tnf.A01 = 61V.A05(1K0.A02, r39, C3816LzD.class, "FDSMultiSelectPatternSection", new Object[]{A00(c5172MiB, rrW, str)}, 630291627);
                                } else {
                                    tnf = null;
                                }
                                r2.A01(tnf);
                                z5 = false;
                            }
                        }
                    }
                    idl = new iDl();
                    ((3DI) idl).A07 = "MAIN_CONTENT";
                    ((iDl) idl).A00 = r2.A00;
                    list = r13.A00.A00;
                    list.add(idl);
                }
            }
            return r13.A00;
        }
        r1 = 2kX.A00(r39);
        r1.A07("SEARCH_SECTION");
        if (zA01) {
            r14 = c2988Llo;
        }
        c3269LqL = new C3269LqL();
        c3269LqL.A01 = lhc;
        c3269LqL.A00 = lh6;
        c3269LqL.A02 = r14;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1.A05(c3269LqL);
        r1.A01.A02 = true;
        r13.A01(r1.A03());
        if (!AbstractC4863Mcu.A01(str)) {
            if (rrW2 == null) {
                r9 = 2kX.A00(r39);
                r9.A07("SEARCH_RESULTS_LOADING_SECTION");
                r5 = AbstractC4863Mcu.A00(callerContext, r39);
            } else if (rrW2.list.isEmpty()) {
                r9 = 2kX.A00(r39);
                r9.A07("SEARCH_RESULTS_EMPTY_SECTION");
                20X r111 = 1Rt.A02;
                69D r112 = 69D.A0f;
                1Rt r113 = 2H1.A0l(r111, AbstractC1603L6w.A0W(4MF.A01(r39), r112), AbstractC1603L6w.A0W(4MF.A01(r39), r112));
                ArrayList arrayListA0z5 = 001.A0z();
                C1826LGs c1826LGs3 = new C1826LGs(r39);
                c1826LGs3.A06 = 4HW.A0x(context, str, 2132023765);
                AbstractC5347Mmr.A0W(1js.A2C, c1826LGs3, AbstractC5347Mmr.A0K(c1826LGs3, MEL.BODY3));
                c1826LGs3.A05 = true;
                LH3.A09(callerContext, c1826LGs3, arrayListA0z5);
                r5 = new 2IP(r113, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
            } else {
                int size2 = rrW2.list.size();
                2kY r114 = 2kX.A00(r39);
                1Rt r26 = 20Y.A0f(2H1.A0l(1Rt.A02, AbstractC1603L6w.A0W(4MF.A01(r39), 69D.A0f), Fv6.A0o()), false);
                ArrayList arrayListA0z6 = 001.A0z();
                c1826LGs = new C1826LGs(r39);
                quantityString = context.getResources().getQuantityString(2131886201, size2, Integer.valueOf(size2), str);
                if (quantityString == null) {
                    ((AbstractC5347Mmr) c1826LGs).A00 = true;
                }
                c1826LGs.A06 = quantityString;
                c1826LGs.A03 = MEL.HEADLINE3_EMPHASIZED;
                c1826LGs.A0T(true);
                c1826LGs.A0U(true);
                LH3.A09(callerContext, c1826LGs, arrayListA0z6);
                A01(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false), r13, r114);
                idl = new Tnn();
                ((3DI) idl).A07 = "SEARCH_RESULTS_SECTION";
                idl.A0F = T2w.A04;
                idl.A06 = A00(c5172MiB, rrW2, str);
                idl.A09 = 61V.A08(r39, C3816LzD.class, "FDSMultiSelectPatternSection");
                idl.A08 = 61V.A09(r39, C3816LzD.class, "FDSMultiSelectPatternSection");
                idl.A0B = 61V.A0A(r39, C3816LzD.class, "FDSMultiSelectPatternSection");
                list = r13.A00.A00;
                r0 = idl.A0E;
                if (r0 == null) {
                    r0 = Tnn.A04(idl, r39);
                }
                idl.A0E = r0;
                r3 = idl.A0C;
                if (r3 == null) {
                    r3 = Tnn.A00(idl, r39);
                }
                idl.A0C = r3;
                r4 = idl.A0D;
                if (r4 == null) {
                    r4 = Tnn.A01(idl, r39);
                }
                idl.A0D = r4;
                list.add(idl);
            }
            A01(r5, r13, r9);
        } else if (qn9 != null) {
            i2 = ((5nu) qn9).A02;
            r2 = new 2CX();
            if (i2 != 0) {
                zA00 = iNd.A00(list2);
                if (i2 != 2) {
                    if (!zA00) {
                        A01(r8, r13, 2kX.A00(r39));
                    }
                } else if (!zA00) {
                    A01(r7, r13, 2kX.A00(r39));
                }
                boolean zA05 = A04(mqs, r12);
                if (list2 != null) {
                    boolean z6 = true;
                    while (r13.hasNext()) {
                        rrW = c4302MJz.A01;
                        if (rrW == null) {
                        }
                    }
                }
                idl = new iDl();
                ((3DI) idl).A07 = "MAIN_CONTENT";
                ((iDl) idl).A00 = r2.A00;
                list = r13.A00.A00;
                list.add(idl);
            }
        }
        return r13.A00;
    }

    public Object A0I(5nA r21, Object obj) {
        boolean zEqual;
        CharSequence charSequence;
        int length;
        int i;
        switch (r21.A01) {
            case 239257522:
                1K1 r0 = r21.A00;
                C3816LzD c3816LzD = r0.A01;
                1PS r9 = r0.A00;
                C2416Lbd c2416Lbd = (C2416Lbd) ((2lE) obj).A01;
                C3816LzD c3816LzD2 = c3816LzD;
                C3773LyW c3773LyW = (C3773LyW) ((3DI) this).A03;
                MQS mqs = c3816LzD2.A03;
                CallerContext callerContext = c3816LzD2.A01;
                String str = c3816LzD2.A0A;
                C4351MLy c4351MLy = c3773LyW.A00;
                HqD.A1P(r9, mqs, callerContext, c4351MLy);
                csz.A0j(c2416Lbd);
                Object obj2 = c2416Lbd.A01;
                csz.A0q(obj2, 1);
                NUJ nuj = (NUJ) obj2;
                C4716MaT c4716MaTA00 = LHp.A00(nuj.ADY());
                C4716MaT c4716MaTA01 = LHp.A00(nuj.ADY());
                C5035Mfm c5035Mfm = new C5035Mfm();
                if (c4716MaTA01.A06) {
                    SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(c4716MaTA01.A00);
                    Drawable drawableA03 = ((2KU) 195.A02(98842)).A03(2132476279, Fv5.A01(c4716MaTA01.A05 ? 1js.A01 : 1js.A2C, r9));
                    charSequence = spannableStringBuilderA0A;
                    if (drawableA03 != null) {
                        if (1tf.A01(((1tf) 195.A02(131081)).A00) && 1tf.A00(spannableStringBuilderA0A.subSequence(0, spannableStringBuilderA0A.length()).toString()) == 0) {
                            length = 0;
                            i = -1;
                        } else {
                            length = spannableStringBuilderA0A.length();
                            i = 0;
                        }
                        drawableA03.setBounds(0, 0, drawableA03.getIntrinsicWidth(), drawableA03.getIntrinsicHeight());
                        spannableStringBuilderA0A.insert(length, i == 0 ? "." : " ").insert(length, (CharSequence) (i == 0 ? " " : ".")).setSpan(new BqV(drawableA03, 2), length + 1 + i, length + 2 + i, 17);
                        charSequence = spannableStringBuilderA0A;
                    }
                } else {
                    charSequence = c4716MaTA01.A00;
                }
                csz.A0q(charSequence, 0);
                c5035Mfm.A02 = charSequence;
                c5035Mfm.A03 = c4716MaTA01.A05;
                String str2 = c4716MaTA01.A02;
                if (str2 != null) {
                    LI4 li4 = new LI4();
                    li4.A02 = str2;
                    li4.A00 = 1;
                    c5035Mfm.A01 = li4;
                }
                EnumC4154MDx enumC4154MDx = c4716MaTA00.A01 == 0Rv.A00 ? EnumC4154MDx.A02 : EnumC4154MDx.A03;
                LI1 li1 = new LI1(r9);
                li1.A0V(c4716MaTA00.A04);
                li1.A0P("FDS_PROFILE_PHOTO_AX_LABEL_FIX_ME");
                csz.A0n(enumC4154MDx);
                li1.A09 = enumC4154MDx;
                ((AbstractC1831LGx) li1).A02 = EnumC4133MDc.SIZE_40.sizeDip;
                li1.A0A = null;
                c5035Mfm.A00 = new MWK(li1);
                LHp.A00(nuj.ADY());
                if (c5035Mfm.equals(C5035Mfm.A04)) {
                    return 2ks.A00();
                }
                2kr r2 = new 2kr();
                C3371Lrz c3371Lrz = new C3371Lrz();
                c3371Lrz.A03 = c2416Lbd;
                c3371Lrz.A02 = c5035Mfm;
                c3371Lrz.A00 = callerContext;
                c3371Lrz.A01 = mqs;
                c3371Lrz.A04 = c4351MLy;
                c3371Lrz.A05 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r2.A00 = c3371Lrz;
                return new 2ks(r2);
            case 630291627:
                1K1 r1 = r21.A00;
                C3816LzD c3816LzD3 = r1.A01;
                2Ae r5 = r1.A00;
                GqY gqY = ((H6M) obj).A01;
                RrW rrW = (RrW) r21.A03[0];
                QN9 qn9 = c3816LzD3.A09;
                Fv6.A1X(r5, qn9, gqY);
                2CX r4 = new 2CX();
                if (gqY == GqY.A03) {
                    Tnn tnn = new Tnn();
                    tnn.A0F = QN9.class.isAssignableFrom(qn9.getClass()) ? UnD.A00(qn9) : ((5nu) qn9).A00 == 3 ? T2w.A01 : T2w.A03;
                    tnn.A06 = rrW;
                    tnn.A09 = 61V.A08(r5, C3816LzD.class, "FDSMultiSelectPatternSection");
                    tnn.A08 = 61V.A09(r5, C3816LzD.class, "FDSMultiSelectPatternSection");
                    tnn.A0B = 61V.A0A(r5, C3816LzD.class, "FDSMultiSelectPatternSection");
                    1QV r3 = tnn.A0E;
                    if (r3 == null) {
                        r3 = Tnn.A04(tnn, r5);
                    }
                    tnn.A0E = r3;
                    1QV r6 = tnn.A0C;
                    if (r6 == null) {
                        r6 = Tnn.A00(tnn, r5);
                    }
                    tnn.A0C = r6;
                    1QV r7 = tnn.A0D;
                    if (r7 == null) {
                        r7 = Tnn.A01(tnn, r5);
                    }
                    tnn.A0D = r7;
                    r4.A01(tnn);
                }
                return r4.A00;
            case 851046848:
                4Zn r8 = (4Zn) obj;
                C3816LzD c3816LzD4 = r21.A00.A01;
                C2416Lbd c2416Lbd2 = (C2416Lbd) r8.A01;
                C2416Lbd c2416Lbd3 = (C2416Lbd) r8.A00;
                boolean z = c3816LzD4.A0C;
                csz.A0f(c2416Lbd2);
                csz.A0g(c2416Lbd3);
                zEqual = false;
                if (!z && Objects.equal(c2416Lbd2.A00, c2416Lbd3.A00) && c2416Lbd2.A03 == c2416Lbd3.A03 && Objects.equal(c2416Lbd2.A02, c2416Lbd3.A02)) {
                    zEqual = true;
                }
                break;
            case 947264300:
                2l1 r10 = (2l1) obj;
                C2416Lbd c2416Lbd4 = (C2416Lbd) r10.A01;
                C2416Lbd c2416Lbd5 = (C2416Lbd) r10.A00;
                csz.A0o(c2416Lbd4);
                csz.A0f(c2416Lbd5);
                zEqual = Objects.equal(c2416Lbd4.A00, c2416Lbd5.A00);
                break;
            case 1760039696:
                1K1 r11 = r21.A00;
                C3816LzD c3816LzD5 = r11.A01;
                1PS r12 = r11.A00;
                boolean z2 = ((1R5) obj).A01;
                1Pz r13 = c3816LzD5.A08;
                csz.A0o(r13);
                if (z2) {
                    APp.A09(r12, r13);
                    return null;
                }
            default:
                return null;
        }
        return Boolean.valueOf(zEqual);
    }

    public void A0M(2vS r2, 2vS r3) {
        ((C3773LyW) r3).A00 = ((C3773LyW) r2).A00;
    }

    public void A0S(2Ae r4) {
        C3773LyW c3773LyW = (C3773LyW) ((3DI) this).A03;
        5nA r1 = this.A06;
        C4351MLy c4351MLy = new C4351MLy();
        c4351MLy.A01 = r1;
        c3773LyW.A00 = c4351MLy;
    }

    public /* bridge */ /* synthetic */ 2vS A0b() {
        return new C3773LyW();
    }

    public boolean A0f(3DI r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3816LzD c3816LzD = (C3816LzD) r5;
                CallerContext callerContext = this.A01;
                CallerContext callerContext2 = c3816LzD.A01;
                if (callerContext != null) {
                    if (callerContext.equals(callerContext2)) {
                    }
                } else if (callerContext2 != null) {
                    return false;
                }
                5nA r1 = this.A05;
                5nA r0 = c3816LzD.A05;
                if (r1 != null) {
                    if (!r1.A01(r0)) {
                        return false;
                    }
                } else if (r0 != null) {
                    return false;
                }
                C5172MiB c5172MiB = this.A02;
                C5172MiB c5172MiB2 = c3816LzD.A02;
                if (c5172MiB != null) {
                    if (!c5172MiB.equals(c5172MiB2)) {
                        return false;
                    }
                } else if (c5172MiB2 != null) {
                    return false;
                }
                if (this.A0C == c3816LzD.A0C) {
                    MQS mqs = this.A03;
                    MQS mqs2 = c3816LzD.A03;
                    if (mqs != null) {
                        if (!mqs.equals(mqs2)) {
                            return false;
                        }
                    } else if (mqs2 != null) {
                        return false;
                    }
                    if (this.A0D == c3816LzD.A0D) {
                        5nu r2 = this.A09;
                        5nu r3 = c3816LzD.A09;
                        if (r2 != null) {
                            if (!r2.equals(r3)) {
                                return false;
                            }
                        } else if (r3 != null) {
                            return false;
                        }
                        5nA r4 = this.A06;
                        5nA r6 = c3816LzD.A06;
                        if (r4 != null) {
                            if (!r4.A01(r6)) {
                                return false;
                            }
                        } else if (r6 != null) {
                            return false;
                        }
                        1Pz r7 = this.A08;
                        1Pz r8 = c3816LzD.A08;
                        if (r7 != null) {
                            if (!r7.equals(r8)) {
                                return false;
                            }
                        } else if (r8 != null) {
                            return false;
                        }
                        String str = this.A0A;
                        String str2 = c3816LzD.A0A;
                        if (str != null) {
                            if (!str.equals(str2)) {
                                return false;
                            }
                        } else if (str2 != null) {
                            return false;
                        }
                        RrW rrW = this.A04;
                        RrW rrW2 = c3816LzD.A04;
                        if (rrW != null) {
                            if (!rrW.equals(rrW2)) {
                                return false;
                            }
                        } else if (rrW2 != null) {
                            return false;
                        }
                        5nA r9 = this.A07;
                        5nA r10 = c3816LzD.A07;
                        if (r9 != null) {
                            if (!r9.A01(r10)) {
                                return false;
                            }
                        } else if (r10 != null) {
                            return false;
                        }
                        List list = this.A0B;
                        List list2 = c3816LzD.A0B;
                        if (list != null) {
                            if (!list.equals(list2)) {
                                return false;
                            }
                        } else if (list2 != null) {
                            return false;
                        }
                        if (this.A00 != c3816LzD.A00) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
