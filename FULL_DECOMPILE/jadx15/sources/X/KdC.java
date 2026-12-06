package X;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdC implements Executor {
    public static final KdC A00 = new KdC();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        001.A07().post(runnable);
    }
}
