package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: X.KXq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0266KXq implements 5A6 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ K0p A01;
    public final /* synthetic */ JQA A02;
    public final /* synthetic */ ThreadKey A03;

    public C0266KXq(FbUserSession fbUserSession, K0p k0p, JQA jqa, ThreadKey threadKey) {
        this.A01 = k0p;
        this.A03 = threadKey;
        this.A00 = fbUserSession;
        this.A02 = jqa;
    }

    public final ListenableFuture ATt() {
        K0p k0p = this.A01;
        4uo r4 = (4uo) 18k.A0n(k0p.A01);
        CallerContext callerContextA0A = CallerContext.A0A("DirectShareSendReporter");
        ThreadKey threadKey = this.A03;
        return 2FM.A01(new C0268KXs(this.A02, k0p, 1), 4uo.A00(2Oy.A00, this.A00, callerContextA0A, r4, threadKey).A00(), (Executor) k0p.A00.DRE());
    }
}
