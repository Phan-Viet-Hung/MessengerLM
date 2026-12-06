package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPH implements InterfaceC0755Kp6 {
    public final 19I A00 = 19h.A00(115214);
    public final FbUserSession A01;
    public final 5KX A02;

    public KPH(FbUserSession fbUserSession, 5KX r3) {
        this.A01 = fbUserSession;
        this.A02 = r3;
    }

    @Override // X.InterfaceC0755Kp6
    public void Fu6(ThreadKey threadKey, int i, boolean z) {
        csz.A0n(threadKey);
        Fu7(threadKey, null, i, z);
    }

    @Override // X.InterfaceC0755Kp6
    public void Fu7(ThreadKey threadKey, String str, int i, boolean z) {
        csz.A0n(threadKey);
        5KX r2 = this.A02;
        if (r2.E4M()) {
            HqA.A17(((Jq9) 19I.A0F(this.A00)).A00(threadKey, (String) null, str, i), r2, "thread_settings_fragment");
        }
    }
}
