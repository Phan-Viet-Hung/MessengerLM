package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3763LyM extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public CallerContext A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MQS A03;

    @Comparable(type = 12)
    @Prop(resType = iHq.A09)
    public 5nA A04;
    public 5nA A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 5nu A06;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09)
    public List A07;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0C;

    public C3763LyM() {
        super("FDSMultiSelectPatternRootComponent");
    }

    public static void A04(C5172MiB c5172MiB, MQS mqs, 1PS r4) {
        if (r4.A01 != null) {
            r4.A0R(new 2of(new Object[]{c5172MiB, mqs}, 0), C3763LyM.class, "updateState:FDSMultiSelectPatternRootComponent.updateDiff");
        }
    }

    public static final void A05(String str, List list) {
        if (str != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                it.next();
                throw 001.A0U("getType");
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:34:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:57:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x02dc  */
    public 1Jx A0x(1PS r49, int i, int i2) throws 0S4 {
        List listSingletonList;
        1Jx lhf;
        NYR nyrBhg;
        String id;
        String strBaQ;
        String name;
        NZU nzuB2q;
        NZU nzuB2q2;
        NUL nulAw9;
        NUK nukAJR;
        NZU nzuB2q3;
        C3804Lz1 c3804Lz1 = (C3804Lz1) Fv5.A0J(r49);
        FbUserSession fbUserSession = this.A01;
        5nu r13 = this.A06;
        MQS mqs = this.A03;
        CallerContext callerContext = this.A02;
        boolean z = this.A08;
        int i3 = this.A00;
        5nA r0 = this.A04;
        boolean z2 = this.A0A;
        boolean z3 = this.A0B;
        boolean z4 = this.A0C;
        boolean z5 = this.A09;
        List list = this.A07;
        58N r14 = c3804Lz1.A04;
        C5172MiB c5172MiB = c3804Lz1.A00;
        String str = c3804Lz1.A05;
        RrW rrW = c3804Lz1.A02;
        boolean z6 = c3804Lz1.A08;
        String str2 = c3804Lz1.A06;
        C4280MJd c4280MJd = c3804Lz1.A01;
        boolean z7 = c3804Lz1.A07;
        1Pz r1 = c3804Lz1.A03;
        csz.A0g(fbUserSession);
        csz.A0h(r13);
        csz.A0j(callerContext);
        csz.A0m(r0);
        csz.A0q(list, 14);
        Dhl.A1G(r14, c5172MiB);
        csz.A0q(str, 17);
        csz.A0q(str2, 20);
        csz.A0q(c4280MJd, 21);
        csz.A0q(r1, 23);
        c4280MJd.A00 = r49;
        if (mqs == null) {
            C1810LGc c1810LGc = new C1810LGc(r49);
            c1810LGc.A01 = ME2.A03;
            c1810LGc.A02 = ME9.GENERAL_ERROR;
            c1810LGc.A04 = r0;
            return c1810LGc.A0D(callerContext);
        }
        A05(str2, list);
        int i4 = r13.A02;
        Object obj = r13.A04;
        if (i4 == 0 || i4 == 1 || obj == null) {
            listSingletonList = null;
        } else {
            LHp lHp = (LHp) mqs;
            NUM numDUA = ((NUN) obj).DUA();
            if (numDUA == null || (nulAw9 = numDUA.Aw9()) == null || (nukAJR = nulAw9.AJR()) == null) {
                nyrBhg = null;
            } else {
                nyrBhg = nukAJR.Bhg();
                if (nyrBhg != null && (nzuB2q3 = nyrBhg.B2q()) != null) {
                    id = nzuB2q3.getId();
                }
                lHp.A0A = id;
                if (nyrBhg != null || (nzuB2q2 = nyrBhg.B2q()) == null) {
                    strBaQ = null;
                } else {
                    strBaQ = nzuB2q2.BaQ();
                }
                lHp.A09 = strBaQ;
                if (nyrBhg != null || (nzuB2q = nyrBhg.B2q()) == null) {
                    name = null;
                } else {
                    name = nzuB2q.getName();
                }
                lHp.A0B = name;
                PaginableList paginableListCno = nyrBhg != null ? nyrBhg.Cno() : null;
                String strA0M = r49.A0M(2132020715);
                MWQ mwq = new MWQ();
                mwq.A00 = strA0M;
                C4302MJz c4302MJz = new C4302MJz();
                c4302MJz.A00 = mwq;
                c4302MJz.A01 = paginableListCno;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                listSingletonList = Collections.singletonList(c4302MJz);
            }
            id = null;
            lHp.A0A = id;
            if (nyrBhg != null) {
                strBaQ = null;
            } else {
                strBaQ = null;
            }
            lHp.A09 = strBaQ;
            if (nyrBhg != null) {
                name = null;
            } else {
                name = null;
            }
            lHp.A0B = name;
            if (nyrBhg != null) {
            }
            String strA0M2 = r49.A0M(2132020715);
            MWQ mwq2 = new MWQ();
            mwq2.A00 = strA0M2;
            C4302MJz c4302MJz2 = new C4302MJz();
            c4302MJz2.A00 = mwq2;
            c4302MJz2.A01 = paginableListCno;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            listSingletonList = Collections.singletonList(c4302MJz2);
        }
        5nA r2 = r49.A0C(C3763LyM.class, "FDSMultiSelectPatternRootComponent", new Object[]{list}, 823540209);
        LH5 lh5 = new LH5("FDSMultiSelectPatternTabComponent");
        lh5.A01 = list;
        lh5.A00 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean zA00 = iNd.A00(listSingletonList);
        5nA r17 = r49.A0B(C3763LyM.class, "FDSMultiSelectPatternRootComponent", 1278281154);
        Integer num = c5172MiB.A01;
        5nA r16 = r49.A0C(C3763LyM.class, "FDSMultiSelectPatternRootComponent", new Object[]{mqs}, -1665316727);
        5nA r15 = r49.A0B(C3763LyM.class, "FDSMultiSelectPatternRootComponent", -1746790426);
        LHG lhg = new LHG("FDSMultiSelectPatternNavBarComponent");
        lhg.A00 = fbUserSession;
        lhg.A02 = mqs;
        lhg.A03 = r17;
        lhg.A08 = z;
        lhg.A01 = callerContext;
        lhg.A06 = num;
        lhg.A0B = z3;
        lhg.A09 = zA00;
        lhg.A0A = z5;
        lhg.A07 = str;
        lhg.A04 = r16;
        lhg.A05 = r15;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2590LfN c2590LfNA05 = r14.A05(r49, new C5732Mue(callerContext, c5172MiB, mqs, rrW, r49, r1, r13, str, str2, listSingletonList, list, i3, z6, z7), r13);
        c2590LfNA05.A01.A08 = AbstractC4863Mcu.A00(callerContext, r49).makeShallowCopy();
        C1810LGc c1810LGc2 = new C1810LGc(r49);
        c1810LGc2.A01 = ME2.A03;
        c1810LGc2.A02 = ME9.GENERAL_ERROR;
        c1810LGc2.A04 = r0;
        c2590LfNA05.A01.A07 = Fv7.A0O(c1810LGc2.A0D(callerContext));
        A05(str2, list);
        c2590LfNA05.A01.A06 = Fv7.A0O(mqs.A0C(r49).A0D(callerContext));
        LEF lef = new LEF(r49, r1, 0);
        C3748Ly7 c3748Ly7 = c2590LfNA05.A01;
        List listA0z = c3748Ly7.A0G;
        if (listA0z == Collections.EMPTY_LIST) {
            listA0z = 001.A0z();
            c3748Ly7.A0G = listA0z;
        }
        listA0z.add(lef);
        c2590LfNA05.A01.A0J = true;
        c2590LfNA05.A0g(100.0f);
        if (z2 || z3) {
            csz.A0q(mqs.A03, 0);
            boolean z8 = mqs.A07;
            5nA r18 = r49.A0B(C3763LyM.class, "FDSMultiSelectPatternRootComponent", 127252204);
            int iA00 = c5172MiB.A00();
            5nA r4 = r49.A0B(C3763LyM.class, "FDSMultiSelectPatternRootComponent", 1278281154);
            lhf = new LHF("FDSMultiSelectPatternCTAComponent");
            lhf.A01 = callerContext;
            lhf.A03 = mqs;
            lhf.A07 = z8;
            lhf.A04 = r18;
            lhf.A00 = iA00;
            lhf.A08 = z3;
            lhf.A09 = z4;
            lhf.A02 = c5172MiB;
            lhf.A05 = r4;
            lhf.A06 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            lhf = null;
        }
        if (z5 && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            1Nv r5 = new 1Nv();
            int size = View.MeasureSpec.getSize(i2);
            lhg.measure(r49, i, i2, r5);
            int i5 = size - r5.A00;
            if (lhf != null) {
                lhf.measure(r49, i, i2, r5);
                i5 -= r5.A00;
            }
            c2590LfNA05.A0z(i5);
        } else {
            c2590LfNA05.A0H();
        }
        3DF.A03(c2590LfNA05.A02, c2590LfNA05.A03);
        c2590LfNA05.A0B();
        C3748Ly7 c3748Ly8 = c2590LfNA05.A01;
        csz.A0a(c3748Ly8);
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0w = 18l.A0w(lhg);
        arrayListA0w.add(lh5);
        Fv6.A1a(c3748Ly8, lhf, arrayListA0w);
        if (!z6) {
            2JR r43 = 2JR.A03;
            1Rt r6 = Fv5.A0Q(AbstractC5343Mmn.A0F(1js.A1I, r49, r3), 100.0f);
            2ZX r7 = 2ZX.A02;
            1Rt r38 = 2QL.A0U(r6, r7);
            ArrayList arrayListA0z = 001.A0z();
            C1821LGn c1821LGn = new C1821LGn(r49);
            c1821LGn.A00 = gZ6.A02;
            c1821LGn.A01 = EnumC4155MDz.A04;
            c1821LGn.AAd(2JS.A04);
            c1821LGn.A0O(r7);
            LH3.A09(callerContext, c1821LGn, arrayListA0z);
            arrayListA0w.add(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r43, (5tT) null, (String) null, arrayListA0z, false));
        }
        return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3804Lz1();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02b4, code lost:
    
        if (r3.A03() != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02c1, code lost:
    
        if (X.csz.areEqual(X.QJb.A1Z(r3), r6.A0D) == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02c3, code lost:
    
        r3 = new X.DialogInterfaceOnClickListenerC5366MnC(r5, r4, 1);
        r2 = new X.Vv3(r4.AaF());
        r2.A0L(2132023761);
        r2.A03(2132023760);
        r2.A0G(r3, 2132023759);
        r2.A0F(r3, 2132023758);
        r2.A0E();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02ed, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02ee, code lost:
    
        X.LHn.class.isAssignableFrom(r5.A03.getClass());
        r5.A09();
        r4.finish();
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02ff, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object A11(X.5nA r16, java.lang.Object r17) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3763LyM.A11(X.5nA, java.lang.Object):java.lang.Object");
    }

    public void A14(1PS r9, 2vS r10) {
        C5172MiB c5172MiB;
        C3804Lz1 c3804Lz1 = (C3804Lz1) r10;
        MQS mqs = this.A03;
        csz.A0n(r9);
        Object objA03 = 190.A03(32900);
        boolean z = true;
        if (mqs == null || (c5172MiB = mqs.A05()) == null) {
            c5172MiB = new C5172MiB(RegularImmutableMap.A03, 0Rv.A00, null, true);
        }
        if (mqs != null && !mqs.A07) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        C4280MJd c4280MJd = new C4280MJd();
        c4280MJd.A00 = r9;
        if (mqs != null) {
            mqs.A04 = c4280MJd;
        }
        1Pz r1 = new 1Pz();
        c3804Lz1.A00 = c5172MiB;
        c3804Lz1.A05 = "";
        c3804Lz1.A02 = null;
        c3804Lz1.A08 = boolValueOf.booleanValue();
        c3804Lz1.A01 = c4280MJd;
        c3804Lz1.A06 = "";
        c3804Lz1.A07 = false;
        c3804Lz1.A04 = (58N) objA03;
        c3804Lz1.A03 = r1;
    }

    public boolean A15() {
        return true;
    }

    public boolean canMeasure() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A08), this.A02, this.A01, this.A03, Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B), this.A04, this.A06, Integer.valueOf(this.A00), Boolean.valueOf(this.A0C), this.A07};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
