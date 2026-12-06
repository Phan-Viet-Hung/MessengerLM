package X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.MkF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5235MkF {
    public int A00;
    public final 0MK A01 = AbstractC1601L6u.A0O();

    public static final void A00(C5235MkF c5235MkF, String str) {
        AbstractC1602L6v.A0n(c5235MkF.A01).markerPoint(814300990, c5235MkF.A00, str);
    }

    public static final void A01(C5235MkF c5235MkF, String str, String str2) {
        AbstractC1602L6v.A0n(c5235MkF.A01).markerAnnotate(814300990, c5235MkF.A00, str, str2);
    }

    @NeverInline
    public final void A02() {
        AbstractC1602L6v.A0n(this.A01).markerStart(814300990, this.A00);
        A01(this, "marker_start_point", css.A00(25));
    }

    public final void A03(Throwable th) {
        if (th instanceof CancellationException) {
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "Missing error message";
        }
        A01(this, "query_failure_reason", message);
    }
}
