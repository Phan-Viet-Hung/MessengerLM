package X;

import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.zero.cms.ZeroCmsUtil;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3768LyR extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public a7X A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NST A04;
    public static final CallerContext A05 = CallerContext.A0A("ZeroOptinInterstitialComponentSpec");
    public static final 0Jy A07 = 18v.A00(49255);
    public static final 0Jy A06 = AbstractC1601L6u.A0O();

    public C3768LyR() {
        super("ZeroOptinInterstitialComponent");
    }

    public static 1Jx A04(ady adyVar, 1PS r5, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LGS lgs = new LGS(r5);
        LI5 li5 = new LI5();
        ((MYP) li5).A00 = 2;
        li5.A00 = 0Rv.A0C;
        lgs.A01 = li5;
        LI6 li6 = new LI6();
        ((MYP) li6).A00 = 1;
        lgs.A02 = li6;
        LHv lHv = new LHv(r5);
        lHv.A0X(adyVar);
        if (((AbstractC1828LGu) lHv).A03 == null) {
            lHv.A0V();
        }
        lHv.A0Y(EnumC4248MHx.SIZE_20);
        lHv.A0a(1js.A1J);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        iLA ila = new iLA();
        ila.A00 = lHv;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lgs.A00 = ila;
        csz.A0n(str);
        LI5 li7 = lgs.A01;
        li7.A02 = str;
        ((MYP) li7).A00 = 10;
        return lgs.A0D(A05);
    }

    public static String A05(FbUserSession fbUserSession, 1PS r3, String str, int i) {
        return ((ZeroCmsUtil) A07.get()).A04(fbUserSession, str, r3.A0B.getString(i));
    }

    public static void A06(FbUserSession fbUserSession, 1PS r4, NST nst, String str, int i) {
        A07(str, i);
        b7y b7yVar = (b7y) 190.A03(213411);
        ((C4772MbP) 195.A02(131371)).A02("optin_clicked");
        b7yVar.A00(r4.A0B, fbUserSession, i);
        nst.onDismiss();
    }

    public static void A07(String str, int i) {
        18k.A0e(A06).markerPoint(238954909, i, str);
    }

    public 1Jx A0w(1PS r30) {
        int i;
        ady adyVar;
        ady adyVar2;
        a7X a7x = this.A03;
        int i2 = this.A01;
        2pS r4 = 2pQ.A00(r30, 0);
        String str = a7x.A0C;
        if (str.equals("ZeroAutoFlexOptin")) {
            i = 2132672541;
        } else {
            i = 2132672542;
            if (!str.equals("ZeroOlympusOptin")) {
                i = 0;
                ((C4772MbP) 195.A02(131371)).A02("optin_banner_image_failed_to_load");
            }
        }
        TeR teRA04 = Tmc.A04(r30);
        teRA04.A23(i);
        teRA04.A24(new C2348LaX(6));
        teRA04.A0O(2.57f);
        teRA04.A0M();
        r4.A26(teRA04);
        2pS r9 = 2pQ.A00(r30, 0);
        String str2 = a7x.A0C;
        String str3 = a7x.A05;
        if (str2.equals("ZeroAutoFlexOptin")) {
            adyVar = ady.AGG;
            adyVar2 = ady.AG0;
        } else if (str2.equals("ZeroOlympusOptin")) {
            adyVar = ady.AG0;
            adyVar2 = ady.AG5;
            str3 = a7x.A06;
        } else {
            adyVar = null;
            adyVar2 = null;
        }
        2pS r14 = 2pQ.A00(r30, 0);
        String str4 = a7x.A0B;
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r30);
        if (str4 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
        }
        AbstractC5347Mmr.A0b(c1826LGsA0I, str4);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        MDF mdf = MDF.A02;
        AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA00, mdf);
        2J8 r6 = 2J8.A03;
        c1826LGsA0I.A0X(r6, 16.0f);
        c1826LGsA0I.A0X(2J8.A09, 24.0f);
        c1826LGsA0I.A0Y(2J8.A05, 16.0f);
        AbstractC5347Mmr.A0O(CallerContext.A08, c1826LGsA0I, r14);
        1Jx r0 = r14.A22();
        if (adyVar != null && adyVar2 != null) {
            2pS r1 = 2pQ.A00(r30, 0);
            r1.A27(r0);
            r1.A27(A04(adyVar, r30, a7x.A04));
            r1.A27(A04(adyVar2, r30, str3));
            r0 = r1.A22();
        }
        r9.A27(r0);
        2pS r10 = 2pQ.A00(r30, 0);
        String strReplace = a7x.A0A;
        String str5 = a7x.A03;
        boolean zContains = strReplace.contains(0SF.A0b(" ", str5));
        5T1 r13 = AbstractC4916Mdl.A00(r30);
        ((2Ik) r13).A04 = 2JR.A03;
        r13.A1Y(r6, 16.0f);
        if (zContains) {
            strReplace = strReplace.replace(0SF.A0b(" ", str5), "");
        }
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r30);
        c1826LGsA0I2.A06 = 0SF.A0b(strReplace, " ");
        C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGsA0I2, MEL.BODY3);
        c5174MiEA0K.A02(1js.A2C);
        AbstractC5347Mmr.A0a(c1826LGsA0I2, c5174MiEA0K, mdf);
        CallerContext callerContext = A05;
        r13.A27(c1826LGsA0I2.A0D(callerContext));
        SpannableString spannableStringA0I = AbstractC1600L6t.A0I(str5);
        spannableStringA0I.setSpan(new T5b(1), 0, str5 == null ? 0 : str5.length(), 33);
        C1826LGs c1826LGsA0I3 = AbstractC5347Mmr.A0I(r30);
        c1826LGsA0I3.A06 = spannableStringA0I;
        AbstractC5347Mmr.A0W(1js.A0E, c1826LGsA0I3, AbstractC5347Mmr.A0K(c1826LGsA0I3, MEL.BODY3_LINK));
        r13.A27(c1826LGsA0I3.A0D(callerContext));
        AbstractC1603L6w.A1I(r10, r13);
        String str6 = a7x.A08;
        LGI lgiA0B = AbstractC5347Mmr.A0B(r30);
        lgiA0B.A0a(str6);
        lgiA0B.A05 = MEC.A02;
        lgiA0B.A0L(r6, 8.0f);
        AbstractC5347Mmr.A0R(lgiA0B, r30, C3768LyR.class, "ZeroOptinInterstitialComponent");
        AbstractC5347Mmr.A0O(callerContext, lgiA0B, r10);
        String str7 = a7x.A02;
        LGI lgiA0B2 = AbstractC5347Mmr.A0B(r30);
        AbstractC5347Mmr.A0S(lgiA0B2, r30, C3768LyR.class, str7, "ZeroOptinInterstitialComponent");
        AbstractC5347Mmr.A0O(callerContext, lgiA0B2, r10);
        r10.A1Z(2J8.A02, 16.0f);
        AbstractC1603L6w.A1I(r9, r10);
        r9.A0H();
        ((2Ik) r9).A04 = 2JR.A08;
        AbstractC1603L6w.A1I(r4, r9);
        1Jx r11 = AbstractC1604L6x.A0E(r4, r30);
        return i2 == 2 ? new 1Ro(r11, 1Rt.A02, (9B0) null, (XLx) null, (Integer) null, (fum) null, (Function3) null, 1, 9221401712017801216L, 9221401712017801216L, false, false, false, true, true, true) : r11;
    }

    public Object A11(5nA r10, Object obj) {
        int i;
        switch (r10.A01) {
            case -1048037474:
                7Bs.A1G(r10, obj);
                return null;
            case -764388441:
                1K1 r1 = r10.A00;
                C3768LyR c3768LyR = r1.A01;
                1PS r3 = r1.A00;
                C3768LyR c3768LyR2 = c3768LyR;
                FbUserSession fbUserSession = c3768LyR2.A02;
                NST nst = c3768LyR2.A04;
                i = c3768LyR2.A00;
                A06(fbUserSession, r3, nst, "optin_button_from_reconsider_clicked", i);
                A07("reconsider_dialog_dismissed", i);
                break;
            case -411249613:
                1K1 r2 = r10.A00;
                C3768LyR c3768LyR3 = r2.A01;
                1PS r4 = r2.A00;
                C3768LyR c3768LyR4 = c3768LyR3;
                FbUserSession fbUserSession2 = c3768LyR4.A02;
                NST nst2 = c3768LyR4.A04;
                a7X a7x = c3768LyR4.A03;
                int i2 = c3768LyR4.A00;
                18k.A0e(A06).markerPoint(238954909, i2, "not_now_button_clicked");
                2aZ.A01(new RunnableC6346NBv(fbUserSession2, r4, a7x, nst2, i2));
                return null;
            case -80085504:
                1K1 r5 = r10.A00;
                C3768LyR c3768LyR5 = r5.A01;
                1PS r7 = r5.A00;
                C3768LyR c3768LyR6 = c3768LyR5;
                FbUserSession fbUserSession3 = c3768LyR6.A02;
                NST nst3 = c3768LyR6.A04;
                int i3 = c3768LyR6.A00;
                b7y b7yVar = (b7y) 190.A03(213411);
                C4772MbP c4772MbP = (C4772MbP) 195.A02(131371);
                C5232MkB c5232MkB = (C5232MkB) 195.A02(213412);
                c4772MbP.A02("optout_clicked");
                A07("not_now_then_continue_button_clicked", i3);
                b7yVar.A01(r7.A0B, fbUserSession3, i3);
                if (18k.A1Y(1B2.A09(), 36310503941669852L)) {
                    c5232MkB.A0D.set(true);
                }
                A07("reconsider_dialog_dismissed", i3);
                nst3.onDismiss();
                A07("optin_screen_dismissed", i3);
                return null;
            case 826983461:
                1K1 r6 = r10.A00;
                C3768LyR c3768LyR7 = r6.A01;
                1PS r8 = r6.A00;
                C3768LyR c3768LyR8 = c3768LyR7;
                FbUserSession fbUserSession4 = c3768LyR8.A02;
                NST nst4 = c3768LyR8.A04;
                i = c3768LyR8.A00;
                A06(fbUserSession4, r8, nst4, "optin_button_clicked", i);
                break;
            default:
                return null;
        }
        18k.A0e(A06).markerPoint(238954909, i, "optin_screen_dismissed");
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, Integer.valueOf(this.A00), this.A03, Integer.valueOf(this.A01)};
    }
}
