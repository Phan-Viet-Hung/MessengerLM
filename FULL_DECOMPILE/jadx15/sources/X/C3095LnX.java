package X;

import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LnX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3095LnX extends 1NX {
    public int A00;
    public 1Rt A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public java.util.Map A07;

    public 1Jx render(2Gk r53) {
        String host;
        csz.A0q(r53, 0);
        1Rt r0 = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A02;
        Float fValueOf = Float.valueOf(0.0f);
        if (str != null) {
            2JS r45 = 2JS.A04;
            20X r9 = 1Rt.A02;
            long jA07 = 2J6.A07();
            1Rt r40 = 2H1.A0L(r9, 1S9.A06(jA07));
            ArrayList arrayListA0z2 = 001.A0z();
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(this.A04);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            String strA0o = (uriA04 == null || (host = uriA04.getHost()) == null) ? "" : 0SF.A0o("https://www.google.com/s2/favicons?domain=", host, "&sz=32");
            4u6 r11 = new 4u6(1.0f, 0.0f, AbstractC5346Mmq.A06(r53, MGY.A0E, null), true);
            8f2 r10 = Fv3.A0G(r53);
            r10.A28("MetaAIProductItemInformation");
            r10.A0f(16.0f);
            r10.A0S(16.0f);
            2Qr r7 = AbstractC1602L6v.A0T();
            r7.A0M = 8f6.A05;
            r7.A0K = r11;
            r7.A06(MU7.A00(r53, null));
            ANS.A1A(r10, r7);
            Fv4.A1B(r10, strA0o, this.A07);
            Fv7.A1I(r10, arrayListA0z2);
            arrayListA0z2.add(new C3489Ltt(TextUtils.TruncateAt.END, null, Fv6.A0V(2QL.A0Q(r9, (1S9) null, (Float) null, fValueOf, (Float) null), jA07), 1QN.A07, null, 1RT.A03, MGY.A2y, MGV.A1L, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2JV(r40, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        String str2 = this.A06;
        MGV mgv = MGV.A1N;
        MGY mgy = MGY.A2d;
        1QN r21 = 1QN.A07;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        int i = this.A00;
        20X r2 = 1Rt.A02;
        1Rt r3 = 2QL.A0Q(r2, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        long jA08 = 2J6.A07();
        1Rt r20 = Fv6.A0M(r3, jA08);
        1RT r23 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(truncateAt, null, r20, r21, null, r23, mgy, mgv, gqK, str2, null, null, null, null, null, i, 0, 0, false, false, false, false));
        String str3 = this.A05;
        if (str3 == null || str3.length() == 0) {
            String str4 = this.A03;
            if (str4 != null && str4.length() != 0) {
                arrayListA0z.add(new C3489Ltt(truncateAt, null, 2QL.A0Q(r2, (1S9) null, (Float) null, fValueOf, (Float) null), r21, null, r23, MGY.A2p, MGV.A1M, gqK, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            }
        } else {
            2JS r46 = 2JS.A04;
            1Rt r41 = 2QL.A0Q(r2, (1S9) null, (Float) null, fValueOf, (Float) null);
            ArrayList arrayListA0z3 = 001.A0z();
            MGV mgv2 = MGV.A1M;
            arrayListA0z3.add(new C3489Ltt(truncateAt, null, null, r21, null, r23, mgy, mgv2, gqK, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            String str5 = this.A03;
            if (str5 != null && str5.length() != 0) {
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(str5);
                spannableStringA0I.setSpan(new StrikethroughSpan(), 0, spannableStringA0I.length(), 33);
                arrayListA0z3.add(new C3489Ltt(truncateAt, null, Fv6.A0V(r2, jA08), r21, null, r23, MGY.A2p, mgv2, gqK, spannableStringA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            }
            arrayListA0z.add(new 2JV(r41, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r46, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        return new 2IP(r0, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
