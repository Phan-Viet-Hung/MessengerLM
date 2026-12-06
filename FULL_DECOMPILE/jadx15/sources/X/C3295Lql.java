package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import com.facebook.payments.p2m.nux.model.P2mNuxValuePropModel;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3295Lql extends 1NX {
    public static final int A03 = 2QH.A04.A00() * 2;
    public FbUserSession A00;
    public Q9h A01;
    public P2mNuxModel A02;

    public 1Jx render(2Gk r55) {
        csz.A0q(r55, 0);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        02y[] r19 = Fv9.A1b();
        2JS r48 = 2JS.A04;
        20X r7 = 1Rt.A02;
        1Rt r44 = 20Y.A0G(r7, migColorSchemeA0H.DYZ());
        ArrayList arrayListA0z = 001.A0z();
        P2mNuxModel p2mNuxModel = this.A02;
        Drawable drawableA0F = 2ZT.A0F(r55, p2mNuxModel.A00);
        1Rt r9 = Fv6.A0c(r7, 1S9.A05(80.0f), 2J6.A0P());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        Fv5.A19(drawableA0F, scaleType, r9, arrayListA0z, true);
        String str = p2mNuxModel.A03;
        csz.A0a(str);
        1PS r8 = r55.A0D;
        2Qm r1 = Fv3.A0h(r8, migColorSchemeA0H, 0);
        r1.A2Z(false);
        r1.A2S(migColorSchemeA0H);
        r1.A2T(str);
        r1.A2R(20V.A06);
        r1.A27();
        float f = A03;
        r1.A0l(f);
        2QH r10 = 2QH.A07;
        r1.A0k(ANR.A01(r10));
        r1.A23();
        Fv7.A1Q(r1, arrayListA0z);
        String str2 = p2mNuxModel.A02;
        csz.A0a(str2);
        2Qm r2 = Fv3.A0h(r8, migColorSchemeA0H, 0);
        r2.A2Z(false);
        r2.A2S(migColorSchemeA0H);
        r2.A2T(str2);
        r2.A2G();
        r2.A26();
        r2.A0l(f);
        r2.A0k(ANR.A01(r10));
        r2.A23();
        Fv7.A1Q(r2, arrayListA0z);
        ImmutableList immutableList = p2mNuxModel.A01;
        csz.A0a(immutableList);
        1zx r11 = (1zx) 195.A02(98841);
        long jA0J = 2J6.A0J();
        1Rt r34 = Fv6.A0P(r7, jA0J);
        ArrayList arrayListA0z2 = 001.A0z();
        DPY dpyA0V = 18l.A0V(immutableList);
        while (dpyA0V.hasNext()) {
            P2mNuxValuePropModel p2mNuxValuePropModel = (P2mNuxValuePropModel) dpyA0V.next();
            1Rt r22 = Fv6.A0a(r7, 1S9.A06(jA0J), jA0J);
            ArrayList arrayListA0z3 = 001.A0z();
            Fv5.A19(r11.A0B(p2mNuxValuePropModel.A01, p2mNuxValuePropModel.A00), scaleType, Fv6.A0Q(r7, 2J6.A0Y()), arrayListA0z3, true);
            ArrayList arrayListA0z4 = 001.A0z();
            2Qm r0 = Fv3.A0h(r8, migColorSchemeA0H, 0);
            r0.A2Z(false);
            r0.A2T(p2mNuxValuePropModel.A03);
            r0.A29();
            r0.A27();
            Fv5.A1N(r0, 2QH.A05);
            7Bt.A1M(r0, arrayListA0z4);
            2Qm r3 = Fv3.A0h(r8, migColorSchemeA0H, 0);
            r3.A2Z(false);
            r3.A2T(p2mNuxValuePropModel.A02);
            r3.A2F();
            r3.A26();
            7Bt.A1M(r3, arrayListA0z4);
            arrayListA0z3.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        arrayListA0z.add(new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        2JR r26 = 2JR.A05;
        1Rt r4 = 2H1.A02(2QL.A0Q(r7, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null));
        2QH r12 = 2QH.A06;
        1Rt r21 = Fv9.A0Q(r4, r12);
        ArrayList arrayListA0z5 = 001.A0z();
        String str3 = p2mNuxModel.A04;
        Q9h q9h = this.A01;
        if (str3 != null) {
            G0D g0dA04 = G0C.A04(r8);
            g0dA04.A25(migColorSchemeA0H);
            g0dA04.A26("");
            g0dA04.A27(str3);
            g0dA04.A01.A01 = q9h;
            arrayListA0z5.add(g0dA04.A23());
        }
        String str4 = p2mNuxModel.A05;
        if (str4 != null) {
            Htl htlA04 = Htk.A04(r8);
            htlA04.A27(str4);
            htlA04.A26("");
            Fv5.A1M(htlA04, 2QH.A05);
            Fv5.A1N(htlA04, r12);
            htlA04.A0l(ANR.A01(2QH.A03));
            htlA04.A01.A00 = null;
            htlA04.A25(migColorSchemeA0H);
            arrayListA0z5.add(htlA04.A23());
        }
        arrayListA0z.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r26, (5tT) null, (String) null, arrayListA0z5, false));
        return Fv3.A0Y(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, r48, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r19);
    }
}
