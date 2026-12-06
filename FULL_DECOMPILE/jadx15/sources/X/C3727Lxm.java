package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.zero.cms.ZeroCmsUtil;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Lxm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3727Lxm extends 1Nm {
    public static final CallerContext A03 = CallerContext.A0A("DialtoneManualSwitcherNuxRedesignComponent");

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NQG A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A02;

    public C3727Lxm() {
        super("DialtoneManualSwitcherNuxRedesignComponent");
    }

    public 1Jx A0w(1PS r32) {
        String strA04;
        int i;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) 195.A02(49255);
        String strA05 = zeroCmsUtil.A04(fbUserSession, "switch_between_modes", r32.A0M(2132027078));
        String strA0M = null;
        if (z) {
            strA04 = zeroCmsUtil.A04(fbUserSession, "fb_select_nux_description", r32.A0M(2132023862));
            if (strA04.equals(r32.A0M(2132023862))) {
                i = 2132023863;
                strA0M = r32.A0M(i);
            }
        } else {
            strA04 = zeroCmsUtil.A04(fbUserSession, "zero_nux_subdescription", r32.A0M(2132023856));
            if (strA04.equals(r32.A0M(2132023856))) {
                i = 2132023857;
                strA0M = r32.A0M(i);
            }
        }
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        MDF mdf = MDF.A02;
        c5174MiEA00.A03(mdf);
        2QN r12 = 2QN.A03;
        c5174MiEA00.A08 = r12;
        MZ1 mz1A01 = c5174MiEA00.A01();
        2pS r11 = 2pQ.A00(r32, 0);
        r11.A1q("dialtone_nux_redesign");
        Drawable drawable = r32.A0E.A00.getDrawable(2132476051);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_START;
        2JS r10 = 2JS.A04;
        7sT r6 = 1Ry.A01(r10);
        2J8 r5 = 2J8.A09;
        Resources resourcesA04 = r32.A04();
        r6.A04(r5, resourcesA04.getDimensionPixelSize(2132410377));
        r6.A04(2J8.A03, resourcesA04.getDimensionPixelSize(2132410373));
        r11.A27(new 2Km(drawable, scaleType, r6.A00, true));
        C1826LGs c1826LGs = new C1826LGs(r32);
        if (strA05 == null) {
            ((AbstractC5347Mmr) c1826LGs).A00 = true;
        }
        AbstractC5347Mmr.A0b(c1826LGs, strA05);
        2J8 r7 = 2J8.A02;
        c1826LGs.A0a(r7, 2132410382);
        c1826LGs.AAd(r10);
        c1826LGs.A04 = mz1A01;
        c1826LGs.A0S("nux_title");
        CallerContext callerContext = A03;
        AbstractC5347Mmr.A0O(callerContext, c1826LGs, r11);
        C1826LGs c1826LGs2 = new C1826LGs(r32);
        c1826LGs2.A06 = strA04;
        MEL mel = MEL.BODY2;
        C5174MiE c5174MiEA0L = AbstractC5347Mmr.A0L(c1826LGs2, mel, r10, r7);
        1js r8 = 1js.A2C;
        AbstractC5347Mmr.A0X(r8, c1826LGs2, c5174MiEA0L, mdf, r12);
        c1826LGs2.A0S("nux_description");
        AbstractC5347Mmr.A0O(callerContext, c1826LGs2, r11);
        if (strA0M != null) {
            C1826LGs c1826LGs3 = new C1826LGs(r32);
            c1826LGs3.A06 = strA0M;
            AbstractC5347Mmr.A0X(r8, c1826LGs3, AbstractC5347Mmr.A0L(c1826LGs3, mel, r10, r7), mdf, r12);
            AbstractC5347Mmr.A0O(callerContext, c1826LGs3, r11);
        }
        1Jx r13 = r11.A22();
        20X r0 = 1Rt.A02;
        1Ro r14 = new 1Ro(r13, 1Ry.A00().A00, (9B0) null, (XLx) null, (Integer) null, (fum) null, (Function3) null, 1, 9221401712017801216L, 9221401712017801216L, false, false, false, true, true, true);
        2pS r9 = 2pQ.A00(r32, 0);
        r9.A27(r14);
        LGI lgi = new LGI(r32);
        lgi.A0a(r32.A0M(2132022487));
        lgi.A0S(Fv2.A00(363));
        lgi.A05 = MEC.A02;
        lgi.A07 = r32.A0A(C3727Lxm.class, "DialtoneManualSwitcherNuxRedesignComponent");
        lgi.A0N(r7, 2132410382);
        AbstractC5347Mmr.A0O(callerContext, lgi, r9);
        return AbstractC1604L6x.A0E(r9, r32);
    }

    public Object A11(5nA r4, Object obj) {
        int i = r4.A01;
        if (i == -1351902487) {
            r4.A00.A01.A01.finish();
            return null;
        }
        if (i == -1048037474) {
            7Bs.A1G(r4, obj);
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A02), this.A01};
    }
}
