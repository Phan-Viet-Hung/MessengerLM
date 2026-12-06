package X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lui, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3539Lui extends 1NX {
    public static final CallerContext A07 = CallerContext.A0A("GamesDiscoveryHorizonWorldsGridItemComponent");
    public FbUserSession A00;
    public C2436Lbx A01;
    public C4349MLu A02;
    public ThreadKey A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;

    public static final void A03(1PS r4, String str, java.util.Map map) {
        Uri.Builder builderBuildUpon = 09E.A04(str).buildUpon();
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            builderBuildUpon.appendQueryParameter(001.A0p(entryA1A), (String) entryA1A.getValue());
        }
        Uri uriBuild = builderBuildUpon.build();
        csz.A0a(uriBuild);
        0e7.A07(r4.A0B, 4HW.A0F(uriBuild));
    }

    public 1Jx render(2Gk r68) {
        csz.A0q(r68, 0);
        19I r3 = 19H.A00(166454);
        20X r14 = 1Rt.A02;
        long jA07 = 2J6.A07();
        1Rt r57 = 2QR.A07(20Y.A0T(2H1.A0m(r14, 1S9.A06(jA07), Fv5.A0u()), L89.A00(r3, this, r68, 35)), C6616NOn.A02(r3, this, 60), 0.0f, 0.0f);
        ArrayList arrayListA0z = 001.A0z();
        C2436Lbx c2436Lbx = this.A01;
        String str = c2436Lbx.A05;
        int i = c2436Lbx.A01;
        float fA04 = AbstractC1601L6u.A04(r68, 8.0f);
        2Qp r5 = Fv3.A0J(HqC.A0K(), 8f6.A01(fA04, fA04, fA04, fA04));
        1PS r7 = r68.A0D;
        8f2 r1 = 8f0.A05(r7);
        r1.A24(09E.A04(str));
        r1.A26(r5);
        r1.A23(1.0f);
        r1.A0M();
        r1.A28(A07);
        ArrayList arrayListA0w = 18l.A0w(Fv5.A0C(r1));
        2JR r52 = 2JR.A03;
        2JS r51 = 2JS.A04;
        1Rt r6 = 2QL.A02(2QL.A06(r14));
        long jA09 = 2J6.A09();
        1Rt r8 = AbstractC1603L6w.A0L(r6, jA09);
        GradientDrawable gradientDrawableA08 = Fv4.A08(0);
        gradientDrawableA08.setCornerRadius(8.0f);
        AbstractC5343Mmn.A0H(gradientDrawableA08, 1js.A1F, r7);
        1Rt r46 = 20Y.A02(gradientDrawableA08, r8);
        ArrayList arrayListA0z2 = 001.A0z();
        C1837LHk c1837LHk = C1837LHk.A00;
        String strValueOf = String.valueOf(i);
        MEE mee = MEE.A02;
        ady adyVar = ady.A9v;
        LH8 lh8 = new LH8("FDSInfoChip");
        lh8.A03 = strValueOf;
        lh8.A02 = c1837LHk;
        lh8.A01 = mee;
        lh8.A00 = adyVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(lh8);
        arrayListA0w.add(new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, r52, (5tT) null, (String) null, arrayListA0z2, false));
        ArrayList arrayListA10 = Fv5.A10(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false), arrayListA0z);
        String str2 = c2436Lbx.A06;
        20V r31 = 20V.A0E;
        2QF r29 = 2QF.A0B;
        MigColorScheme migColorScheme = this.A04;
        1Rt r26 = Fv6.A0R(r14, jA09);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        5dD r24 = 1VA.A03;
        2QN r28 = 2QN.A04;
        arrayListA10.add(new 2QO(alignment, truncateAt, r24, (5nA) null, r26, (2Qs) null, r28, r29, (5Dq) null, r31, migColorScheme, (4Yd) null, (4Yc) null, str2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        String strA0b = 0SF.A0b(String.format(Locale.US, "%.1f", Dhh.A1b(Double.valueOf(((double) c2436Lbx.A00) / 1000.0d), 1)), "K");
        ArrayList arrayListA0z3 = 001.A0z();
        MigColorScheme migColorScheme2 = this.A04;
        arrayListA0z3.add(Fv6.A0k(1i4.A40, 1zw.A07, Fv6.A0V(2QL.A03(2QL.A0Q(Fv7.A0V(r14), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null)), 1S9.A04(jA07, -1)), 2HT.A0K, migColorScheme2));
        arrayListA0z3.add(new 2QO(alignment, truncateAt, r24, (5nA) null, (1Rt) null, (2Qs) null, r28, 2QF.A0D, (5Dq) null, 20V.A04, migColorScheme2, (4Yd) null, (4Yc) null, strA0b, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        arrayListA10.add(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
        return new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
