package X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.KXx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0273KXx implements 655 {
    public WeakReference A00;

    public void Edf(Throwable th) {
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        0Jt r0;
        if (obj == null || (r0 = (0Jt) this.A00.get()) == null) {
            return;
        }
        r0.accept(obj);
    }
}
