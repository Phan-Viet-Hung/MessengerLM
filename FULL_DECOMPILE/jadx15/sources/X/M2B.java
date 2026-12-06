package X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.patterns.multiselect.FDSMultiSelectPatternActivity;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2B extends V7p {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ViewerContext A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public CallerContext A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A08;
    public M2C A09;

    public static final C3763LyM A00(5FR r18, 5nu r19, @Prop ViewerContext viewerContext, @Prop int i, @Prop CallerContext callerContext, @Prop boolean z, @Prop boolean z2, @Prop boolean z3, @Prop boolean z4, @Prop boolean z5, @Prop int i2, ImmutableList immutableList) {
        ImmutableList immutableListOf;
        5nu r6 = r19;
        csz.A0f(viewerContext);
        csz.A0q(callerContext, 4);
        csz.A0q(immutableList, 11);
        MQS mqs = (MQS) 001.A0W(AbstractC4586MVl.A01, i);
        if (mqs == null) {
            mqs = null;
        }
        if (r19 != null) {
            try {
                csz.A0t(r6.A04, 4HV.A00(54));
                if (mqs != null) {
                    immutableListOf = ImmutableList.of();
                }
            } catch (Exception unused) {
            }
            if (!immutableListOf.equals(immutableList) && r18.A01 != null) {
                r18.A0T(Fv6.A0I(immutableListOf, 0), "updateState:FDSMultiSelectPatternSurface.setTabItems");
            }
            FbUserSession fbUserSessionA0L = 18m.A0E().A0L(viewerContext);
            C3763LyM c3763LyM = new C3763LyM();
            C2567Leq c2567Leq = new C2567Leq(c3763LyM, r18, 0);
            String[] strArr = {"allowSelectAll", "callerContext", "fbUserSession", "implementation", "isBottomSheet", "isCancelable", "isSkippable", "refreshSurfaceHandler", "response", "selectionLimit", "showExplicitSkip", "tabItems"};
            c2567Leq.A03 = strArr;
            BitSet bitSetA0y = Fv3.A0y(12);
            c2567Leq.A02 = bitSetA0y;
            c2567Leq.A00 = c3763LyM;
            c2567Leq.A01 = r18;
            bitSetA0y.clear();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c3763LyM.A01 = fbUserSessionA0L;
            bitSetA0y.set(2);
            c3763LyM.A08 = z;
            bitSetA0y.set(0);
            c3763LyM.A0A = z2;
            bitSetA0y.set(5);
            c3763LyM.A0B = z3;
            bitSetA0y.set(6);
            c3763LyM.A0C = z4;
            bitSetA0y.set(10);
            c3763LyM.A09 = z5;
            bitSetA0y.set(4);
            c3763LyM.A00 = i2;
            bitSetA0y.set(9);
            c3763LyM.A02 = callerContext;
            bitSetA0y.set(1);
            c3763LyM.A03 = mqs;
            bitSetA0y.set(3);
            c3763LyM.A06 = r6;
            bitSetA0y.set(8);
            1K0 r8 = 1K0.A03;
            V7p v7p = r18.A01;
            c3763LyM.A04 = new 5nA(new 1K1(r18, v7p), r8, (Object[]) null, -908682810);
            bitSetA0y.set(7);
            c3763LyM.A05 = new 5nA(new 1K1(r18, v7p), r8, (Object[]) null, -1000886036);
            c3763LyM.A07 = immutableListOf;
            7Bs.A1F(c2567Leq, bitSetA0y, strArr, 11, 12);
            return c2567Leq.A00;
        }
        r6 = QN9.A00();
        immutableListOf = ImmutableList.of();
        if (!immutableListOf.equals(immutableList)) {
            r18.A0T(Fv6.A0I(immutableListOf, 0), "updateState:FDSMultiSelectPatternSurface.setTabItems");
        }
        FbUserSession fbUserSessionA0L2 = 18m.A0E().A0L(viewerContext);
        C3763LyM c3763LyM2 = new C3763LyM();
        C2567Leq c2567Leq2 = new C2567Leq(c3763LyM2, r18, 0);
        String[] strArr2 = {"allowSelectAll", "callerContext", "fbUserSession", "implementation", "isBottomSheet", "isCancelable", "isSkippable", "refreshSurfaceHandler", "response", "selectionLimit", "showExplicitSkip", "tabItems"};
        c2567Leq2.A03 = strArr2;
        BitSet bitSetA0y2 = Fv3.A0y(12);
        c2567Leq2.A02 = bitSetA0y2;
        c2567Leq2.A00 = c3763LyM2;
        c2567Leq2.A01 = r18;
        bitSetA0y2.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3763LyM2.A01 = fbUserSessionA0L2;
        bitSetA0y2.set(2);
        c3763LyM2.A08 = z;
        bitSetA0y2.set(0);
        c3763LyM2.A0A = z2;
        bitSetA0y2.set(5);
        c3763LyM2.A0B = z3;
        bitSetA0y2.set(6);
        c3763LyM2.A0C = z4;
        bitSetA0y2.set(10);
        c3763LyM2.A09 = z5;
        bitSetA0y2.set(4);
        c3763LyM2.A00 = i2;
        bitSetA0y2.set(9);
        c3763LyM2.A02 = callerContext;
        bitSetA0y2.set(1);
        c3763LyM2.A03 = mqs;
        bitSetA0y2.set(3);
        c3763LyM2.A06 = r6;
        bitSetA0y2.set(8);
        1K0 r9 = 1K0.A03;
        V7p v7p2 = r18.A01;
        c3763LyM2.A04 = new 5nA(new 1K1(r18, v7p2), r9, (Object[]) null, -908682810);
        bitSetA0y2.set(7);
        c3763LyM2.A05 = new 5nA(new 1K1(r18, v7p2), r9, (Object[]) null, -1000886036);
        c3763LyM2.A07 = immutableListOf;
        7Bs.A1F(c2567Leq2, bitSetA0y2, strArr2, 11, 12);
        return c2567Leq2.A00;
    }

    public static M2B create(5FR r1, M2C m2c) {
        M2B m2b = new M2B();
        m2b.A09 = m2c;
        m2b.A04 = m2c.A05;
        m2b.A03 = m2c.A04;
        m2b.A05 = m2c.A06;
        m2b.A06 = m2c.A07;
        m2b.A07 = m2c.A08;
        m2b.A00 = m2c.A00;
        m2b.A01 = m2c.A01;
        m2b.A08 = m2c.A09;
        m2b.A02 = m2c.A03;
        return m2b;
    }

    public Intent A01(Context context) {
        Intent intent = new Intent(context, (Class<?>) FDSMultiSelectPatternActivity.class);
        intent.putExtra("activity_transition_animation_mode", (Serializable) 3Vh.A02);
        return intent;
    }

    public 1Jx A02(5FR r13) {
        C3774LyX c3774LyX = (C3774LyX) ((V7p) this).A00;
        ViewerContext viewerContext = this.A02;
        int i = this.A00;
        CallerContext callerContext = this.A03;
        boolean z = this.A04;
        boolean z2 = this.A06;
        boolean z3 = this.A07;
        boolean z4 = this.A08;
        boolean z5 = this.A05;
        int i2 = this.A01;
        ImmutableList immutableList = c3774LyX.A00;
        csz.A0o(viewerContext);
        csz.A0g(callerContext);
        csz.A0d(immutableList);
        return A00(r13, null, viewerContext, i, callerContext, z, z2, z3, z4, z5, i2, immutableList);
    }

    public /* bridge */ /* synthetic */ 1Jx A03(5FR r13, Object obj) {
        return A00(r13, (5nu) obj, this.A02, this.A00, this.A03, this.A04, this.A06, this.A07, this.A08, this.A05, this.A01, ((C3774LyX) ((V7p) this).A00).A00);
    }

    public /* bridge */ /* synthetic */ 2vS A04() {
        return new C3774LyX();
    }

    public /* bridge */ /* synthetic */ V7p A05() {
        V7p v7pA05 = super.A05();
        v7pA05.A00 = new C3774LyX();
        return v7pA05;
    }

    public Object A06(5nA r4) {
        int i = r4.A01;
        if (i == -1000886036) {
            throw 001.A0U("key");
        }
        if (i == -908682810) {
            5FR r0 = r4.A00.A00;
            csz.A0n(r0);
            VJF vjf = r0.A02;
            if (vjf == null) {
                throw 001.A0Q(4HV.A00(476));
            }
            vjf.A0T.Aog(1);
        }
        return null;
    }

    public void A07() {
        ((C3774LyX) ((V7p) this).A00).A00 = ImmutableList.of();
    }

    public void A08(2vS r2, 2vS r3) {
        ((C3774LyX) r3).A00 = ((C3774LyX) r2).A00;
    }

    public boolean A09() {
        return true;
    }
}
