package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;

/* JADX INFO: renamed from: X.Kcs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0397Kcs implements Runnable {
    public static final String __redex_internal_original_name = "QRCodeDetectionHelper$onOpenThreadViewForUser$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ bDM A02;
    public final /* synthetic */ K45 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public RunnableC0397Kcs(FbUserSession fbUserSession, ThreadKey threadKey, bDM bdm, K45 k45, String str, String str2) {
        this.A03 = k45;
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = bdm;
        this.A04 = str;
        this.A05 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K45 k45 = this.A03;
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = this.A01;
        boolean zA08 = k45.A08(fbUserSession, threadKey, (MessageDeepLinkInfo) null, (7HF) null, "qr_code_camera", false);
        bDM bdm = this.A02;
        19I.A0H(bdm.A05);
        String str = this.A04;
        String str2 = this.A05;
        String strA0j = 18m.A0j(threadKey);
        if (zA08) {
            K4k.A02(fbUserSession, str, str2, strA0j);
        } else {
            K4k.A01(fbUserSession, str, str2, strA0j);
        }
        bdm.A0G = false;
    }
}
