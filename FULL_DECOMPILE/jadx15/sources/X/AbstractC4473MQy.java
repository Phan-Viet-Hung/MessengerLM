package X;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: X.MQy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4473MQy {
    public static final long A00() {
        long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        if (18k.A1Y(AbstractC1603L6w.A0S(), 72339837814247674L)) {
            long jA0J = 18k.A0J(AbstractC1603L6w.A0S(), 72621312790823572L);
            if (longPressTimeout < jA0J) {
                return jA0J;
            }
        }
        return longPressTimeout;
    }
}
