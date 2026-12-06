package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Kbf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0358Kbf implements Runnable {
    public static final String __redex_internal_original_name = "ImmersiveProfileSeeMoreActionHandler$onOpenThreadViewForUser$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ K45 A02;

    public RunnableC0358Kbf(FbUserSession fbUserSession, ThreadKey threadKey, K45 k45) {
        this.A02 = k45;
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A05(this.A00, this.A01, "inbox_pymk");
    }
}
