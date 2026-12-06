package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NB8 implements Runnable {
    public static final String __redex_internal_original_name = "FallbackManager$getTimeoutRunnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C4699Ma8 A01;
    public final /* synthetic */ Runnable A02;

    public NB8(FbUserSession fbUserSession, C4699Ma8 c4699Ma8, Runnable runnable) {
        this.A00 = fbUserSession;
        this.A01 = c4699Ma8;
        this.A02 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A00;
        MX5 mx5 = (MX5) 1DJ.A06(fbUserSession, 131317);
        if (mx5.A00.A00.A01.get()) {
            return;
        }
        C4646MXu c4646MXu = mx5.A00.A00;
        if (c4646MXu.A01.compareAndSet(false, true)) {
            List list = c4646MXu.A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((Runnable) list.get(i)).run();
            }
        }
        C4699Ma8 c4699Ma8 = this.A01;
        if (C4699Ma8.A00(c4699Ma8)) {
            c4699Ma8.A01(fbUserSession, "timeout");
            return;
        }
        C5214Mjq.A00(fbUserSession, (C5214Mjq) 19I.A0F(c4699Ma8.A02), this.A02, c4699Ma8.A07);
        19I.A0D(c4699Ma8.A04).markerAnnotate(896612552, "failure_reason", "timeout");
        19I.A0D(c4699Ma8.A04).markerEnd(896612552, (short) 3);
    }
}
