package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.facebook.zero.zerobalance.ui.AutoflexDataAvailableScreen;

/* JADX INFO: renamed from: X.Lxk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3725Lxk extends 1Nm {
    public static final CallerContext A02 = CallerContext.A0A("AutoflexDataAvailableScreenComponentSpec");

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public InterfaceC6674NQu A01;

    public C3725Lxk() {
        super("AutoflexDataAvailableScreenComponent");
    }

    public 1Jx A0w(1PS r11) {
        FbUserSession fbUserSession = this.A00;
        ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) 195.A02(49255);
        2pS r3 = 2pQ.A00(r11, 0);
        Drawable drawable = r11.A0E.A00.getDrawable(2132479078);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        2JS r4 = 2JS.A04;
        r3.A27(new 2Km(drawable, scaleType, 2QL.A0R(1Rt.A02, r4), true));
        C1826LGs c1826LGs = new C1826LGs(r11);
        String strA04 = zeroCmsUtil.A04(fbUserSession, "autoflex_upgrade_interstitial_title", r11.A0M(2132019470));
        if (strA04 == null) {
            ((AbstractC5347Mmr) c1826LGs).A00 = true;
        }
        c1826LGs.A06 = strA04;
        c1826LGs.A03 = MEL.HEADLINE3;
        c1826LGs.A0T(true);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        MDF mdf = MDF.A02;
        AbstractC5347Mmr.A0a(c1826LGs, c5174MiEA00, mdf);
        c1826LGs.A0Y(2J8.A09, 16.0f);
        CallerContext callerContext = A02;
        AbstractC5347Mmr.A0O(callerContext, c1826LGs, r3);
        C1826LGs c1826LGs2 = new C1826LGs(r11);
        String strA05 = zeroCmsUtil.A04(fbUserSession, "autoflex_upgrade_interstitial_desc", r11.A0M(2132019468));
        if (strA05 == null) {
            ((AbstractC5347Mmr) c1826LGs2).A00 = true;
        }
        c1826LGs2.A06 = strA05;
        AbstractC5347Mmr.A0a(c1826LGs2, AbstractC5347Mmr.A0K(c1826LGs2, MEL.BODY2), mdf);
        2J8 r6 = 2J8.A0A;
        c1826LGs2.A0Y(r6, 10.0f);
        c1826LGs2.A0Y(2J8.A05, 40.0f);
        AbstractC5347Mmr.A0O(callerContext, c1826LGs2, r3);
        LGI lgi = new LGI(r11);
        lgi.AAd(r4);
        AbstractC5347Mmr.A0R(lgi, r11, C3725Lxk.class, "AutoflexDataAvailableScreenComponent");
        lgi.A0L(r6, 10.0f);
        lgi.A0a(zeroCmsUtil.A04(fbUserSession, "autoflex_upgrade_interstitial_confirm", r11.A0M(2132019467)));
        lgi.A05 = MEC.A06;
        lgi.A04 = MDy.A02;
        AbstractC5347Mmr.A0O(CallerContext.A08, lgi, r3);
        ((2Ik) r3).A02 = r4;
        ((2Ik) r3).A04 = 2JR.A03;
        return r3.A22();
    }

    public Object A11(5nA r5, Object obj) {
        int i = r5.A01;
        if (i == -1048037474) {
            7Bs.A1G(r5, obj);
            return null;
        }
        if (i == 826983461) {
            InterfaceC6674NQu interfaceC6674NQu = r5.A00.A01.A01;
            ((39H) 195.A02(164770)).A0a(0Rv.A0V);
            AutoflexDataAvailableScreen autoflexDataAvailableScreen = (AutoflexDataAvailableScreen) interfaceC6674NQu;
            autoflexDataAvailableScreen.finish();
            C5232MkB.A00(autoflexDataAvailableScreen.A00);
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
