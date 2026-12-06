package X;

import android.R;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lme, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3040Lme extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;
    public C4974Mei A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;
    public Function0 A06;

    public 1Jx render(2Gk r54) {
        QqW gjs;
        csz.A0q(r54, 0);
        1cg r1 = MV7.A00;
        MigColorScheme migColorScheme = this.A03;
        csz.A0q(migColorScheme, 0);
        Integer numValueOf = csz.A1A(migColorScheme.FZH(r1)) ? Integer.valueOf(migColorScheme.FZ9(2QF.A09)) : null;
        r54.A09(-1322393326, 0);
        try {
            2Qp r3 = (2Qp) 2Gp.A00(r54, new Fvh(numValueOf, 25), new Object[]{numValueOf});
            r54.A07();
            int iCfx = migColorScheme.Cfx();
            long jA0G = 2J6.A0G();
            1PS r10 = r54.A0D;
            1PW r8 = r10.A0E;
            csz.A0q(r8, 1);
            float fA00 = 2J6.A00(r8, jA0G);
            float fA01 = 18m.A00(r10.A0B);
            long jA0d = 2J6.A0d(46);
            csz.A0q(r8, 1);
            int iA00 = 2J6.A00(r8, jA0d);
            boolean zA1A = csz.A1A(migColorScheme.FZH(AbstractC5012MfL.A01));
            r54.A09(-1322393325, 0);
            d1d d1dVar = (d1d) 2Gp.A00(r54, new fbZ(fA01, fA00, iA00, 0, zA1A), new Object[]{Boolean.valueOf(zA1A), Float.valueOf(fA01), Float.valueOf(fA00), Integer.valueOf(iA00)});
            r54.A07();
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[] iArr = {R.attr.state_pressed};
            GradientDrawable gradientDrawableA08 = Fv4.A08(0);
            gradientDrawableA08.setCornerRadius(fA00);
            gradientDrawableA08.setColor(iCfx);
            stateListDrawable.addState(iArr, gradientDrawableA08);
            GradientDrawable gradientDrawableA09 = Fv4.A08(0);
            gradientDrawableA09.setCornerRadius(fA00);
            gradientDrawableA09.setColor(0);
            stateListDrawable.addState(new int[0], gradientDrawableA09);
            20X r9 = this.A01;
            if (r9 == null) {
                r9 = 1Rt.A02;
            }
            ArrayList arrayListA0z = 001.A0z();
            20X r6 = 1Rt.A02;
            1Rt r13 = 2QL.A06(r6);
            long jA06 = Fv5.A06(-iA00);
            arrayListA0z.add(new 2IP(20Y.A02(d1dVar, 2QL.A0O(r13, 1S9.A06(jA06), 1S9.A06(jA06), 1S9.A06(jA06), 1S9.A06(jA06))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            2JS r47 = 2JS.A04;
            1Rt r2 = Fv3.A0U(20Y.A0N(20Y.A02(stateListDrawable, 2H1.A0U(2H1.A09(r6, 2J6.A0A()), Fv5.A0l())), Fv5.A0s()));
            String str = this.A05;
            1Rt r42 = 20Y.A0T(2Jv.A07(r2, str), new FzT(this, 115));
            ArrayList arrayListA0z2 = 001.A0z();
            FbUserSession fbUserSession = this.A00;
            String str2 = this.A04;
            1Rt r4 = AbstractC1602L6v.A0b(r6);
            csz.A0q(fbUserSession, 0);
            csz.A0f(str2);
            if (r3 == null) {
                gjs = new QqW(fbUserSession, r4, 0.0f, 2132479400, 0);
            } else {
                gjs = new GJS();
                ((GJS) gjs).A00 = r3;
                ((GJS) gjs).A02 = str2;
                ((GJS) gjs).A01 = r4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            arrayListA0z2.add(gjs);
            20V r22 = 20V.A0E;
            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0I(r6, Fv6.A0u(4)), (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, r22, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z.add(new 2JV(r42, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r47, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r54.A07();
            throw th;
        }
    }
}
