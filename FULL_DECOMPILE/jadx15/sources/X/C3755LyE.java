package X;

import android.app.Dialog;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.cms.ZeroCmsUtil;

/* JADX INFO: renamed from: X.LyE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3755LyE extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NST A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public InterfaceC6675NQv A03;
    public static final CallerContext A04 = CallerContext.A0A("AutoFlexReconsiderDialogComponentSpec");
    public static final 0Jy A06 = 18v.A00(49255);
    public static final 0Jy A05 = AbstractC1601L6u.A0O();

    public C3755LyE() {
        super("AutoFlexReconsiderDialogComponent");
    }

    public static String A04(FbUserSession fbUserSession, 1PS r3, String str, int i) {
        return ((ZeroCmsUtil) A06.get()).A04(fbUserSession, str, r3.A0B.getString(i));
    }

    public 1Jx A0w(1PS r13) {
        FbUserSession fbUserSession = this.A01;
        ((61U) 190.A03(81934)).BF6(fbUserSession, 1SQ.A02, A04(fbUserSession, r13, "dialtone_switcher_default_carrier", 2132022486));
        2pS r4 = 2pQ.A00(r13, 0);
        String strA04 = A04(fbUserSession, r13, "autoflex_optin_reconsider_title_v3", 2132019458);
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r13);
        if (strA04 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
        }
        c1826LGsA0I.A06 = strA04;
        c1826LGsA0I.A03 = MEL.HEADLINE3;
        c1826LGsA0I.A0T(true);
        c1826LGsA0I.AAd(2JS.A07);
        2J8 r6 = 2J8.A05;
        c1826LGsA0I.A0Y(r6, 24.0f);
        2J8 r1 = 2J8.A09;
        c1826LGsA0I.A0Y(r1, 16.0f);
        CallerContext callerContext = A04;
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I, r4);
        String strA05 = A04(fbUserSession, r13, "autoflex_optin_reconsider_description_v3", 2132019455);
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r13);
        if (strA05 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I2).A00 = true;
        }
        c1826LGsA0I2.A06 = strA05;
        c1826LGsA0I2.A03 = MEL.META3;
        c1826LGsA0I2.AAd(2JS.A04);
        c1826LGsA0I2.A0Y(r6, 24.0f);
        2J8 r9 = 2J8.A0A;
        c1826LGsA0I2.A0Y(r9, 10.0f);
        c1826LGsA0I2.A0Y(r1, 16.0f);
        c1826LGsA0I2.A0X(r1, 4.0f);
        AbstractC5347Mmr.A0W(1js.A1M, c1826LGsA0I2, C5174MiE.A00());
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I2, r4);
        String strA06 = A04(fbUserSession, r13, "autoflex_optout_secondary_button", 2132019453);
        String strA07 = A04(fbUserSession, r13, "upsell_continue_button_text", 2132022487);
        MEC mec = MEC.A02;
        LGI lgiA0B = AbstractC5347Mmr.A0B(r13);
        lgiA0B.A0a(strA07);
        lgiA0B.A05 = mec;
        lgiA0B.A07 = r13.A0B(C3755LyE.class, "AutoFlexReconsiderDialogComponent", -1047175806);
        lgiA0B.A0L(r9, 5.0f);
        1Jx r2 = lgiA0B.A0D(callerContext);
        MEC mec2 = MEC.A06;
        LGI lgiA0B2 = AbstractC5347Mmr.A0B(r13);
        lgiA0B2.A0a(strA06);
        lgiA0B2.A05 = mec2;
        lgiA0B2.A07 = r13.A0B(C3755LyE.class, "AutoFlexReconsiderDialogComponent", -1243387526);
        lgiA0B2.A0L(r9, 5.0f);
        1Jx r0 = lgiA0B2.A0D(callerContext);
        2pS r3 = 2pQ.A00(r13, 0);
        r3.A27(r2);
        r3.A27(r0);
        r3.A1Z(2J8.A02, 16.0f);
        AbstractC1603L6w.A1I(r4, r3);
        r4.A1q("AutoFlexOptinDialogComponent");
        r4.A1T(r13.A0B(C3755LyE.class, "AutoFlexReconsiderDialogComponent", 1611659444));
        r4.A0v(0);
        return r4.A22();
    }

    public Object A11(5nA r12, Object obj) {
        int i;
        int i2;
        QuickPerformanceLogger quickPerformanceLoggerA0e;
        String str;
        switch (r12.A01) {
            case -1243387526:
                C3755LyE c3755LyE = r12.A00.A01;
                Object obj2 = c3755LyE.A03;
                i = c3755LyE.A00;
                0Jy r2 = A05;
                i2 = 238954909;
                18k.A0e(r2).markerPoint(238954909, i, "back_button_clicked");
                ((Dialog) obj2).dismiss();
                quickPerformanceLoggerA0e = 18k.A0e(r2);
                str = "reconsider_dialog_dismissed";
                break;
            case -1048037474:
                7Bs.A1G(r12, obj);
                return null;
            case -1047175806:
                1K1 r1 = r12.A00;
                C3755LyE c3755LyE2 = r1.A01;
                1PS r7 = r1.A00;
                C3755LyE c3755LyE3 = c3755LyE2;
                FbUserSession fbUserSession = c3755LyE3.A01;
                NST nst = c3755LyE3.A02;
                Object obj3 = c3755LyE3.A03;
                i = c3755LyE3.A00;
                b7y b7yVar = (b7y) 190.A03(213411);
                ((C4772MbP) 195.A02(131371)).A02("optout_clicked");
                0Jy r3 = A05;
                i2 = 238954909;
                18k.A0e(r3).markerPoint(238954909, i, "not_now_then_continue_button_clicked");
                b7yVar.A01(r7.A0B, fbUserSession, i);
                ((Dialog) obj3).dismiss();
                18k.A0e(r3).markerPoint(238954909, i, "reconsider_dialog_dismissed");
                nst.onDismiss();
                quickPerformanceLoggerA0e = 18k.A0e(r3);
                str = "optin_screen_dismissed";
                break;
            case 1611659444:
                18k.A0e(A05).markerPoint(238954909, r12.A00.A01.A00, "reconsider_dialog_interactable");
                return null;
            default:
                return null;
        }
        quickPerformanceLoggerA0e.markerPoint(i2, i, str);
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A02, Integer.valueOf(this.A00)};
    }
}
