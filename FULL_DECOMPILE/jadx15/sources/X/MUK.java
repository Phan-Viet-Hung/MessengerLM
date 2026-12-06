package X;

import com.facebook.common.time.AwakeTimeSinceBootClock;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUK {
    public static final 562 A00(Scg scg, long j) {
        if (j <= 0) {
            throw 001.A0O("period should be positive");
        }
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        csz.A0a(awakeTimeSinceBootClock);
        return 2Cx.A01(new FbM(awakeTimeSinceBootClock, (5Bx) null, scg, 6, j));
    }
}
