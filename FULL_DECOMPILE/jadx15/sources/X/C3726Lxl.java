package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.HashMap;

/* JADX INFO: renamed from: X.Lxl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3726Lxl extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public XF4 A02;

    public C3726Lxl() {
        super("GuidedActionItemConfirmComponent");
    }

    public static Wh4 A04(5nA r4) {
        Wh4 wh4 = ((XF4) r4.A03[0]).A00;
        if (wh4.A0B != null) {
            String strName = wh4.A08.A00.name();
            HashMap map = new HashMap();
            map.put("screen", "frx_confirmation_screen");
            map.put("action", strName);
        }
        return wh4;
    }

    public 1Jx A0w(1PS r10) {
        int i = this.A00;
        XF4 xf4 = this.A02;
        LGI lgiA0B = AbstractC5347Mmr.A0B(r10);
        lgiA0B.A0V(i);
        lgiA0B.A07 = r10.A0C(C3726Lxl.class, "GuidedActionItemConfirmComponent", new Object[]{xf4}, 2036748691);
        lgiA0B.A05 = MEC.A02;
        MDy mDy = MDy.A03;
        lgiA0B.A04 = mDy;
        CallerContext callerContext = CallerContext.A08;
        1Jx r3 = lgiA0B.A0D(callerContext);
        LGI lgiA0B2 = AbstractC5347Mmr.A0B(r10);
        lgiA0B2.A07 = r10.A0C(C3726Lxl.class, "GuidedActionItemConfirmComponent", new Object[]{xf4}, -1118622769);
        lgiA0B2.A05 = MEC.A06;
        lgiA0B2.A04 = mDy;
        lgiA0B2.A0V(2132022445);
        1Jx r2 = lgiA0B2.A0D(callerContext);
        5T1 r0 = new 5T1(r10, (String) null);
        r0.A27(r3);
        r0.A27(r2);
        return r0.A22();
    }

    public Object A11(5nA r5, Object obj) {
        Wh4 wh4A04;
        FbUserSession fbUserSessionA08;
        Integer num;
        int i = r5.A01;
        if (i != -1118622769) {
            if (i == -1048037474) {
                7Bs.A1G(r5, obj);
                return null;
            }
            if (i == 2036748691) {
                wh4A04 = A04(r5);
                LithoView lithoView = wh4A04.A0C;
                lithoView.getClass();
                lithoView.setVisibility(8);
                fbUserSessionA08 = 392.A08(wh4A04.getContext(), (1BX) 190.A03(114828));
                num = 0Rv.A0N;
            }
            return null;
        }
        wh4A04 = A04(r5);
        LithoView lithoView2 = wh4A04.A0C;
        lithoView2.getClass();
        lithoView2.setVisibility(8);
        fbUserSessionA08 = 392.A08(wh4A04.getContext(), (1BX) 190.A03(114828));
        num = 0Rv.A00;
        Wh4.A00(fbUserSessionA08, wh4A04, num);
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A02, this.A01};
    }
}
