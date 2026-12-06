package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ltc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3472Ltc extends 1NX {
    public final NTE A00;
    public final CharSequence A01;
    public final int A02;
    public final int A03;
    public final Drawable A04;
    public final FbUserSession A05;
    public final 1Rt A06;
    public final 20V A07;
    public final MigColorScheme A08;
    public final ThreadThemeInfo A09;
    public final CharSequence A0A;
    public final Integer A0B;
    public final String A0C;
    public final boolean A0D;

    public C3472Ltc(Drawable drawable, FbUserSession fbUserSession, 1Rt r6, 20V r7, NTE nte, MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo, CharSequence charSequence, CharSequence charSequence2, Integer num, String str, int i) {
        csz.A0n(fbUserSession);
        csz.A0o(nte);
        csz.A0q(migColorScheme, 12);
        this.A05 = fbUserSession;
        this.A00 = nte;
        this.A07 = r7;
        this.A0A = charSequence;
        this.A04 = drawable;
        this.A01 = charSequence2;
        this.A0B = num;
        this.A02 = i;
        this.A03 = 268435459;
        this.A0D = true;
        this.A0C = str;
        this.A08 = migColorScheme;
        this.A09 = threadThemeInfo;
        this.A06 = r6;
    }

    public 1Jx render(2Gk r29) {
        int iFZ9;
        csz.A0q(r29, 0);
        r29.A09(1950300727, 0);
        try {
            2Vu r11 = AbstractC1602L6v.A0X(r29, C1617L7k.A04(this, 71));
            r29.A09(1950300728, 0);
            MWW mww = (MWW) L75.A02(r29, new Object[0], 119);
            r29.A07();
            4iJ r2 = (4iJ) 190.A03(98321);
            ThreadThemeInfo threadThemeInfo = this.A09;
            MigColorScheme migColorScheme = this.A08;
            int iA00 = 4iJ.A00(migColorScheme, threadThemeInfo);
            Integer num = this.A0B;
            int iIntValue = num != null ? num.intValue() : r2.A03(migColorScheme, threadThemeInfo);
            1Rt r16 = 2QL.A0Q(1Rt.A02, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            1PS r0 = r29.A0D;
            C2595LfS c2595LfSA04 = C3770LyT.A04(r0);
            c2595LfSA04.A1p("search_bar");
            c2595LfSA04.A01.A0P = mww;
            c2595LfSA04.A0v(iA00);
            CharSequence charSequence = this.A0A;
            C3770LyT c3770LyT = c2595LfSA04.A01;
            c3770LyT.A0Q = charSequence;
            c3770LyT.A0R = this.A01;
            c3770LyT.A06 = this.A02;
            c2595LfSA04.A01.A0E = 2R4.A04(this.A07).textSizeSp;
            if (threadThemeInfo == null || (iFZ9 = threadThemeInfo.A0Q) == 0) {
                iFZ9 = migColorScheme.FZ9(2QF.A0B);
            }
            C3770LyT c3770LyT2 = c2595LfSA04.A01;
            c3770LyT2.A0D = iFZ9;
            c3770LyT2.A0A = 1;
            c2595LfSA04.A01.A0M = new 2LP((1PS) null, (Function0) null, L89.A00(r11, this, r29, 46));
            c2595LfSA04.A01.A0L = new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r29, this, 102));
            c2595LfSA04.A1J(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r29, this, 103)));
            boolean z = this.A0D;
            C3770LyT c3770LyT3 = c2595LfSA04.A01;
            c3770LyT3.A0U = z;
            c3770LyT3.A0T = false;
            c2595LfSA04.A1T(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r29, this, 104)));
            c2595LfSA04.A1N(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r29, this, 105)));
            c2595LfSA04.A01.A07 = this.A03;
            c2595LfSA04.A1n(this.A0C);
            c2595LfSA04.A0Q(1.0f);
            C2595LfS.A02(c2595LfSA04);
            c2595LfSA04.A0B();
            C3770LyT c3770LyT4 = c2595LfSA04.A01;
            if (c3770LyT4 != null) {
                arrayListA0z.add(c3770LyT4);
            }
            if (!4HX.A1X(r11)) {
                Drawable drawable = this.A04;
                int iChD = migColorScheme.ChD();
                2KG r3 = AbstractC1601L6u.A0I(drawable, r0);
                r3.A23(iChD);
                r3.A0u(2130971590);
                2J8 r15 = 2J8.A07;
                2QH r1 = 2QH.A05;
                r3.A1Y(r15, ANR.A01(r1));
                Fv5.A1K(r3, r1);
                r3.A1I(new 2LP((1PS) null, (Function0) null, L89.A00(r11, this, r29, 45)));
                r3.A0x(2132028907);
                Fv3.A1N(r3);
                r3.A1y(true);
                ANS.A18(r3, arrayListA0z);
            }
            2JV r12 = new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            5op r4 = 5aS.A04(r0);
            r4.A24(this.A05);
            5aS r5 = r4.A01;
            r5.A0I = false;
            r4.A1u(true);
            r4.A1m(charSequence);
            r4.A0t(2132028906);
            ((3DF) r4).A00.A0R().A0C(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(mww, this, 101)));
            r4.A26(migColorScheme);
            r4.A25(r12);
            r4.A27(1i2.A02);
            r5.A00 = iA00;
            r5.A02 = iIntValue;
            r5.A01 = iIntValue;
            r4.A28(new C5797Mvh(this, 2));
            2Ii.A00(r4, this.A06);
            return r4.A23();
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
