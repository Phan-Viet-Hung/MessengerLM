package X;

import android.text.format.DateUtils;

/* JADX INFO: renamed from: X.Myk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5983Myk implements NSQ {
    @Override // X.NSQ
    public String Arg(long j) {
        if (j < 0) {
            j = 0;
        }
        String elapsedTime = DateUtils.formatElapsedTime(j);
        return elapsedTime == null ? "" : elapsedTime;
    }
}
