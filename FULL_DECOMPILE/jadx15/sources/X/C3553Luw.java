package X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Luw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3553Luw extends 1NX {
    public static final 5Dq A09 = 1gz.A0H;
    public final int A00;
    public final 5nA A01;
    public final 5nA A02;
    public final 5nA A03;
    public final MigColorScheme A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final 5Dq A08;

    public C3553Luw(5nA r1, 5nA r2, 5nA r3, 5Dq r4, MigColorScheme migColorScheme, String str, String str2, int i, boolean z) {
        csz.A0n(migColorScheme);
        this.A04 = migColorScheme;
        this.A06 = str;
        this.A05 = str2;
        this.A01 = r1;
        this.A02 = r2;
        this.A03 = r3;
        this.A07 = z;
        this.A00 = i;
        this.A08 = r4;
    }

    public 1Jx render(2Gk r51) {
        C3770LyT c3770LyT;
        csz.A0q(r51, 0);
        MigColorScheme migColorScheme = this.A04;
        20X r2 = Fv3.A0S(migColorScheme, 0);
        1S9 r1 = Fv8.A0n();
        2QH r17 = 2QH.A05;
        1Rt r3 = 2QR.A04(2H1.A0m(r2, r1, 1S9.A07(r17)), C6610NOh.A03(this, 125));
        csz.A0q(r3, 0);
        1Rt r40 = 20Y.A0S(Fv4.A0U(r3, this.A08, migColorScheme), (String) null);
        ArrayList arrayListA0z = 001.A0z();
        2JS r15 = 2JS.A04;
        2JR r35 = 2JR.A08;
        1Rt r9 = 2H1.A09(r2, 2J6.A0N());
        1S9 r8 = 1S9.A07(2QH.A04);
        5nA r7 = this.A03;
        1Rt r29 = 20Y.A02(2QY.A02(1gz.A0D, (5Dq) null, migColorScheme, Fv3.A00(r51, 2J6.A0H())), C6610NOh.A00(Fv6.A0e(r9, r8, Double.doubleToRawLongBits(r7 != null ? 0.0d : r17.A00())), this, 126));
        ArrayList arrayListA0z2 = 001.A0z();
        ArrayList arrayListA0z3 = 001.A0z();
        1i4 r12 = 1i4.A4R;
        1zw r10 = 1zw.A07;
        2HT r11 = 2HT.A0K;
        8zP r4 = Fv6.A0k(r12, r10, Fv5.A0W(2QL.A0R(r2, r15), 2J6.A0J()), r11, migColorScheme);
        AjZ.A00(r4, "tooltip_anchor_key");
        arrayListA0z3.add(r4);
        if (r7 != null) {
            C2595LfS c2595LfSA04 = C3770LyT.A04(r51.A0D);
            c2595LfSA04.A0M();
            String strA0I = this.A05;
            if (strA0I == null || strA0I.length() == 0) {
                strA0I = 2ZT.A0I(r51, 2132028140);
            }
            C3770LyT c3770LyT2 = c2595LfSA04.A01;
            c3770LyT2.A0Q = strA0I;
            String str = this.A06;
            c3770LyT2.A0R = str;
            c3770LyT2.A0E = 16;
            c2595LfSA04.A01.A0D = migColorScheme.FZ9(2QF.A0D);
            int iFZ9 = migColorScheme.FZ9(2QF.A0A);
            C3770LyT c3770LyT3 = c2595LfSA04.A01;
            c3770LyT3.A06 = iFZ9;
            c3770LyT3.A0A = 1;
            c3770LyT3.A07 = this.A00;
            c2595LfSA04.A1n("search_bar_tag");
            c2595LfSA04.A0v(0);
            boolean z = this.A07;
            C3770LyT c3770LyT4 = c2595LfSA04.A01;
            c3770LyT4.A0U = z;
            c2595LfSA04.A1J(this.A02);
            c3770LyT4.A0V = true;
            Object objA02 = 195.A02(98842);
            csz.A0a(objA02);
            Drawable drawableA03 = ((2KU) objA02).A03(2132476380, migColorScheme.FZ9(r11));
            C3770LyT c3770LyT5 = c2595LfSA04.A01;
            c3770LyT5.A0I = drawableA03;
            c3770LyT5.A0M = r7;
            c2595LfSA04.A1Z(2J8.A08, ANR.A01(r17));
            c2595LfSA04.A0H();
            if (str == null || str.length() == 0) {
                c2595LfSA04.A01.A0U = z;
            } else {
                c2595LfSA04.A01.A0T = z;
            }
            C2595LfS.A02(c2595LfSA04);
            c2595LfSA04.A0B();
            c3770LyT = c2595LfSA04.A01;
            csz.A0a(c3770LyT);
        } else {
            1Rt r18 = 2H1.A0T(r2, 1S9.A07(r17));
            ArrayList arrayListA0z4 = 001.A0z();
            2Qm r5 = Fv3.A0h(r51.A0D, migColorScheme, 0);
            String strA0I2 = this.A05;
            if (strA0I2 == null || strA0I2.length() == 0) {
                strA0I2 = 2ZT.A0I(r51, 2132028140);
            }
            r5.A2T(strA0I2);
            r5.A2J(1);
            r5.A26();
            r5.A2G();
            r5.A1o("android.widget.EditText");
            r5.A23();
            7Bt.A1M(r5, arrayListA0z4);
            c3770LyT = new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
        }
        arrayListA0z3.add(c3770LyT);
        arrayListA0z2.add(new 2JV(r2, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, r35, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
