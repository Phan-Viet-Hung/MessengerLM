package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LxY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3714LxY extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A02;

    public C3714LxY() {
        super("StickerGlimmerComponent");
    }

    public 1Jx A0w(1PS r19) {
        C3797Lyu c3797Lyu = (C3797Lyu) Fv5.A0J(r19);
        FbUserSession fbUserSession = this.A01;
        String str = this.A02;
        int i = this.A00;
        String str2 = c3797Lyu.A01;
        boolean z = c3797Lyu.A02;
        Vks vks = c3797Lyu.A00;
        ContextChain contextChain = (ContextChain) r19.A0K(ContextChain.class);
        csz.A0q(fbUserSession, 1);
        csz.A0j(vks);
        CallerContext callerContextA03 = CallerContext.A03(new ContextChain(contextChain, "p", 4HV.A00(1490)));
        if (str != null && str2 != null && !str.equals(str2)) {
            if (r19.A01 != null) {
                r19.A0R(Fv6.A0I(true, 0), C3714LxY.class, "updateState:StickerGlimmerComponent.updateGlimmer");
            }
            if (r19.A01 != null) {
                r19.A0Q(AbstractC1602L6v.A0Y(str), C3714LxY.class);
            }
        }
        8f2 r7 = 8f0.A05(r19);
        r7.A24(str != null ? 09E.A06(str) : null);
        r7.A25(new 8ue(vks));
        r7.A28(callerContextA03);
        2J8 r6 = 2J8.A02;
        r7.A1Z(r6, 6.0f);
        r7.A0H();
        if (!z) {
            20X r2 = 1Rt.A02;
            1Rz r1 = Fv3.A0a();
            r7.A0B();
            return Fv5.A0d(r2, Fv3.A10(r7.A00, r1), false);
        }
        ANb aNbA00 = ANb.A00(i);
        ANe aNe = ANe.A03;
        2ZX r0 = 2ZX.A02;
        20X r8 = 1Rt.A02;
        7sT r3 = new 7sT();
        r3.A00 = r8;
        r3.A00 = 2QL.A0U(r8, r0);
        r3.A03(r6, 6.0f);
        1Rz r4 = AbstractC1601L6u.A0a(new C3308Lqy(aNbA00, aNe, r3.A00, 0));
        r7.A0B();
        return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(r7.A00, r4), false);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3797Lyu();
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public void A14(1PS r4, 2vS r5) {
        C3797Lyu c3797Lyu = (C3797Lyu) r5;
        FbUserSession fbUserSession = this.A01;
        csz.A0n(r4);
        csz.A0o(fbUserSession);
        TGA tga = new TGA(r4, 0);
        C5557Mrp c5557Mrp = new C5557Mrp();
        c5557Mrp.A00 = fbUserSession;
        c5557Mrp.A01 = tga;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3797Lyu.A02 = true;
        c3797Lyu.A00 = c5557Mrp;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, Integer.valueOf(this.A00), this.A02};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
