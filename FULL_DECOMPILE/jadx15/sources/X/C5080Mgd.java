package X;

import android.os.Handler;
import android.os.SystemClock;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mgd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5080Mgd {
    public Long A00;
    public boolean A01;
    public final Handler A02 = 001.A07();
    public final Runnable A03 = new N8I(this);
    public final Function0 A04;

    public C5080Mgd(Function0 function0) {
        this.A04 = function0;
    }

    public static final void A00(C5080Mgd c5080Mgd) {
        Long l = c5080Mgd.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            if (c5080Mgd.A01 || SystemClock.uptimeMillis() <= jLongValue) {
                return;
            }
            c5080Mgd.A01 = true;
            c5080Mgd.A04.invoke();
        }
    }

    public final void A01(boolean z) {
        if (z != 001.A1T(this.A00)) {
            if (!z) {
                A00(this);
                this.A00 = null;
                this.A02.removeCallbacks(this.A03);
            } else {
                this.A00 = Long.valueOf(SystemClock.uptimeMillis());
                if (this.A01) {
                    return;
                }
                this.A02.postDelayed(this.A03, 1L);
            }
        }
    }
}
