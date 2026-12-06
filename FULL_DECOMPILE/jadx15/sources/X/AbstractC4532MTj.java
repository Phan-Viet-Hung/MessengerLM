package X;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.MTj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4532MTj {
    public static final 04K A00(Throwable th) {
        if (th == null) {
            th = new CancellationException("Cancelled");
        }
        return 4HW.A1C(th);
    }
}
