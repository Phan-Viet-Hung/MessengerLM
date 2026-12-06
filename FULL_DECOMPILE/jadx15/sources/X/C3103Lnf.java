package X;

import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lnf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3103Lnf extends 1NX {
    public float A00;
    public long A01;
    public long A02;
    public 1Rt A03;
    public 20V A04;
    public MigColorScheme A05;
    public String A06;
    public String A07;
    public String A08;

    public 1Jx render(2Gk r47) {
        csz.A0q(r47, 0);
        r47.A09(-454723700, 0);
        try {
            String str = this.A06;
            String str2 = this.A07;
            String str3 = this.A08;
            Integer num = (Integer) C1617L7k.A01(r47, this, new Object[]{str, str2, str3}, 102);
            r47.A07();
            r47.A09(-454723699, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r47, C1617L7k.A04(num, 101), new Object[]{num});
            1Rt r8 = 1Rt.A02;
            if (gradientDrawableA09 != null) {
                r8 = Fv6.A0O(20Y.A02(gradientDrawableA09, r8), this.A02);
            }
            2JS r40 = 2JS.A04;
            2JR r41 = (gradientDrawableA09 == null && str3 == null) ? 2JR.A06 : 2JR.A03;
            1Rt r35 = 2H1.A0V(2QL.A0Q(2H1.A0D(r8, this.A01), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), Fv6.A0u(2)).A00(r8).A00(this.A03);
            ArrayList arrayListA0z = 001.A0z();
            if (str3 != null) {
                arrayListA0z.add(AbstractC5298Mls.A01(r47, this.A05, str3, this.A00));
            } else {
                if (str == null) {
                    str = "";
                }
                20V r15 = this.A04;
                2QF r13 = gradientDrawableA09 != null ? 2QF.A0I : 2QF.A0B;
                MigColorScheme migColorScheme = this.A05;
                arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, gradientDrawableA09 != null ? 2Qs.A02 : 2Qs.A04, 2QN.A04, r13, (5Dq) null, r15, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
            }
            return new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r40, r41, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r47.A07();
            throw th;
        }
    }
}
