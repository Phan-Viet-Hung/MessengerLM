package X;

import android.net.Uri;
import java.util.List;

/* JADX INFO: renamed from: X.MeU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4960MeU {
    public static final N6L A00(N6L n6l, boolean z) {
        String strA01;
        if (!z || (strA01 = A01(n6l)) == null) {
            return n6l;
        }
        String strA0w = 18k.A0w(new Uri.Builder().scheme("fb").authority("native_post").appendEncodedPath(strA01).build());
        String str = n6l.A0F;
        String str2 = n6l.A0G;
        String str3 = n6l.A0K;
        String str4 = n6l.A0H;
        String str5 = n6l.A0O;
        String str6 = n6l.A0D;
        boolean z2 = n6l.A0Q;
        boolean z3 = n6l.A0T;
        int i = n6l.A01;
        int i2 = n6l.A00;
        int i3 = n6l.A04;
        String str7 = n6l.A0M;
        String str8 = n6l.A0J;
        Integer num = n6l.A08;
        Integer num2 = n6l.A07;
        String str9 = n6l.A0A;
        String str10 = n6l.A0B;
        EnumC4084MBe enumC4084MBe = n6l.A06;
        List list = n6l.A0P;
        boolean z4 = n6l.A0R;
        String str11 = n6l.A0L;
        String str12 = n6l.A0I;
        abm abmVar = n6l.A05;
        boolean z5 = n6l.A0U;
        return new N6L(abmVar, enumC4084MBe, num, num2, str, str2, strA0w, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, n6l.A0N, n6l.A0C, n6l.A09, list, i, i2, i3, n6l.A03, n6l.A02, z2, z3, z4, z5, n6l.A0S);
    }

    public static final String A01(N6L n6l) {
        String str;
        String strA12;
        int length;
        if (n6l.A06 == EnumC4084MBe.FACEBOOK && (str = n6l.A0I) != null && (strA12 = 4HW.A12(str)) != null && (length = strA12.length()) > 0) {
            int i = 0;
            do {
                char cCharAt = strA12.charAt(i);
                if (cCharAt < 128 && (Character.isLetterOrDigit(cCharAt) || QJX.A1B("+/=_-", cCharAt))) {
                    i++;
                }
            } while (i < length);
            return strA12;
        }
        return null;
    }
}
