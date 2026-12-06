package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lnb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3099Lnb extends 1NX {
    public int A00;
    public 1Rt A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public 1Jx render(2Gk r71) {
        csz.A0q(r71, 0);
        r71.A09(69107538, 0);
        try {
            String strA15 = AbstractC1602L6v.A15(r71, C6569NMr.A03(r71, this, 41), new Object[]{this.A04});
            r71.A09(69107539, 0);
            String strA16 = AbstractC1602L6v.A15(r71, new C6553NMb(r71, this, strA15, 1), new Object[]{strA15, Integer.valueOf(this.A00)});
            1Rt r60 = AbstractC1601L6u.A0W(2H1.A0W(this.A01, Fv5.A0m()), r71, 2132541544);
            ArrayList arrayListA0z = 001.A0z();
            String str = this.A03;
            20V r17 = 20V.A0D;
            MigColorScheme migColorScheme = this.A02;
            2QF r15 = 2QF.A0C;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r10 = 1VA.A03;
            2QN r14 = 2QN.A04;
            arrayListA0z.add(new 2QO(alignment, truncateAt, r10, (5nA) null, (1Rt) null, (2Qs) null, r14, r15, (5Dq) null, r17, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            if (strA16 != null) {
                arrayListA0z.add(new 2QO(alignment, truncateAt, r10, (5nA) null, 2H1.A0S(1Rt.A02, Fv6.A0u(2)), (2Qs) null, r14, r15, (5Dq) null, 20V.A04, migColorScheme, (4Yd) null, (4Yc) null, strA16, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            return new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r71.A07();
            throw th;
        }
    }
}
