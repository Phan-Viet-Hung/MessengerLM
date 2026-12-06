package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.LyI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3759LyI extends 1Nm {
    public static final CallerContext A03 = CallerContext.A0A("ZeroFlexOptinReconsiderComponent");

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public InterfaceC6730NSy A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A02;

    public C3759LyI() {
        super("ZeroFlexOptinReconsiderComponent");
    }

    public static 1Jx A04(1PS r6) {
        2pS r5 = 2pQ.A00(r6, 0);
        1PW r2 = r6.A0E;
        Drawable drawable = r2.A00.getDrawable(2132541918);
        Integer numValueOf = Integer.valueOf(r2.A06(2132410370));
        Integer numValueOf2 = Integer.valueOf(r2.A06(2132410370));
        2JS r1 = 2JS.A04;
        r5.A27(98C.A02(drawable, 2QL.A0R(1Rt.A02, r1), numValueOf, numValueOf2));
        ((2Ik) r5).A04 = 2JR.A03;
        ((2Ik) r5).A03 = r1;
        return AbstractC1604L6x.A0E(r5, r6);
    }

    public 1Jx A0w(1PS r27) {
        C3785Lyi c3785Lyi = (C3785Lyi) Fv5.A0J(r27);
        String str = this.A02;
        if (c3785Lyi.A00) {
            return A04(r27);
        }
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        MDF mdf = MDF.A02;
        c5174MiEA00.A03(mdf);
        2QN r3 = 2QN.A03;
        c5174MiEA00.A08 = r3;
        MZ1 mz1A01 = c5174MiEA00.A01();
        2pS r8 = 2pQ.A00(r27, 0);
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r27);
        c1826LGsA0I.A06 = r27.A0M(2132023860);
        c1826LGsA0I.A03 = MEL.HEADLINE1;
        c1826LGsA0I.A0T(true);
        2J8 r11 = 2J8.A09;
        c1826LGsA0I.A0a(r11, 2132410383);
        2J8 r7 = 2J8.A05;
        c1826LGsA0I.A0a(r7, 2132410381);
        2JS r10 = 2JS.A04;
        c1826LGsA0I.AAd(r10);
        c1826LGsA0I.A04 = mz1A01;
        CallerContext callerContext = A03;
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I, r8);
        C1826LGs c1826LGs = new C1826LGs(r27);
        c1826LGs.A06 = r27.A0N(2132023859, new Object[]{str});
        c1826LGs.A03 = MEL.BODY3;
        c1826LGs.A0a(r11, 2132410429);
        c1826LGs.A0a(2J8.A03, 2132410388);
        c1826LGs.A0a(r7, 2132410373);
        c1826LGs.AAd(r10);
        AbstractC5347Mmr.A0X(1js.A2C, c1826LGs, C5174MiE.A00(), mdf, r3);
        AbstractC5347Mmr.A0O(callerContext, c1826LGs, r8);
        LGI lgi = new LGI(r27);
        lgi.A0a(r27.A0M(2132023858));
        lgi.A05 = MEC.A02;
        AbstractC5347Mmr.A0R(lgi, r27, C3759LyI.class, "ZeroFlexOptinReconsiderComponent");
        lgi.A0N(2J8.A02, 2132410382);
        AbstractC5347Mmr.A0O(callerContext, lgi, r8);
        LGI lgi2 = new LGI(r27);
        AbstractC5347Mmr.A0S(lgi2, r27, C3759LyI.class, r27.A0M(2132023861), "ZeroFlexOptinReconsiderComponent");
        lgi2.A0N(r7, 2132410382);
        AbstractC5347Mmr.A0O(callerContext, lgi2, r8);
        1Jx r9 = AbstractC1604L6x.A0E(r8, r27);
        20X r0 = 1Rt.A02;
        return new 1Ro(r9, 1Ry.A00().A00, (9B0) null, (XLx) null, (Integer) null, (fum) null, (Function3) null, 1, 9221401712017801216L, 9221401712017801216L, false, false, false, true, true, true);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3785Lyi();
    }

    public Object A11(5nA r7, Object obj) {
        int i = r7.A01;
        if (i == -1048037474) {
            7Bs.A1G(r7, obj);
            return null;
        }
        if (i == -411249613) {
            1K1 r1 = r7.A00;
            C3759LyI c3759LyI = r1.A01;
            1PS r4 = r1.A00;
            InterfaceC6730NSy interfaceC6730NSy = c3759LyI.A01;
            if (r4.A01 != null) {
                r4.A0R(new 2of(new Object[0], 0), C3759LyI.class, "updateState:ZeroFlexOptinReconsiderComponent.setShouldShowSpinner");
            }
            interfaceC6730NSy.F44();
            return null;
        }
        if (i == 826983461) {
            1K1 r2 = r7.A00;
            C3759LyI c3759LyI2 = r2.A01;
            1PS r5 = r2.A00;
            InterfaceC6730NSy interfaceC6730NSy2 = c3759LyI2.A01;
            if (r5.A01 != null) {
                r5.A0R(new 2of(new Object[0], 0), C3759LyI.class, "updateState:ZeroFlexOptinReconsiderComponent.setShouldShowSpinner");
            }
            interfaceC6730NSy2.ExU();
        }
        return null;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
