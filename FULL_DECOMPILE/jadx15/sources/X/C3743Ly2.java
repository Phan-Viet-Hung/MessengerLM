package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ly2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3743Ly2 extends 1Nm {
    public static final CallerContext A03 = CallerContext.A0A("LatencySelectListComponentSpec");

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 7tg A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A02;

    public C3743Ly2() {
        super("LatencySelectListComponent");
    }

    public 1Jx A0w(1PS r24) {
        iDf idfA0J = Fv5.A0J(r24);
        FbUserSession fbUserSession = this.A00;
        7tg r11 = this.A01;
        boolean z = idfA0J.A00;
        20X r13 = Fv3.A0S(fbUserSession, 1);
        ArrayList arrayListA0z = 001.A0z();
        LGM lgm = new LGM(r24);
        lgm.A0V(2132038699);
        String strA0M = AbstractC5347Mmr.A0M(lgm, 2132038697);
        if (strA0M != null) {
            LI4 li4 = new LI4();
            li4.A02 = strA0M;
            li4.A03 = true;
            lgm.A08 = new LI7(li4);
        }
        lgm.A0B = r11 != null ? r24.A0C(C3743Ly2.class, "LatencySelectListComponent", new Object[]{r11, false, false}, 1019406794) : null;
        LGA lga = new LGA(r24);
        Integer num = 0Rv.A00;
        lga.A06 = num;
        lga.A08 = true;
        lga.A07 = num;
        C4564MUp c4564MUp = C4564MUp.A00;
        ((AbstractC1816LGi) lga).A02 = c4564MUp;
        C5077MgZ c5077MgZA0A = lga.A0A(z ? ady.A60 : ady.A5i);
        if (c5077MgZA0A == null) {
            ((AbstractC5347Mmr) lga).A00 = true;
            c5077MgZA0A = null;
        }
        ((AbstractC1816LGi) lga).A00 = c5077MgZA0A;
        lga.A09 = !z;
        ((AbstractC1816LGi) lga).A03 = null;
        lga.A04 = "Normal latency toggle icon";
        lga.A05 = "Normal latency toggle icon";
        MCY mcy = MCY.A02;
        ((AbstractC1816LGi) lga).A01 = mcy.iconButtonSize;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC1830LGw) lgm).A03 = MWL.A00(lga);
        CallerContext callerContext = A03;
        LH3.A09(callerContext, lgm, arrayListA0z);
        LGM lgm2 = new LGM(r24);
        lgm2.A0V(2132038698);
        String strA0M2 = AbstractC5347Mmr.A0M(lgm2, 2132038696);
        if (strA0M2 != null) {
            LI4 li5 = new LI4();
            li5.A02 = strA0M2;
            li5.A03 = true;
            lgm2.A08 = new LI7(li5);
        }
        lgm2.A0B = r11 != null ? r24.A0C(C3743Ly2.class, "LatencySelectListComponent", new Object[]{r11, true, false}, 1019406794) : null;
        LGA lga2 = new LGA(r24);
        lga2.A06 = num;
        lga2.A08 = true;
        lga2.A07 = num;
        ((AbstractC1816LGi) lga2).A02 = c4564MUp;
        C5077MgZ c5077MgZA0A2 = lga2.A0A(z ? ady.A5i : ady.A60);
        if (c5077MgZA0A2 == null) {
            ((AbstractC5347Mmr) lga2).A00 = true;
            c5077MgZA0A2 = null;
        }
        ((AbstractC1816LGi) lga2).A00 = c5077MgZA0A2;
        lga2.A09 = z;
        ((AbstractC1816LGi) lga2).A03 = null;
        lga2.A04 = "Low latency toggle icon";
        lga2.A05 = "Low latency toggle icon";
        ((AbstractC1816LGi) lga2).A01 = mcy.iconButtonSize;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC1830LGw) lgm2).A03 = MWL.A00(lga2);
        LH3.A09(callerContext, lgm2, arrayListA0z);
        return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new iDf();
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public Object A11(5nA r7, Object obj) {
        int i = r7.A01;
        if (i == -1048037474) {
            7Bs.A1G(r7, obj);
            return null;
        }
        if (i == 1019406794) {
            1PS r4 = r7.A00.A00;
            Object[] objArr = r7.A03;
            7tg r2 = (7tg) objArr[0];
            boolean zA0i = 18o.A0i(objArr, 1);
            csz.A0q(r4, 0);
            if (r2 != null) {
                r2.FLt(new iG6());
            }
            if (r4.A01 != null) {
                r4.A0R(Fv6.A0I(Boolean.valueOf(zA0i), 0), C3743Ly2.class, "updateState:LatencySelectListComponent.updateIsLowLatencyEnabled");
            }
        }
        return null;
    }

    public void A14(1PS r2, 2vS r3) {
        ((iDf) r3).A00 = this.A02;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, 001.A0L(), Boolean.valueOf(this.A02), this.A01};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
