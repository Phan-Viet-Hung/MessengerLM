package X;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lpf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3227Lpf extends 1NX {
    public Context A00;
    public EH7 A01;

    public static final void A03(C3227Lpf c3227Lpf) {
        Intent intent = new Intent();
        Context context = c3227Lpf.A00;
        intent.setClassName(context, "com.facebook.onsitesignals.autofill.AutofillFullScreenActivity");
        intent.putExtra("activity_resource", "open_link");
        intent.putExtra("link_type", (Serializable) duf.A02);
        0e7.A09(context, intent);
    }

    public 1Jx render(2Gk r42) {
        csz.A0q(r42, 0);
        FbUserSession fbUserSessionA00 = ((EnO) 190.A03(82057)).A00(r42.A0D.A0B);
        20X r1 = 1Rt.A02;
        long jA0W = 2J6.A0W();
        1Rt r24 = 2H1.A0l(r1, 1S9.A06(jA0W), 1S9.A06(2J6.A0Y()));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r13 = Fv6.A0R(r1, jA0W);
        ArrayList arrayListA0z2 = 001.A0z();
        String strA0I = 2ZT.A0I(r42, 2132017218);
        5Hc r37 = 5Hc.A0G;
        1js r35 = 1js.A1h;
        L79 l79 = L78.A00;
        arrayListA0z2.add(new FDSText(r35, (L78) l79.A0K(), r37, null, null, strA0I));
        arrayListA0z.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        2JS r18 = 2JS.A04;
        1Rt r14 = 2H1.A0S(r1, 1S9.A05(15.0f));
        ArrayList arrayListA0z3 = 001.A0z();
        EH7 eh7 = this.A01;
        EH7 eh8 = EH7.A05;
        arrayListA0z3.add(new C1834LHb(eh7 == eh8 ? ady.AGv : ady.AGy, EnumC4248MHx.SIZE_20, EnumC4250MHz.FILLED, 1js.A1J, null, false));
        arrayListA0z3.add(new FDSText(r35, (L78) AbstractC1610L7d.A0E(l79, null, null, null, null, null, null, null, Fv6.A0r(), null), 5Hc.A0I, null, null, 2ZT.A0I(r42, eh7 == eh8 ? 2132017186 : 2132017180)));
        arrayListA0z.add(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        1Rt r12 = Fv3.A0U(20Y.A0b(20Y.A0f(2H1.A0P(r1, 1S9.A06(2J6.A0P())), true), true)).A01(new 38p(2Jx.A0B, C6616NOn.A02(fbUserSessionA00, this, 0)));
        ArrayList arrayListA0z4 = 001.A0z();
        LB0 lb0 = new LB0(this, fbUserSessionA00, 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        AbstractC1600L6t.A1N(spannableStringBuilder, r42, this.A01 == eh8 ? 2132017184 : 2132017179);
        spannableStringBuilder.append(' ');
        int length = spannableStringBuilder.length();
        AbstractC1600L6t.A1N(spannableStringBuilder, r42, 2132017185);
        spannableStringBuilder.setSpan(lb0, length, spannableStringBuilder.length(), 33);
        arrayListA0z4.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A07(l79, 1S9.A05(5.0f)), 5Hc.A06, null, null, spannableStringBuilder));
        arrayListA0z.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        return new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
