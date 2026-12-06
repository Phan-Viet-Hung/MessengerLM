package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;

/* JADX INFO: renamed from: X.Kcd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0382Kcd implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCutoverViewOpenHelper$openE2EEChatHeadAndRemoveOpenChatHead$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JuT A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ String A04;

    public RunnableC0382Kcd(FbUserSession fbUserSession, JuT juT, ThreadKey threadKey, ThreadKey threadKey2, String str) {
        this.A01 = juT;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A04 = str;
        this.A03 = threadKey2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        7dS r1 = this.A01.A06;
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = this.A02;
        String str = this.A04;
        r1.A03(fbUserSession, threadKey, (MessageDeepLinkInfo) null, (7HF) null, str, true, false);
        r1.A04(fbUserSession, this.A03, str);
    }
}
