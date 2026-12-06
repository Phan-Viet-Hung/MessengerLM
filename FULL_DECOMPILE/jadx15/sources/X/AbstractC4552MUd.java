package X;

import android.icu.text.BreakIterator;
import android.text.SpannableStringBuilder;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MUd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4552MUd {
    public static final MO4 A00(CharSequence charSequence, int i, boolean z) {
        MO4 mo4;
        if (charSequence.length() <= i) {
            mo4 = new MO4();
            mo4.A00 = charSequence;
            mo4.A01 = false;
        } else {
            BreakIterator wordInstance = BreakIterator.getWordInstance();
            SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
            wordInstance.setText(spannableStringBuilderA0A.toString());
            int iFirst = wordInstance.first();
            int i2 = iFirst;
            while (iFirst != -1 && iFirst <= i) {
                i2 = iFirst;
                iFirst = wordInstance.next();
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilderA0A, 0, i2);
            if (z) {
                spannableStringBuilder.append((CharSequence) "...");
            }
            mo4 = new MO4();
            mo4.A00 = spannableStringBuilder;
            mo4.A01 = true;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mo4;
    }
}
