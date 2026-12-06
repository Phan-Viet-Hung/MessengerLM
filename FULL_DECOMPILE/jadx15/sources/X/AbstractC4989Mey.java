package X;

import android.text.Editable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: X.Mey, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4989Mey {
    public static final Pattern A00 = Pattern.compile("(^ *)([*-] +|[1-9][0-9]?\\. +)(.*?$)", 8);

    public static final int A00(Editable editable, int i, int i2) {
        String strGroup;
        Matcher matcherA15 = AbstractC1601L6u.A15(editable, A00, i, i2);
        matcherA15.find();
        if (!matcherA15.matches() || (strGroup = matcherA15.group(1)) == null) {
            return 0;
        }
        return Math.min(3, strGroup.length() / 4);
    }
}
