package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MRe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4479MRe {
    public static final int A00(Function1 function1, int i, int i2) {
        while (i2 - i > 1) {
            int i3 = (i + i2) / 2;
            if (18n.A1W(Integer.valueOf(i3), function1)) {
                i = i3;
            } else {
                i2 = i3;
            }
        }
        return i;
    }
}
