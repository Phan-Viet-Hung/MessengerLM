package X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0331Kae implements Runnable {
    public static final String __redex_internal_original_name = "QRCodeDetectionHelper$openQrCodeErrorDialog$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ bDM A01;

    public RunnableC0331Kae(FbUserSession fbUserSession, bDM bdm) {
        this.A00 = fbUserSession;
        this.A01 = bdm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bDM bdm = this.A01;
        new Jnj(bdm.A01, new K8C(bdm, 1), this.A00, KNW.A00, (Function0) null).A00.A0E();
    }
}
