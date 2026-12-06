package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Lxo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3729Lxo extends 1Nm {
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

    public C3729Lxo() {
        super("ZeroFlexOptinInterstitialAlignedComponent");
    }

    public 1Jx A0w(1PS r34) {
        CharSequence charSequenceA00;
        a7W a7w = this.A02;
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        MDF mdf = MDF.A02;
        c5174MiEA00.A03(mdf);
        2QN r14 = 2QN.A03;
        c5174MiEA00.A08 = r14;
        MZ1 mz1A01 = c5174MiEA00.A01();
        2pS r12 = 2pQ.A00(r34, 0);
        r12.A1q("optin_container");
        2pS r11 = 2pQ.A00(r34, 0);
        Drawable drawable = r34.A0E.A00.getDrawable(2132476052);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_START;
        2JS r15 = 2JS.A04;
        7sT r1 = 1Ry.A01(r15);
        2J8 r6 = 2J8.A09;
        r1.A02(r6, 32.0f);
        Resources resourcesA04 = r34.A04();
        r1.A04(r6, resourcesA04.getDimensionPixelSize(2132410377));
        2J8 r7 = 2J8.A03;
        r1.A04(r7, resourcesA04.getDimensionPixelSize(2132410373));
        r11.A27(new 2Km(drawable, scaleType, r1.A00, true));
        AbstractC1603L6w.A1I(r12, r11);
        2pS r13 = 2pQ.A00(r34, 0);
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r34);
        String strA09 = a7w.A09();
        if (strA09 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
        }
        AbstractC5347Mmr.A0b(c1826LGsA0I, strA09);
        2J8 r16 = 2J8.A02;
        c1826LGsA0I.A0a(r16, 2132410382);
        c1826LGsA0I.AAd(r15);
        c1826LGsA0I.A04 = mz1A01;
        CallerContext callerContext = A03;
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I, r13);
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r34);
        String strA04 = a7w.A04();
        if (strA04 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I2).A00 = true;
        }
        c1826LGsA0I2.A06 = strA04;
        MEL mel = MEL.BODY2;
        C5174MiE c5174MiEA0L = AbstractC5347Mmr.A0L(c1826LGsA0I2, mel, r15, r16);
        1js r3 = 1js.A2C;
        AbstractC5347Mmr.A0X(r3, c1826LGsA0I2, c5174MiEA0L, mdf, r14);
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I2, r13);
        C1826LGs c1826LGsA0I3 = AbstractC5347Mmr.A0I(r34);
        String strA05 = a7w.A05();
        if (strA05 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I3).A00 = true;
        }
        c1826LGsA0I3.A06 = strA05;
        AbstractC5347Mmr.A0X(r3, c1826LGsA0I3, AbstractC5347Mmr.A0L(c1826LGsA0I3, mel, r15, r16), mdf, r14);
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I3, r13);
        r13.A0p(16.0f);
        AbstractC1603L6w.A1I(r12, r13);
        Context context = r34.A0B;
        1k9 r0 = 1k7.A02;
        r12.A0v(r0.A02(context));
        1Jx r17 = r12.A22();
        2Ib r18 = 2IW.A00(r34);
        r18.A24(new 1Ro(r17, 1Rt.A02, (9B0) null, (XLx) null, (Integer) null, (fum) null, (Function3) null, 1, 9221401712017801216L, 9221401712017801216L, false, false, false, true, true, true));
        r18.A0H();
        1P0 r5 = r18.A23();
        2pS r19 = 2pQ.A00(r34, 0);
        r19.A27(r5);
        2pS r110 = 2pQ.A00(r34, 0);
        String strA08 = a7w.A08();
        5T1 r8 = new 5T1(r34, (String) null);
        ((2Ik) r8).A04 = 2JR.A03;
        r8.A1Y(r7, 32.0f);
        C1826LGs c1826LGs = new C1826LGs(r34);
        c1826LGs.A06 = 0SF.A0b(strA08, " ");
        C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGs, MEL.BODY3);
        c5174MiEA0K.A02(r3);
        AbstractC5347Mmr.A0a(c1826LGs, c5174MiEA0K, mdf);
        r8.A27(c1826LGs.A0D(callerContext));
        C1826LGs c1826LGs2 = new C1826LGs(r34);
        synchronized (C5543Mra.class) {
            String strA03 = a7w.A03();
            charSequenceA00 = (strA03 == null || strA03.isEmpty()) ? "" : AbstractC4466MQr.A00(r34, 0Rv.A00, new NCQ(r34, strA03, 0));
        }
        c1826LGs2.A06 = charSequenceA00;
        AbstractC5347Mmr.A0W(1js.A0E, c1826LGs2, AbstractC5347Mmr.A0K(c1826LGs2, MEL.BODY3_LINK));
        r8.A27(c1826LGs2.A0D(callerContext));
        AbstractC1603L6w.A1I(r110, r8);
        LGI lgi = new LGI(r34);
        lgi.A0S("optin_primary_button");
        lgi.A0a(a7w.A06());
        lgi.A05 = MEC.A02;
        AbstractC5347Mmr.A0R(lgi, r34, C3729Lxo.class, "ZeroFlexOptinInterstitialAlignedComponent");
        lgi.A0L(r7, 8.0f);
        AbstractC5347Mmr.A0O(callerContext, lgi, r110);
        LGI lgi2 = new LGI(r34);
        lgi2.A0S("optin_secondary_button");
        AbstractC5347Mmr.A0S(lgi2, r34, C3729Lxo.class, a7w.A07(), "ZeroFlexOptinInterstitialAlignedComponent");
        AbstractC5347Mmr.A0O(callerContext, lgi2, r110);
        r110.A0p(16.0f);
        r110.A1Z(r7, 32.0f);
        AbstractC1603L6w.A1I(r19, r110);
        r19.A0v(r0.A02(context));
        return r19.A22();
    }

    public Object A11(5nA r4, Object obj) {
        int i = r4.A01;
        if (i == -1048037474) {
            7Bs.A1G(r4, obj);
            return null;
        }
        if (i == -411249613) {
            r4.A00.A01.A01.F44();
            return null;
        }
        if (i == 826983461) {
            r4.A00.A01.A01.ExU();
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
