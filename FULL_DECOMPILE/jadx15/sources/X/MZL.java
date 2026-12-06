package X;

import com.google.common.collect.ImmutableList;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZL {
    public final BreakIterator A00;

    public MZL() {
        BreakIterator wordInstance = BreakIterator.getWordInstance(Locale.US);
        csz.A0a(wordInstance);
        this.A00 = wordInstance;
    }

    public final ImmutableList A00(String str) {
        csz.A0n(str);
        ImmutableList.Builder builderA0q = 7Br.A0q();
        synchronized (this) {
            BreakIterator breakIterator = this.A00;
            breakIterator.setText(str);
            int iFirst = breakIterator.first();
            int next = breakIterator.next();
            while (true) {
                int i = iFirst;
                iFirst = next;
                if (next != -1) {
                    if (Character.isLetterOrDigit(str.charAt(i)) || str.codePointAt(i) == 95) {
                        builderA0q.add(str.substring(i, next));
                    }
                    next = breakIterator.next();
                }
            }
        }
        return 393.A00(builderA0q);
    }
}
