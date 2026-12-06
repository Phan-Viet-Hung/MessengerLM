package X;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;

/* JADX INFO: renamed from: X.Mmr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5347Mmr {
    public boolean A00;

    public static Resources A0A(AbstractC1830LGw abstractC1830LGw, EnumC4090MBk enumC4090MBk, C1829LGv c1829LGv, 1PS r8) {
        c1829LGv.A00 = enumC4090MBk;
        LI5 li5 = new LI5();
        li5.A02 = abstractC1830LGw.A09.A02;
        Resources resourcesA04 = r8.A04();
        Configuration configuration = resourcesA04.getConfiguration();
        csz.A0a(configuration);
        LI8 li8 = abstractC1830LGw.A09;
        ((MYP) li5).A00 = AbstractC4461MQm.A00(configuration, ((MZr) li8).A00);
        li5.A01 = li8.A01;
        c1829LGv.A0X(new LI8(li5));
        return resourcesA04;
    }

    public static LGI A0B(1PS r1) {
        csz.A0n(r1);
        return new LGI(r1);
    }

    public static LGM A0C(1PS r1) {
        csz.A0n(r1);
        return new LGM(r1);
    }

    public static C1822LGo A0D(1PS r2, CharSequence charSequence) {
        C1822LGo c1822LGo = new C1822LGo(r2);
        c1822LGo.A04.A02 = charSequence;
        return c1822LGo;
    }

    public static LGO A0E(1PS r2) {
        csz.A0n(r2);
        return new LGO(MDT.A06, r2);
    }

    public static C1843LHw A0F(1PS r1) {
        0V3 r0 = AbstractC5011MfK.A04;
        csz.A0n(r1);
        return new C1843LHw(r1);
    }

    public static C1821LGn A0G(1PS r2) {
        csz.A0n(r2);
        C1821LGn c1821LGn = new C1821LGn(r2);
        c1821LGn.A00 = gZ6.A03;
        return c1821LGn;
    }

    public static MZs A0H(Resources resources, AbstractC1830LGw abstractC1830LGw, MZs mZs, C1829LGv c1829LGv, 1Jx r8) {
        mZs.A00 = r8;
        c1829LGv.A01 = mZs;
        LI6 li6 = new LI6();
        li6.A02 = abstractC1830LGw.A0A.A02;
        Configuration configuration = resources.getConfiguration();
        csz.A0a(configuration);
        LI9 li9 = abstractC1830LGw.A0A;
        ((MYP) li6).A00 = AbstractC4461MQm.A00(configuration, ((MZr) li9).A00);
        li6.A00 = li9.A00;
        li6.A01 = li9.A01;
        li6.A03 = li9.A03;
        c1829LGv.A0Y(new LI9(li6));
        return new MZs();
    }

    public static C1826LGs A0I(1PS r1) {
        csz.A0n(r1);
        return new C1826LGs(r1);
    }

    public static C5174MiE A0J(AbstractC1830LGw abstractC1830LGw, C1829LGv c1829LGv) {
        c1829LGv.A0A = abstractC1830LGw.A09.A00;
        c1829LGv.A0a(AbstractC1830LGw.A00(abstractC1830LGw, 0Rv.A00, abstractC1830LGw.A0F));
        C5174MiE c5174MiEA00 = AbstractC1830LGw.A00(abstractC1830LGw, 0Rv.A01, abstractC1830LGw.A0F);
        LI4 li4 = new LI4();
        li4.A02 = abstractC1830LGw.A08.A02;
        c1829LGv.A0W(new LI7(li4));
        return c5174MiEA00;
    }

    public static C5174MiE A0K(C1826LGs c1826LGs, MEL mel) {
        c1826LGs.A03 = mel;
        return new C5174MiE();
    }

    public static C5174MiE A0L(C1826LGs c1826LGs, MEL mel, 2JS r3, 2J8 r4) {
        c1826LGs.A03 = mel;
        c1826LGs.A0a(r4, 2132410382);
        c1826LGs.AAd(r3);
        return new C5174MiE();
    }

    public static String A0M(LH3 lh3, int i) {
        return lh3.A03.A0A(i);
    }

    public static void A0N(Resources resources, AbstractC1830LGw abstractC1830LGw, C5174MiE c5174MiE) {
        Configuration configuration = resources.getConfiguration();
        csz.A0a(configuration);
        c5174MiE.A01 = AbstractC4461MQm.A00(configuration, abstractC1830LGw.A08.A00);
        c5174MiE.A0A = null;
    }

    public static void A0O(CallerContext callerContext, LH3 lh3, 2pS r2) {
        r2.A27(lh3.A0D(callerContext));
    }

    public static void A0P(CallerContext callerContext, LH3 lh3, LithoView lithoView) {
        1Jx r0 = lh3.A0D(callerContext);
        r0.getClass();
        lithoView.A11(r0);
    }

    public static void A0Q(ady adyVar, AbstractC1830LGw abstractC1830LGw, 1js r4, 1PS r5) {
        LGQ lgq = new LGQ(r5);
        lgq.A00 = adyVar;
        lgq.A01 = r4;
        abstractC1830LGw.A01 = new MWK(lgq);
    }

    public static void A0R(AbstractC1833LGz abstractC1833LGz, 1PS r2, Class cls, String str) {
        abstractC1833LGz.A07 = r2.A0B(cls, str, 826983461);
    }

    public static void A0S(AbstractC1833LGz abstractC1833LGz, 1PS r2, Class cls, String str, String str2) {
        abstractC1833LGz.A0a(str);
        abstractC1833LGz.A05 = MEC.A06;
        abstractC1833LGz.A07 = r2.A0B(cls, str2, -411249613);
    }

    public static void A0T(LH3 lh3, int i) {
        LH3.A08(lh3).A11(i);
    }

    public static void A0U(LH3 lh3, 1PW r1, 2J8 r2, float f) {
        LH3.A08(lh3).A1f(r2, r1.A03(f));
    }

    public static void A0V(C4439MPo c4439MPo, 1js r1, AbstractC1831LGx abstractC1831LGx, 9BM r3, 2J8 r4) {
        r3.A07(r4, c4439MPo.A00(r1));
        r3.A06(r4, abstractC1831LGx.A09.borderWidth);
    }

    public static void A0W(1js r0, C1826LGs c1826LGs, C5174MiE c5174MiE) {
        c5174MiE.A02(r0);
        c1826LGs.A04 = c5174MiE.A01();
    }

    public static void A0X(1js r0, C1826LGs c1826LGs, C5174MiE c5174MiE, MDF mdf, 2QN r4) {
        c5174MiE.A02(r0);
        c5174MiE.A03(mdf);
        c5174MiE.A08 = r4;
        c1826LGs.A04 = c5174MiE.A01();
    }

    public static void A0Y(LGD lgd, C1822LGo c1822LGo, 5nA r2) {
        ((AbstractC1825LGr) lgd).A03 = r2;
        c1822LGo.A03 = MWO.A00(lgd);
    }

    public static void A0Z(AbstractC1820LGm abstractC1820LGm) {
        abstractC1820LGm.A02 = new C4701MaC(0Rv.A00).A00();
    }

    public static void A0a(C1826LGs c1826LGs, C5174MiE c5174MiE, MDF mdf) {
        c5174MiE.A03(mdf);
        c1826LGs.A04 = c5174MiE.A01();
    }

    public static void A0b(C1826LGs c1826LGs, CharSequence charSequence) {
        c1826LGs.A06 = charSequence;
        c1826LGs.A03 = MEL.HEADLINE2;
        c1826LGs.A0T(true);
    }
}
