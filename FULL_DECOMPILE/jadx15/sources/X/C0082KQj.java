package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.model.threads.ThreadSummary;

/* JADX INFO: renamed from: X.KQj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0082KQj implements InterfaceC0698KoB {
    public final /* synthetic */ JHM A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ JzK A03;

    public C0082KQj(JHM jhm, FbUserSession fbUserSession, ThreadSummary threadSummary, JzK jzK) {
        this.A03 = jzK;
        this.A01 = fbUserSession;
        this.A02 = threadSummary;
        this.A00 = jhm;
    }

    @Override // X.InterfaceC0698KoB
    public void onCancel() {
        ReqContext reqContextA04 = 02t.A04("GroupThreadRestrictWarningCardModelGenerator", 0);
        JzK jzK = this.A03;
        FbUserSession fbUserSession = this.A01;
        ThreadSummary threadSummary = this.A02;
        JHM jhm = this.A00;
        try {
            K5U.A03(jhm, fbUserSession, 18k.A0S(threadSummary), (K5U) 19I.A0F(jzK.A00));
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ct0.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}
