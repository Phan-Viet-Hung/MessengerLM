package X;

import android.text.Layout;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3081LnJ extends 1NX {
    public C2453LcK A00;
    public MigColorScheme A01;
    public Locale A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Code duplicated, block: B:38:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0040  */
    public 1Jx render(2Gk r83) {
        boolean z;
        String strA0J;
        String strA0y;
        String str;
        boolean zIs24HourFormat = DateFormat.is24HourFormat(Fv3.A0N(r83).A0B);
        r83.A09(322804932, 0);
        try {
            C2453LcK c2453LcK = this.A00;
            Long lValueOf = Long.valueOf(c2453LcK.A00);
            Locale locale = this.A02;
            String strA15 = AbstractC1602L6v.A15(r83, C6565NMn.A00(this, 17, zIs24HourFormat), new Object[]{lValueOf, locale, Boolean.valueOf(zIs24HourFormat)});
            if (this.A07) {
                z = c2453LcK.A0A;
            }
            String strA0I = 2ZT.A0I(r83, 2132040517);
            if (z) {
                strA0J = null;
            } else if (c2453LcK.A09) {
                strA0J = 2ZT.A0I(r83, 2132040531);
            } else if (strA15 != null) {
                strA0J = 2ZT.A0J(r83, Uvi.A04(locale).A05(strA15), 2132040532);
            } else {
                strA0J = null;
            }
            MigColorScheme migColorScheme = this.A01;
            int iFZ9 = migColorScheme.FZ9(1gz.A0G);
            1Rt r3 = 1Rt.A02;
            if (this.A04 != null) {
                1Rt r2 = Fv3.A0U(r3);
                boolean z2 = this.A05;
                r3 = L8W.A00(20Y.A0g(r2, z2), this, 100);
                if (z2) {
                    r3 = 20Y.A0G(r3, iFZ9);
                }
            }
            1Rt r4 = r3.A00(AbstractC4482MRh.A00(r83, this.A03));
            2JS r76 = 2JS.A04;
            1Rt r7 = 2H1.A0m(2QL.A01(r3), Fv5.A0m(), Fv5.A0u());
            if (strA0J != null) {
                str = c2453LcK.A06;
                strA0y = Fv5.A0y(r83, str, strA0J, 2132040530);
            } else {
                strA0y = c2453LcK.A06;
                str = strA0y;
            }
            1Rt r6 = 2Jv.A07(r7, strA0y);
            String str2 = null;
            if (z) {
                str2 = strA0I;
            }
            1Rt r71 = 2Jv.A02(2Jv.A08(r6, str2)).A00(r4);
            ArrayList arrayListA0z = 001.A0z();
            String str3 = c2453LcK.A01;
            String str4 = c2453LcK.A07;
            20V r14 = 20V.A0C;
            long jA0D = 2J6.A0D();
            String strA02 = this.A06 ? AbstractC5298Mls.A02(migColorScheme, c2453LcK.A04, c2453LcK.A05) : null;
            long jA07 = 2J6.A07();
            1Rt r8 = 2Jv.A03(r3);
            C3103Lnf c3103Lnf = new C3103Lnf();
            c3103Lnf.A06 = str3;
            c3103Lnf.A07 = str4;
            c3103Lnf.A04 = r14;
            c3103Lnf.A05 = migColorScheme;
            c3103Lnf.A01 = jA0D;
            c3103Lnf.A08 = strA02;
            c3103Lnf.A00 = 32.0f;
            c3103Lnf.A02 = jA07;
            c3103Lnf.A03 = r8;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3103Lnf);
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r5 = 2Jv.A01(2H1.A0I(2QL.A0Q(r3, (1S9) null, fValueOf, fValueOf, (Float) null), Fv5.A0l()));
            ArrayList arrayListA0z2 = 001.A0z();
            2QF r26 = 2QF.A0B;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            2Qs r24 = 2Qs.A04;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r21 = 1VA.A03;
            2QN r25 = 2QN.A04;
            arrayListA0z2.add(new 2QO(alignment, truncateAt, r21, (5nA) null, (1Rt) null, r24, r25, r26, (5Dq) null, r14, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            if (z) {
                arrayListA0z2.add(new 2QO(alignment, truncateAt, r21, (5nA) null, (1Rt) null, r24, r25, 2QF.A09, (5Dq) null, 20V.A05, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            } else if (strA0J != null) {
                arrayListA0z2.add(new 2QO(alignment, truncateAt, r21, (5nA) null, (1Rt) null, r24, r25, 2QF.A0D, (5Dq) null, 20V.A04, migColorScheme, (4Yd) null, (4Yc) null, strA0J, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            }
            arrayListA0z.add(new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r71, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r76, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r83.A07();
            throw th;
        }
    }
}
