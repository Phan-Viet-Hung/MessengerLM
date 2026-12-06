package X;

import android.content.res.Configuration;

/* JADX INFO: renamed from: X.MQm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4461MQm {
    public static final int A00(Configuration configuration, int i) {
        int iA05;
        if (i != Integer.MAX_VALUE) {
            float f = configuration.fontScale;
            if (f > 1.0f && (iA05 = AbstractC1600L6t.A05(i * f)) > i) {
                return iA05;
            }
        }
        return i;
    }
}
