package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.mutators.DeleteThreadsHelper;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.Kbm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0365Kbm implements Runnable {
    public static final String __redex_internal_original_name = "DeleteThreadsHelper$finishDelete$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ DeleteThreadsHelper A01;
    public final /* synthetic */ ImmutableList A02;

    public RunnableC0365Kbm(FbUserSession fbUserSession, DeleteThreadsHelper deleteThreadsHelper, ImmutableList immutableList) {
        this.A01 = deleteThreadsHelper;
        this.A00 = fbUserSession;
        this.A02 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeleteThreadsHelper.A03(this.A00, this.A02);
    }
}
