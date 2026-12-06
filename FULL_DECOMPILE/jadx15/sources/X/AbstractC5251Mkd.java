package X;

import android.text.BidiFormatter;
import android.text.SpannableStringBuilder;

/* JADX INFO: renamed from: X.Mkd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5251Mkd {
    public static final SpannableStringBuilder A00(65P r3, String str) {
        csz.A0o(str);
        String strUnicodeWrap = BidiFormatter.getInstance().unicodeWrap(QJX.A0q(str, str, ' '));
        String strA0J = 2ZT.A0J(r3, 0SF.A0o("*", strUnicodeWrap, "*"), 2132020960);
        csz.A0p(strUnicodeWrap);
        return A01(strA0J, strUnicodeWrap);
    }

    public static final SpannableStringBuilder A01(CharSequence charSequence, CharSequence charSequence2) {
        Integer numValueOf;
        int iA0V;
        String string = charSequence.toString();
        String string2 = charSequence2.toString();
        int length = string2.length();
        1L5 r8 = null;
        String str = length > 0 ? string2 : null;
        if (str == null || (iA0V = QJX.A0V(string, 0SF.A0o("*", str, "*"), 0, false)) < 0) {
            numValueOf = null;
        } else {
            int i = iA0V + 1;
            numValueOf = Integer.valueOf(i);
            r8 = 1Zw.A0H(i, length + i);
        }
        int i2 = 0;
        if (numValueOf != null) {
            String strA07 = 2aC.A07(string, numValueOf.intValue());
            int i3 = 0;
            while (i2 < strA07.length()) {
                if (strA07.charAt(i2) == '*') {
                    i3++;
                }
                i2++;
            }
            i2 = i3;
        }
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
        for (int length2 = spannableStringBuilderA0A.length() - 1; -1 < length2; length2--) {
            if (spannableStringBuilderA0A.charAt(length2) == '*' && (r8 == null || !r8.A00(length2))) {
                spannableStringBuilderA0A.delete(length2, length2 + 1);
            }
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue() - i2;
            spannableStringBuilderA0A.setSpan(AbstractC1600L6t.A0J(1), iIntValue, length + iIntValue, 33);
        }
        return spannableStringBuilderA0A;
    }

    public static final CharSequence A02(65P r7, Integer num, String str) {
        int i;
        csz.A0q(str, 1);
        String strUnicodeWrap = BidiFormatter.getInstance().unicodeWrap(QJX.A0q(str, str, ' '));
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            i = 2132020938;
        } else if (iIntValue != 1) {
            i = 2132020935;
            if (iIntValue != 2) {
                i = 2132020936;
            }
        } else {
            i = 2132020937;
        }
        String strA0J = 2ZT.A0J(r7, strUnicodeWrap, i);
        csz.A0p(strUnicodeWrap);
        int iA0V = QJX.A0V(strA0J, strUnicodeWrap, 0, false);
        if (iA0V < 0) {
            return strA0J;
        }
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(strA0J);
        spannableStringBuilderA0A.setSpan(AbstractC1600L6t.A0J(1), iA0V, strUnicodeWrap.length() + iA0V, 33);
        return spannableStringBuilderA0A;
    }

    public static final String A03(65P r3, String str) {
        csz.A0o(str);
        return 2ZT.A0J(r3, BidiFormatter.getInstance().unicodeWrap(QJX.A0q(str, str, ' ')), 2132020897);
    }
}
