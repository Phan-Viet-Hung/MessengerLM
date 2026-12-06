package X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcZ implements Runnable {
    public static final String __redex_internal_original_name = "SupportFolderVisibilityFetcher$getSupportFolderVisibility$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JkX A01;
    public final /* synthetic */ 655 A02;
    public final /* synthetic */ SettableFuture A03;

    public KcZ(FbUserSession fbUserSession, JkX jkX, 655 r3, SettableFuture settableFuture) {
        this.A00 = fbUserSession;
        this.A01 = jkX;
        this.A02 = r3;
        this.A03 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettableFuture settableFutureA0l = HqD.A0l(7Br.A0O(7Br.A0Q(), new 1cj(Igj.class, "SupportFolderVisibilityQuery", (String) null, "fbandroid", C0544Kjn.A00, 1071000519, 0, 1410623790L, 1410623790L, false)), this.A00);
        Executor executorA0G = 19I.A0G(this.A01.A01);
        655 r3 = this.A02;
        SettableFuture settableFuture = this.A03;
        2O5.A02(settableFutureA0l, executorA0G, C0597Klo.A00(r3, settableFuture, 21), C0597Klo.A00(r3, settableFuture, 22));
    }
}
