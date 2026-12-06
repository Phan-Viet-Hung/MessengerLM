package X;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import com.facebook.fds.FDSButtonGroup;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lst, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3427Lst extends 1NX {
    public static final long A08;
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public static final long A0E;
    public static final long A0F;
    public static final long A0G;
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;

    static {
        long jA09 = 2J6.A09();
        A0G = jA09;
        A0B = jA09;
        A0C = 2J6.A0G();
        long jA0E = 2J6.A0E();
        A0E = jA0E;
        A0A = 2J6.A0F();
        A0D = jA0E;
        A0F = 2J6.A0b(17.0f);
        A09 = 2J6.A03();
        A08 = 2J6.A01();
    }

    public 1Jx render(2Gk r62) {
        String scheme;
        String host;
        csz.A0q(r62, 0);
        r62.A09(27957056, 0);
        try {
            1js r2 = 1js.A2N;
            1PS r4 = r62.A0D;
            int iA03 = AbstractC5343Mmn.A03(r2, r4, r62);
            r62.A09(27957057, 0);
            int iA04 = AbstractC5343Mmn.A03(1js.A0B, r4, r62);
            r62.A09(27957058, 0);
            int iA05 = AbstractC5343Mmn.A03(1js.A0M, r4, r62);
            r62.A09(27957059, 0);
            1js r7 = 1js.A01;
            int iA06 = AbstractC5343Mmn.A03(r7, r4, r62);
            r62.A09(27957060, 0);
            int iA07 = AbstractC5343Mmn.A04(1js.A1i, r4, r62);
            r62.A09(27957061, 0);
            int iA08 = AbstractC5343Mmn.A04(1js.A1h, r4, r62);
            20X r5 = 1Rt.A02;
            1Rt r3 = 20Y.A0S(r5, "link_friction_warning");
            Float fA0d = 7Bs.A0d();
            1Rt r51 = 20Y.A0G(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), iA03);
            ArrayList arrayListA0z = 001.A0z();
            2JS r26 = 2JS.A04;
            long j = A0C;
            1Rt r21 = 20Y.A0G(Fv6.A0e(r5, 1S9.A06(j), A0A), iA05);
            ArrayList arrayListA0z2 = 001.A0z();
            ady adyVar = ady.A0k;
            EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
            arrayListA0z2.add(new C1834LHb(adyVar, EnumC4248MHx.SIZE_32, enumC4250MHz, r7, null, false));
            arrayListA0z.add(new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            1Rt r41 = 20Y.A0G(2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null), iA04);
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r11 = Fv6.A0P(r5, A0G);
            long j2 = A0B;
            float fA00 = Fv3.A00(r62, j2);
            float fA01 = Fv3.A00(r62, j2);
            9A6 r8 = Fv3.A0Z();
            r8.setColor(iA05);
            float[] fArrA1b = AbstractC1600L6t.A1b(fA00, 8);
            fArrA1b[1] = fA00;
            fArrA1b[2] = fA00;
            fArrA1b[3] = fA00;
            Fv8.A1T(fArrA1b, fA01);
            r8.setCornerRadii(fArrA1b);
            1Rt r31 = 20Y.A02(r8, r11);
            ArrayList arrayListA0z4 = 001.A0z();
            1S9 r22 = 1S9.A06(A0D);
            1Rt r9 = Fv6.A0e(r5, 1S9.A06(j), A0E);
            float fA02 = Fv3.A00(r62, j2);
            9A6 r6 = Fv3.A0Z();
            r6.setColor(iA06);
            float[] fArrA1b2 = AbstractC1600L6t.A1b(fA02, 8);
            fArrA1b2[1] = fA02;
            fArrA1b2[2] = fA02;
            fArrA1b2[3] = fA02;
            Fv8.A1T(fArrA1b2, 0.0f);
            r6.setCornerRadii(fArrA1b2);
            1Rt r20 = 20Y.A02(r6, r9);
            ArrayList arrayListA0z5 = 001.A0z();
            arrayListA0z5.add(new C1834LHb(ady.ACA, EnumC4248MHx.SIZE_20, enumC4250MHz, 1js.A1f, null, MCA.ON_COLOR, false));
            arrayListA0z5.add(8hY.A0T(r62, 2QL.A0Q(r5, (1S9) null, (Float) null, fA0d, (Float) null), this.A05, iA07, A0F));
            1S9 r23 = AbstractC1601L6u.A0i(new 2JV(r20, r22, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false), arrayListA0z4, j);
            1Rt r24 = Fv6.A0X(r5, j);
            ArrayList arrayListA0z6 = 001.A0z();
            String str = this.A00;
            String strA0o = this.A04;
            csz.A0q(strA0o, 0);
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(strA0o);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null && EzO.A06(uriA04) && (scheme = uriA04.getScheme()) != null && (host = uriA04.getHost()) != null) {
                strA0o = 0SF.A0o(scheme, "://", host);
            }
            csz.A0q(str, 0);
            int iA0V = QJX.A0V(str, "%1$s", 0, false);
            CharSequence charSequence = str;
            if (iA0V >= 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) str, 0, iA0V);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) strA0o);
                spannableStringBuilder.setSpan(AbstractC1600L6t.A0J(1), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) str, iA0V + 4, str.length());
                charSequence = spannableStringBuilder;
            }
            long j3 = A09;
            long j4 = A08;
            arrayListA0z6.add(8hY.A0a(r62, 1S9.A06(j4), charSequence, iA08, j3));
            arrayListA0z6.add(8hY.A0a(r62, 1S9.A06(j4), this.A01, iA08, j3));
            String str2 = this.A03;
            Integer num = 0Rv.A00;
            arrayListA0z6.add(new FDSButtonGroup(C2497Ld8.A00(num, str2, C6610NOh.A03(this, 73), true, false), C2497Ld8.A00(0Rv.A0Y, this.A02, C6610NOh.A03(this, 74), true, false), null, 0Rv.A0C, num, num));
            arrayListA0z4.add(new 2IP(r24, r23, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            arrayListA0z3.add(new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r62.A07();
            throw th;
        }
    }
}
