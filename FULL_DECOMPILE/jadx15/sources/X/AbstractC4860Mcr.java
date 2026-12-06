package X;

import android.text.SpannableStringBuilder;

/* JADX INFO: renamed from: X.Mcr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4860Mcr {
    public static final CharSequence A00(65P r20, String str) {
        csz.A0q(str, 1);
        try {
            2o3 r4 = new 2o3(Fv3.A05(r20), (4oP) null, (5Zw) null, -1, -1, -1, -1, 1, -1, false, false, true, false, true, true, true, true);
            SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(str);
            r4.A06(spannableStringBuilderA0A, (Integer) null, false);
            return spannableStringBuilderA0A;
        } catch (Exception e) {
            0sS.A0H("DogfoodingAssistantInstructionsComponent", "parseMarkdown exception", e);
            return str;
        }
    }

    public static final CharSequence A01(65P r2, String str, String str2) {
        csz.A0o(str);
        if (QJX.A19(str)) {
            return str2;
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(A00(r2, str)).append((CharSequence) "\n").append((CharSequence) str2);
        csz.A0a(spannableStringBuilderAppend);
        return spannableStringBuilderAppend;
    }
}
