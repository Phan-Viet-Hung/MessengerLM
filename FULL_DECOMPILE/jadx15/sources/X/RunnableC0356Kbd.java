package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Kbd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0356Kbd implements Runnable {
    public static final String __redex_internal_original_name = "ImmersiveProfileSeeMoreActionHandler$onOpenThreadViewForCommunities$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ ThreadKey A02;

    public RunnableC0356Kbd(FbUserSession fbUserSession, 19I r2, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((K45) 19I.A0F(this.A01)).A05(this.A00, this.A02, "inbox_pymk");
    }
}
