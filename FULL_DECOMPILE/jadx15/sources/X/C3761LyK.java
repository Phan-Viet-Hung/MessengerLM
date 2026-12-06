package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.LyK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3761LyK extends 1Nm {
    public static final CallerContext A03 = CallerContext.A0A("ZeroFlexOptinInterstitialRedesignComponent");

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public InterfaceC6730NSy A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public a7W A02;

    public C3761LyK() {
        super("ZeroFlexOptinInterstitialRedesignComponent");
    }

    public static 1Jx A04(1PS r9) {
        2pS r6 = 2pQ.A00(r9, 0);
        1PW r7 = r9.A0E;
        Context context = r7.A00;
        Drawable drawable = context.getDrawable(2132476052);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_START;
        2JS r5 = 2JS.A04;
        7sT r2 = 1Ry.A01(r5);
        r2.A04(2J8.A09, r7.A06(2132410377));
        r2.A04(2J8.A03, r7.A06(2132410373));
        r6.A27(new 2Km(drawable, scaleType, r2.A00, true));
        5T1 r4 = new 5T1(r9, (String) null);
        r4.A27(98C.A02(context.getDrawable(2132541918), 1Ry.A01(r5).A00, Integer.valueOf(r7.A06(2132410370)), Integer.valueOf(r7.A06(2132410370))));
        r4.A0Q(0.67f);
        ((2Ik) r4).A04 = 2JR.A03;
        r6.A26(r4);
        ((2Ik) r6).A03 = r5;
        return AbstractC1604L6x.A0E(r6, r9);
    }

    public 1Jx A0w(1PS r34) {
        CharSequence charSequenceA00;
        C3784Lyh c3784Lyh = (C3784Lyh) Fv5.A0J(r34);
        a7W a7w = this.A02;
        if (c3784Lyh.A00) {
            return A04(r34);
        }
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        MDF mdf = MDF.A02;
        c5174MiEA00.A03(mdf);
        2QN r13 = 2QN.A03;
        c5174MiEA00.A08 = r13;
        MZ1 mz1A01 = c5174MiEA00.A01();
        2pS r11 = 2pQ.A00(r34, 0);
        r11.A1q("optin_container");
        1PW r5 = r34.A0E;
        Drawable drawable = r5.A00.getDrawable(2132476052);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_START;
        2JS r8 = 2JS.A04;
        7sT r4 = 1Ry.A01(r8);
        2J8 r7 = 2J8.A09;
        r4.A04(r7, r5.A06(2132410377));
        r4.A04(2J8.A03, r5.A06(2132410373));
        r11.A27(new 2Km(drawable, scaleType, r4.A00, true));
        C1826LGs c1826LGs = new C1826LGs(r34);
        String strA09 = a7w.A09();
        if (strA09 == null) {
            ((AbstractC5347Mmr) c1826LGs).A00 = true;
        }
        AbstractC5347Mmr.A0b(c1826LGs, strA09);
        2J8 r6 = 2J8.A02;
        c1826LGs.A0a(r6, 2132410382);
        c1826LGs.AAd(r8);
        c1826LGs.A04 = mz1A01;
        CallerContext callerContext = A03;
        AbstractC5347Mmr.A0O(callerContext, c1826LGs, r11);
        C1826LGs c1826LGs2 = new C1826LGs(r34);
        String strA04 = a7w.A04();
        if (strA04 == null) {
            ((AbstractC5347Mmr) c1826LGs2).A00 = true;
        }
        c1826LGs2.A06 = strA04;
        AbstractC5347Mmr.A0X(1js.A2C, c1826LGs2, AbstractC5347Mmr.A0L(c1826LGs2, MEL.BODY2, r8, r6), mdf, r13);
        AbstractC5347Mmr.A0O(callerContext, c1826LGs2, r11);
        C1826LGs c1826LGs3 = new C1826LGs(r34);
        synchronized (C5544Mrb.class) {
            String strA03 = a7w.A03();
            charSequenceA00 = (strA03 == null || strA03.isEmpty()) ? "" : AbstractC4466MQr.A00(r34, 0Rv.A00, new NCQ(r34, strA03, 1));
        }
        c1826LGs3.A06 = charSequenceA00;
        c1826LGs3.A03 = MEL.HEADLINE3;
        c1826LGs3.A0T(true);
        c1826LGs3.A0a(r6, 2132410382);
        c1826LGs3.AAd(r8);
        c1826LGs3.A04 = mz1A01;
        AbstractC5347Mmr.A0O(callerContext, c1826LGs3, r11);
        1Jx r14 = r11.A22();
        20X r0 = 1Rt.A02;
        1Ro r15 = new 1Ro(r14, 1Ry.A00().A00, (9B0) null, (XLx) null, (Integer) null, (fum) null, (Function3) null, 1, 9221401712017801216L, 9221401712017801216L, false, false, false, true, true, true);
        2pS r9 = 2pQ.A00(r34, 0);
        r9.A27(r15);
        LGI lgi = new LGI(r34);
        lgi.A0S("optin_primary_button");
        lgi.A0a(a7w.A06());
        lgi.A05 = MEC.A02;
        AbstractC5347Mmr.A0R(lgi, r34, C3761LyK.class, "ZeroFlexOptinInterstitialRedesignComponent");
        lgi.A0N(r7, 2132410373);
        2J8 r10 = 2J8.A05;
        lgi.A0N(r10, 2132410382);
        AbstractC5347Mmr.A0O(callerContext, lgi, r9);
        LGI lgi2 = new LGI(r34);
        lgi2.A0S("optin_secondary_button");
        AbstractC5347Mmr.A0S(lgi2, r34, C3761LyK.class, a7w.A07(), "ZeroFlexOptinInterstitialRedesignComponent");
        lgi2.A0N(2J8.A0A, 2132410382);
        lgi2.A0N(r10, 2132410382);
        AbstractC5347Mmr.A0O(callerContext, lgi2, r9);
        return AbstractC1604L6x.A0E(r9, r34);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3784Lyh();
    }

    public Object A11(5nA r7, Object obj) {
        int i = r7.A01;
        if (i == -1048037474) {
            7Bs.A1G(r7, obj);
            return null;
        }
        if (i == -411249613) {
            1K1 r1 = r7.A00;
            C3761LyK c3761LyK = r1.A01;
            1PS r4 = r1.A00;
            InterfaceC6730NSy interfaceC6730NSy = c3761LyK.A01;
            if (r4.A01 != null) {
                r4.A0R(new 2of(new Object[0], 0), C3761LyK.class, "updateState:ZeroFlexOptinInterstitialRedesignComponent.setShouldShowSpinner");
            }
            interfaceC6730NSy.F44();
            return null;
        }
        if (i == 826983461) {
            1K1 r2 = r7.A00;
            C3761LyK c3761LyK2 = r2.A01;
            1PS r5 = r2.A00;
            InterfaceC6730NSy interfaceC6730NSy2 = c3761LyK2.A01;
            if (r5.A01 != null) {
                r5.A0R(new 2of(new Object[0], 0), C3761LyK.class, "updateState:ZeroFlexOptinInterstitialRedesignComponent.setShouldShowSpinner");
            }
            interfaceC6730NSy2.ExU();
        }
        return null;
    }

    public void A14(1PS r2, 2vS r3) {
        ((C3784Lyh) r3).A00 = false;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
