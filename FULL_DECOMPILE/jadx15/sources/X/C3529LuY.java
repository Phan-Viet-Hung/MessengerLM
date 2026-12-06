package X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LuY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3529LuY extends 1NX {
    public static final CallerContext A06 = CallerContext.A0A("MigXmaThreeColumnListItemLayoutSpec");
    public MigColorScheme A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    private final C3753LyC A03(Layout.Alignment alignment, FbUserSession fbUserSession, 65P r7, MigColorScheme migColorScheme, CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return null;
        }
        C2589LfM c2589LfMA04 = C3753LyC.A04(r7.BMg());
        c2589LfMA04.A23(fbUserSession);
        C3753LyC c3753LyC = c2589LfMA04.A01;
        c3753LyC.A08 = charSequence;
        c3753LyC.A01 = 1;
        c2589LfMA04.A0E();
        C3753LyC c3753LyC2 = c2589LfMA04.A01;
        c3753LyC2.A02 = alignment;
        c3753LyC2.A06 = z ? 20V.A0E : 20V.A02;
        c3753LyC2.A05 = z ? 2QF.A0B : 2QF.A0D;
        c3753LyC2.A07 = migColorScheme;
        c2589LfMA04.A0g(z2 ? 40.0f : 25.0f);
        c2589LfMA04.A0J();
        3DF.A05(c2589LfMA04.A02, c2589LfMA04.A03, 1);
        c2589LfMA04.A0B();
        return c2589LfMA04.A01;
    }

    public 1Jx render(2Gk r31) {
        csz.A0q(r31, 0);
        1BX r2 = 18m.A0F();
        1PS r1 = r31.A0D;
        FbUserSession fbUserSessionA08 = 392.A08(r1.A0B, r2);
        20X r4 = 1Rt.A02;
        1Rt r19 = 2H1.A02(2H1.A0F(r4, Fv5.A0s()));
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A02;
        8f2 r7 = 8f0.A05(r1);
        2Qr r3 = AbstractC1602L6v.A0T();
        r3.A03(2132344883);
        r3.A0M = 8f6.A05;
        ANS.A1A(r7, r3);
        Fv4.A1B(r7, str, (java.util.Map) null);
        r7.A28(A06);
        r7.A0f(28.0f);
        r7.A0S(28.0f);
        r7.A0l(12.0f);
        r7.A0E();
        ANS.A1B(r7, arrayListA0z);
        2JR r14 = 2JR.A08;
        1Rt r8 = 2QL.A0Q(2H1.A0M(r4, Fv5.A0m()), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        String str2 = this.A01;
        MigColorScheme migColorScheme = this.A00;
        boolean z = this.A05;
        C3753LyC c3753LyCA03 = A03(Layout.Alignment.ALIGN_NORMAL, fbUserSessionA08, r31, migColorScheme, str2, z, true);
        if (c3753LyCA03 != null) {
            arrayListA0z2.add(c3753LyCA03);
        }
        C3753LyC c3753LyCA04 = A03(Layout.Alignment.ALIGN_CENTER, fbUserSessionA08, r31, migColorScheme, this.A03, z, false);
        if (c3753LyCA04 != null) {
            arrayListA0z2.add(c3753LyCA04);
        }
        C3753LyC c3753LyCA05 = A03(Layout.Alignment.ALIGN_OPPOSITE, fbUserSessionA08, r31, migColorScheme, this.A04, z, false);
        if (c3753LyCA05 != null) {
            arrayListA0z2.add(c3753LyCA05);
        }
        arrayListA0z.add(new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r14, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
