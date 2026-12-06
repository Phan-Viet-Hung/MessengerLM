package X;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: X.KXy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0274KXy implements 655 {
    public WeakReference A00;

    public void Edf(Throwable th) {
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        AtomicLong atomicLong;
        Number number = (Number) obj;
        if (number == null || (atomicLong = (AtomicLong) this.A00.get()) == null) {
            return;
        }
        atomicLong.set(number.longValue());
    }
}
