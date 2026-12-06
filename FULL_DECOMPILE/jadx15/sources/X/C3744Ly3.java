package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ly3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3744Ly3 extends 1Nm {
    public static final 2Qp A05 = Fv3.A0I(AbstractC1602L6v.A0T());

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public UX3 A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A04;

    public C3744Ly3() {
        super("HomeFragmentComponent");
    }

    public 1Jx A0x(1PS r31, int i, int i2) {
        C3803Lz0 c3803Lz0 = (C3803Lz0) Fv5.A0J(r31);
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        boolean z = this.A04;
        String str2 = this.A02;
        NS2 ns2 = c3803Lz0.A01;
        NS2 ns3 = c3803Lz0.A02;
        NS2 ns4 = c3803Lz0.A00;
        NS2 ns5 = c3803Lz0.A03;
        ContextChain contextChain = (ContextChain) r31.A0K(ContextChain.class);
        csz.A0g(fbUserSession);
        csz.A0h(str);
        csz.A0q(ns2, 8);
        AbstractC1602L6v.A1R(ns3, ns4, ns5);
        CallerContext callerContextA03 = CallerContext.A03(new ContextChain(contextChain, "p", "avatars_home"));
        float size = View.MeasureSpec.getSize(i) / View.MeasureSpec.getSize(i2);
        20X r6 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        8f2 r15 = 8f0.A05(r31);
        r15.A0Q(1.0f);
        r15.A0o(40.0f);
        r15.A28(callerContextA03);
        r15.A24(09E.A04(str));
        r15.A26(A05);
        r15.A0B();
        8f0 r0 = r15.A00;
        C2840LjQ c2840LjQ = new C2840LjQ();
        c2840LjQ.A01 = fbUserSession;
        c2840LjQ.A00 = size;
        c2840LjQ.A03 = str2;
        c2840LjQ.A02 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListA10 = Fv5.A10(c2840LjQ, arrayListA0z);
        ArrayList arrayListA0z2 = 001.A0z();
        C2597LfU c2597LfUA04 = C3734Lxt.A04(r31);
        c2597LfUA04.A24(fbUserSession);
        c2597LfUA04.A23(0);
        C3734Lxt c3734Lxt = c2597LfUA04.A00;
        c3734Lxt.A03 = ns2;
        c3734Lxt.A00 = 2132023601;
        C2597LfU.A02(c2597LfUA04, arrayListA0z2);
        arrayListA10.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        arrayListA10.add(new 2IP(2QL.A0Q(r6, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        1Rt r18 = ANS.A0P(r6, 2J6.A0d(6));
        ArrayList arrayListA0z3 = 001.A0z();
        if (z) {
            C2597LfU c2597LfUA05 = C3734Lxt.A04(r31);
            c2597LfUA05.A24(fbUserSession);
            C3734Lxt c3734Lxt2 = c2597LfUA05.A00;
            c3734Lxt2.A05 = 8;
            c3734Lxt2.A04 = 0;
            c2597LfUA05.A23(7);
            c3734Lxt2.A03 = ns3;
            C2597LfU.A02(c2597LfUA05, arrayListA0z3);
        }
        C2597LfU c2597LfUA06 = C3734Lxt.A04(r31);
        c2597LfUA06.A24(fbUserSession);
        C3734Lxt c3734Lxt3 = c2597LfUA06.A00;
        c3734Lxt3.A05 = 8;
        c3734Lxt3.A04 = 0;
        c2597LfUA06.A23(8);
        csz.A0q(r31.A0B, 0);
        String strValueOf = String.valueOf(0);
        C3734Lxt c3734Lxt4 = c2597LfUA06.A00;
        c3734Lxt4.A06 = strValueOf;
        c3734Lxt4.A03 = ns5;
        c3734Lxt4.A00 = 2132023604;
        C2597LfU.A02(c2597LfUA06, arrayListA0z3);
        C2597LfU c2597LfUA07 = C3734Lxt.A04(r31);
        c2597LfUA07.A24(fbUserSession);
        C3734Lxt c3734Lxt5 = c2597LfUA07.A00;
        c3734Lxt5.A05 = 8;
        c3734Lxt5.A04 = 0;
        c2597LfUA07.A23(6);
        c3734Lxt5.A00 = 2132023600;
        c3734Lxt5.A03 = ns4;
        C2597LfU.A02(c2597LfUA07, arrayListA0z3);
        arrayListA10.add(new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3803Lz0();
    }

    public 1QY A0z(1PS r5) {
        2mH r3 = 1QY.A04;
        2mN r2 = 1QY.A05(r3, "TRANSITION_KEY_POPOVER_CARD");
        r2.A04(2ae.A0A);
        Integer num = 0Rv.A0N;
        Fv5.A1V(r2, num, 100.0f);
        Fv4.A1K(r2, num, 100.0f);
        2mN r0 = 1QY.A05(r3, "TRANSITION_KEY_POPOVER_BACKGROUND");
        Fv8.A1L(r0);
        return AbstractC1601L6u.A0Q(r2, r0);
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public void A14(1PS r7, 2vS r8) {
        C3803Lz0 c3803Lz0 = (C3803Lz0) r8;
        UX3 ux3 = this.A01;
        csz.A0i(ux3);
        V5r v5r = new V5r(ux3, 0);
        V5r v5r2 = new V5r(ux3, 1);
        V5r v5r3 = new V5r(ux3, 2);
        V5r v5r4 = new V5r(ux3, 3);
        c3803Lz0.A01 = v5r;
        c3803Lz0.A02 = v5r2;
        c3803Lz0.A00 = v5r3;
        c3803Lz0.A03 = v5r4;
    }

    public boolean A15() {
        return true;
    }

    public boolean canMeasure() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A01, Boolean.valueOf(this.A04), 18l.A0X()};
    }
}
