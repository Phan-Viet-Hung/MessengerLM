package X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBloksLogin;

/* JADX INFO: renamed from: X.LFp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1797LFp extends RGh {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ AccountLoginSegueBloksLogin A02;
    public final /* synthetic */ C5214Mjq A03;
    public final /* synthetic */ Runnable A04;

    public C1797LFp(Activity activity, FbUserSession fbUserSession, AccountLoginSegueBloksLogin accountLoginSegueBloksLogin, C5214Mjq c5214Mjq, Runnable runnable) {
        this.A03 = c5214Mjq;
        this.A00 = activity;
        this.A01 = fbUserSession;
        this.A04 = runnable;
        this.A02 = accountLoginSegueBloksLogin;
    }

    public void A01() {
        C5214Mjq c5214Mjq = this.A03;
        if (!C5214Mjq.A02(c5214Mjq)) {
            ML1 ml1 = c5214Mjq.A01;
            ml1.A01.post(new RunnableC6240N7t(ml1));
        }
        this.A00.finish();
    }

    public void A02(Throwable th) {
        C5214Mjq.A00(this.A01, this.A03, this.A04, false);
    }
}
