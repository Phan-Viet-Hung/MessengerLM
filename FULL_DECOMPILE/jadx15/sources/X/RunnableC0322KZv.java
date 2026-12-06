package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.KZv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class RunnableC0322KZv implements Runnable {
    public static final String __redex_internal_original_name = "GmailAcquisitionUtil$$ExternalSyntheticLambda0";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ K4f A01;

    public /* synthetic */ RunnableC0322KZv(FbUserSession fbUserSession, K4f k4f) {
        this.A01 = k4f;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                K4f.A00(this.A00, this.A01);
            } catch (RuntimeException e) {
                0sS.A0H(K4f.A07, "Failed to refresh google accounts", e);
            }
        } finally {
            K4f.A08.set(false);
        }
    }
}
