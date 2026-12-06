package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.mutators.DeleteThreadsHelper;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.Kbn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0366Kbn implements Runnable {
    public static final String __redex_internal_original_name = "DeleteThreadsHelper$removeRtcCallLogForThreads$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ DeleteThreadsHelper A01;
    public final /* synthetic */ ImmutableList A02;

    public RunnableC0366Kbn(FbUserSession fbUserSession, DeleteThreadsHelper deleteThreadsHelper, ImmutableList immutableList) {
        this.A01 = deleteThreadsHelper;
        this.A00 = fbUserSession;
        this.A02 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Q9M) 19I.A0F(this.A01.A01)).AgG(this.A00, this.A02);
    }
}
