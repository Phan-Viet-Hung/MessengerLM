package X;

import android.os.SystemClock;
import com.facebook.quicklog.QuickEventImpl;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MM6 {
    public 17O A00;
    public String A01;
    public String A02;
    public boolean A03;

    public final long A00() {
        if (!this.A03) {
            QuickEventImpl quickEventImpl = this.A00;
            if (quickEventImpl.A05 == 0) {
                return SystemClock.uptimeMillis() - (quickEventImpl.A07 / 1000000);
            }
        }
        return this.A00.BYY();
    }
}
