package X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBloksLogin;
import com.facebook.quicklog.QuickPerformanceLogger;

/* JADX INFO: renamed from: X.LFq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1798LFq extends RGh {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ AccountLoginSegueBloksLogin A02;
    public final /* synthetic */ C5214Mjq A03;
    public final /* synthetic */ C4699Ma8 A04;
    public final /* synthetic */ QuickPerformanceLogger A05;
    public final /* synthetic */ MX5 A06;
    public final /* synthetic */ Runnable A07;

    public C1798LFq(Activity activity, FbUserSession fbUserSession, AccountLoginSegueBloksLogin accountLoginSegueBloksLogin, C5214Mjq c5214Mjq, C4699Ma8 c4699Ma8, QuickPerformanceLogger quickPerformanceLogger, MX5 mx5, Runnable runnable) {
        this.A05 = quickPerformanceLogger;
        this.A04 = c4699Ma8;
        this.A03 = c5214Mjq;
        this.A00 = activity;
        this.A06 = mx5;
        this.A01 = fbUserSession;
        this.A07 = runnable;
        this.A02 = accountLoginSegueBloksLogin;
    }

    public void A01() {
        this.A05.markerPoint(896612552, "request_login_screen_end");
        C4699Ma8 c4699Ma8 = this.A04;
        Runnable runnable = c4699Ma8.A06;
        if (runnable != null) {
            c4699Ma8.A01.removeCallbacks(runnable);
        }
        C5214Mjq c5214Mjq = this.A03;
        if (!C5214Mjq.A02(c5214Mjq)) {
            ML1 ml1 = c5214Mjq.A01;
            ml1.A01.post(new RunnableC6240N7t(ml1));
        }
        this.A00.finish();
    }

    public void A02(Throwable th) {
        if (this.A06.A00.A00.A01.get()) {
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A05;
        quickPerformanceLogger.markerPoint(896612552, "request_login_screen_end");
        C4699Ma8 c4699Ma8 = this.A04;
        Runnable runnable = c4699Ma8.A06;
        if (runnable != null) {
            c4699Ma8.A01.removeCallbacks(runnable);
        }
        quickPerformanceLogger.markerAnnotate(896612552, "failure_reason", (th == null || th.getMessage() == null) ? "unknown" : th.getMessage());
        FbUserSession fbUserSession = this.A01;
        if (C4699Ma8.A00(c4699Ma8)) {
            c4699Ma8.A01(fbUserSession, "failure");
        } else {
            C5214Mjq.A00(fbUserSession, this.A03, this.A07, false);
            quickPerformanceLogger.markerEnd(896612552, (short) 3);
        }
    }
}
