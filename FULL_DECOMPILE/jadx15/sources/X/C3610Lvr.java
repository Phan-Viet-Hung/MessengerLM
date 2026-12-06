package X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3610Lvr extends 1NX {
    public int A00;
    public 1Jx A01;
    public 1Rt A02;
    public hVi A03;
    public MigColorScheme A04;
    public boolean A05;
    public static final 20V A07 = 20V.A07;
    public static final 20V A06 = 20V.A02;

    public static final int A03(2tQ r5, C3610Lvr c3610Lvr, long j) {
        hVi hvi = c3610Lvr.A03;
        int i = hvi.A0c;
        int i2 = hvi.A0d;
        int i3 = i2 - hvi.A0e;
        int i4 = hvi.A06;
        int i5 = i + ((i3 - i4) / 2);
        if (!hvi.A0y) {
            i5 += i4;
        }
        int i6 = (i2 - hvi.A0H) - i5;
        20X r2 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(c3610Lvr.A04(r5));
        5y9 r0 = 9GH.A00(Fv7.A0d(r2, arrayListA0z), r5, j);
        return i6 - (r0 != null ? r0.getHeight() : 0);
    }

    private final 2JV A04(65P r6) {
        1Rt r2;
        long jA0H;
        hVi hvi = this.A03;
        if (hvi.A0x) {
            return AbstractC5319MmO.A04(r6, 2QL.A01(1Rt.A02), hvi, this.A04, this.A05);
        }
        boolean z = hvi.A0v;
        MigColorScheme migColorScheme = this.A04;
        20X r3 = 1Rt.A02;
        if (z) {
            r2 = 2H1.A02(r3);
            jA0H = Fv5.A06(hvi.A02);
        } else {
            r2 = 2H1.A02(2H1.A09(r3, 2ZT.A02(r6)));
            jA0H = 2J6.A0H();
        }
        return AbstractC5319MmO.A05(r6, r2, migColorScheme, jA0H);
    }

    public static final 1Rq A05(Typeface typeface, 2tQ r17, C3610Lvr c3610Lvr, float f, int i, int i2) {
        int iFzs;
        long jA03 = Fv3.A03((18.0f * f) / i);
        long jA04 = Fv3.A03(f);
        int iFzs2 = r17.Fzs(jA04);
        csz.A0q(typeface, 1);
        TextPaint textPaint = new TextPaint();
        textPaint.setTypeface(typeface);
        textPaint.setTextSize(iFzs2);
        int fontMetricsInt = textPaint.getFontMetricsInt(null) * 18;
        String strA0I = 2ZT.A0I(r17, 2132036006);
        int iA00 = 2ZT.A00(r17, c3610Lvr.A03.A0i.introBody);
        2Qs r13 = 2Qs.A02;
        if (f > 12.0f) {
            iFzs = Integer.MAX_VALUE;
        } else {
            iFzs = i2 / r17.Fzs(jA03);
            if (iFzs < 1) {
                iFzs = 1;
            }
        }
        return 8hY.A03(typeface, TextUtils.TruncateAt.END, r17, 2H1.A0B(1Rt.A02, Fv5.A06(fontMetricsInt)), r13, 1S9.A06(jA03), strA0I, iA00, 0, iFzs, -11617328, jA04);
    }

    public 1Jx render(2Gk r20) {
        int i;
        C2932Lku c2932Lku;
        2JS r13 = Fv3.A0r(r20, 0);
        1Rt r1 = this.A02;
        20X r2 = 1Rt.A02;
        1Rt r9 = r1.A00(2H1.A02(r2));
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(A04(r20));
        1Jx r0 = this.A01;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        hVi hvi = this.A03;
        boolean z = hvi.A0u;
        int i2 = this.A00;
        if (z) {
            if (i2 != 0) {
                i = i2 == 1 ? 30 : 29;
            }
            c2932Lku = new 2tA(r2, L7H.A02(this, i));
            arrayListA0z.add(c2932Lku);
        } else if (i2 <= 1 || !hvi.A16) {
            MigColorScheme migColorScheme = this.A04;
            long jA06 = Fv5.A06(hvi.A05);
            csz.A0q(migColorScheme, 0);
            c2932Lku = new C2932Lku();
            c2932Lku.A02 = migColorScheme;
            c2932Lku.A00 = i2;
            c2932Lku.A04 = true;
            c2932Lku.A03 = false;
            c2932Lku.A01 = jA06;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2932Lku);
        }
        return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
