package X;

import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: renamed from: X.Kbt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0372Kbt implements Runnable {
    public static final String __redex_internal_original_name = "OtherAppsUserInfoCacheUtil$isSameUserLoggedIn$1";
    public final /* synthetic */ Jz3 A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ String A02;

    public RunnableC0372Kbt(Jz3 jz3, SettableFuture settableFuture, String str) {
        this.A00 = jz3;
        this.A02 = str;
        this.A01 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.set(Boolean.valueOf(AWs.A02(this.A00.A00, this.A02, ANQ.A00(51), true).A06));
    }
}
