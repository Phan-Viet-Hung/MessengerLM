package X;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.MSg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4505MSg {
    public static final void A00(String str, Throwable th) {
        if (th instanceof CancellationException) {
            return;
        }
        0sS.A0K("FbZeroExceptionHandler", "handleZeroException %s", new Object[]{str});
        0sS.A0H("FbZeroExceptionHandler", "Exception:", th);
        0I6 r0 = 3dx.A00().AT6(str, 238954923);
        if (r0 != null) {
            r0.Ffh(th);
            r0.report();
        }
    }
}
