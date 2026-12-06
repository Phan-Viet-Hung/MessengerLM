package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.TrustedListenableFutureTask;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KXr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0267KXr implements 5A6 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ K0p A02;
    public final /* synthetic */ ThreadKey A03;

    public C0267KXr(FbUserSession fbUserSession, K0p k0p, ThreadKey threadKey, long j) {
        this.A02 = k0p;
        this.A01 = fbUserSession;
        this.A03 = threadKey;
        this.A00 = j;
    }

    public final ListenableFuture ATt() {
        K0p k0p = this.A02;
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A03;
        long j = this.A00;
        8Bb r7 = (8Bb) k0p.A03.DRE();
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36313815344159968L);
        JQA jqa = new JQA();
        jqa.A01 = fbUserSession;
        jqa.A02 = threadKey;
        jqa.A03 = zA1Y;
        jqa.A00 = j;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!r7.A0B.add(threadKey)) {
            return new 24G(false);
        }
        C0266KXq c0266KXq = new C0266KXq(fbUserSession, k0p, jqa, threadKey);
        1Ip r2 = 1Ip.A01;
        TrustedListenableFutureTask trustedListenableFutureTaskA0C = 1JE.A0C(c0266KXq, r2);
        trustedListenableFutureTaskA0C.addListener(new KaS(k0p, jqa), r2);
        return trustedListenableFutureTaskA0C;
    }
}
