package X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lly, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2998Lly extends 1NX {
    public long A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;

    public 1Jx render(2Gk r59) {
        String strA0i;
        20X r17 = Fv3.A0S(r59, 0);
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A01;
        String str = this.A04;
        MigColorScheme migColorScheme = this.A02;
        Fv6.A1X(fbUserSession, str, migColorScheme);
        C2774LiM c2774LiM = new C2774LiM();
        c2774LiM.A00 = fbUserSession;
        c2774LiM.A02 = str;
        c2774LiM.A01 = migColorScheme;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2774LiM);
        0qG r4 = ANS.A0K();
        long jA0Z = 2J6.A0Z();
        1Rt r48 = 2H1.A0N(r17, 1S9.A06(jA0Z));
        ArrayList arrayListA0z2 = 001.A0z();
        boolean zA0p = 002.A0p((this.A00 > r4.now() ? 1 : (this.A00 == r4.now() ? 0 : -1)));
        if (this.A03 != null || this.A05 != null) {
            0BZ r11 = Fv6.A0F(r59.A0D);
            r11.A02(2ZT.A0I(r59, 2132037507));
            String str2 = this.A03;
            if ((str2 == null || (strA0i = HqB.A0i(str2)) == null) && (strA0i = this.A05) == null) {
                strA0i = "";
            }
            SpannableString spannableStringValueOf = SpannableString.valueOf(strA0i);
            csz.A0p(spannableStringValueOf);
            if (spannableStringValueOf.length() > 0) {
                spannableStringValueOf.setSpan(AbstractC1600L6t.A0J(1), 0, spannableStringValueOf.length(), 33);
            }
            r11.A05("[[subject]]", spannableStringValueOf);
            1Rt r9 = 20Y.A0f(2Jv.A02(2H1.A0a(2QL.A04(r17), 1S9.A05(-8.0f), Fv7.A0w(zA0p ? 4.0f : 24.0f))), true);
            String strA0I = 2ZT.A0I(r59, 2132037507);
            String str3 = this.A03;
            1Rt r23 = 2Jv.A07(r9, 3C9.A0H(strA0I, "[[subject]]", (str3 == null && (str3 = this.A05) == null) ? "" : str3));
            SpannableString spannableStringA0H = 4HW.A0H(r11);
            20V r28 = 20V.A02;
            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r23, 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, r28, this.A02, (4Yd) null, (4Yc) null, spannableStringA0H, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, str2 != null ? 2 : Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        }
        if (zA0p) {
            4Xp r10 = (4Xp) 195.A02(65605);
            long j = this.A00;
            String strA0O = 4Xp.A0O(r10, j, false);
            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 20Y.A0f(2Jv.A02(Fv4.A0X(Fv6.A0M(2QL.A04(r17), jA0Z), r59, 4Xp.A0O(r10, j, true), 2132037508)), true), 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A02, this.A02, (4Yd) null, (4Yc) null, 2ZT.A0J(r59, strA0O, 2132037508), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        }
        arrayListA0z.add(new 2IP(r48, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
