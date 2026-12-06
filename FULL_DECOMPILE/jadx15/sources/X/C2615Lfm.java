package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lfm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2615Lfm extends 1NX {
    public FbUserSession A00;

    public 1Jx render(2Gk r34) {
        int[] iArr;
        Tmc tmcA24;
        boolean zA1Y = 18k.A1Y(18k.A0X(r34, 0), 72339588705750197L);
        if (zA1Y) {
            int i = -2236423;
            int i2 = -263425;
            int i3 = -1773058;
            if (1k7.A03(r34.A0D.A0B)) {
                i = -14736832;
                i2 = -14468469;
                i3 = -14667956;
            }
            iArr = new int[]{i, i2, i3};
        } else {
            iArr = new int[]{-9058581, -7145784};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setShape(0);
        02y[] r10 = Fv9.A1b();
        2JR r28 = 2JR.A03;
        2JS r27 = 2JS.A04;
        20X r4 = 1Rt.A02;
        1Rt r23 = 2H1.A0U(20Y.A02(gradientDrawable, r4), 1S9.A05(46.0f));
        ArrayList arrayListA0z = 001.A0z();
        if (18k.A1Y(1B2.A06(), 72339099080130600L)) {
            TeR teRA04 = Tmc.A04(r34.A0D);
            teRA04.A23(2132672526);
            teRA04.A24(new C2348LaX(0));
            teRA04.A0f(110.0f);
            teRA04.A0S(110.0f);
            teRA04.A0B();
            tmcA24 = teRA04.A00;
        } else if (zA1Y) {
            CallerContext callerContextA0A = CallerContext.A0A("EditorLoadingComponent");
            1Rt r12 = Fv6.A0M(2H1.A09(r4, 2J6.A0N()), 2J6.A0c(9.0f));
            ArrayList arrayListA0z2 = 001.A0z();
            1PS r5 = r34.A0D;
            C1821LGn c1821LGnA0G = AbstractC5347Mmr.A0G(r5);
            c1821LGnA0G.A01 = EnumC4155MDz.A03;
            LH3.A09(callerContextA0A, c1821LGnA0G, arrayListA0z2);
            arrayListA0z.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r5);
            String strA0M = AbstractC5347Mmr.A0M(c1826LGsA0I, 2132023605);
            if (strA0M != null) {
                c1826LGsA0I.A06 = strA0M;
            }
            c1826LGsA0I.A03 = MEL.HEADLINE2;
            c1826LGsA0I.A0T(true);
            AbstractC5347Mmr.A0W(1js.A1h, c1826LGsA0I, C5174MiE.A00());
            c1826LGsA0I.A0Q("A11yLoadingAvatarTag");
            tmcA24 = c1826LGsA0I.A0D(CallerContext.A08);
        } else {
            1PS r6 = r34.A0D;
            Context context = r6.A0B;
            Drawable drawable = context.getDrawable(2132541730);
            if (drawable == null) {
                throw 001.A0P();
            }
            1js r3 = 1js.A09;
            drawable.setTint(Fv5.A01(r3, r6));
            Drawable drawable2 = context.getDrawable(2132541731);
            if (drawable2 == null) {
                throw 001.A0P();
            }
            drawable2.setTint(Fv5.A01(r3, r6));
            1Rt r13 = Fv6.A0M(2H1.A09(r4, 2J6.A0N()), 2J6.A0c(9.0f));
            ArrayList arrayListA0z3 = 001.A0z();
            Fv5.A1A(drawable, Fv4.A0S(r4, 2J6.A0P()), arrayListA0z3);
            Fv5.A1A(drawable2, ANS.A0P(Fv4.A0S(r4, 2J6.A0Z()), 2J6.A0c(15.0f)), arrayListA0z3);
            arrayListA0z.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            2RU r1 = 1Rq.A04(r6, 0);
            r1.A2E(2132023605);
            r1.A2A(36.0f);
            r1.A2C(Fv5.A01(r3, r6));
            r1.A26();
            r1.A1n("A11yLoadingAvatarTag");
            tmcA24 = r1.A24();
        }
        if (tmcA24 != null) {
            arrayListA0z.add(tmcA24);
        }
        return Fv3.A0Y(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r10);
    }
}
