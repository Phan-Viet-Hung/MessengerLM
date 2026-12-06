package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: renamed from: X.KOd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0024KOd implements Q82 {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ UserKey A01;
    public final /* synthetic */ SettableFuture A02;

    public C0024KOd(ThreadKey threadKey, UserKey userKey, SettableFuture settableFuture) {
        this.A02 = settableFuture;
        this.A00 = threadKey;
        this.A01 = userKey;
    }

    public void EdK() {
        ANR.A1I(this.A02, 002.A0J(this.A01, " for user ", 001.A0t(this.A00, "Failed updating admin in thread ")));
    }

    public void F95() {
        this.A02.set((Object) null);
    }
}
