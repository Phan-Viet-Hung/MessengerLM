package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.cms.ZeroCmsUtil;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class KbJ implements Runnable {
    public static final String __redex_internal_original_name = "ZeroCmsUtil$$ExternalSyntheticLambda0";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ZeroCmsUtil A01;

    public /* synthetic */ KbJ(FbUserSession fbUserSession, ZeroCmsUtil zeroCmsUtil) {
        this.A01 = zeroCmsUtil;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A02(this.A00, false);
    }
}
