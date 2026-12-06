package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Kcm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0391Kcm implements Runnable {
    public static final String __redex_internal_original_name = "BizCallingPageExperimentFetcher$fetch$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 1ck A01;
    public final /* synthetic */ Kn9 A02;
    public final /* synthetic */ Jpb A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public RunnableC0391Kcm(FbUserSession fbUserSession, 1ck r2, Kn9 kn9, Jpb jpb, String str, String str2) {
        this.A04 = str;
        this.A03 = jpb;
        this.A05 = str2;
        this.A00 = fbUserSession;
        this.A01 = r2;
        this.A02 = kn9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.A04;
        String strA0b = str.length() == 0 ? "" : 0SF.A0b(":", str);
        HqC.A0u(this.A03.A00).A04(new I1R(this.A02, 0), HqE.A0e(this.A01, HqA.A08(this.A00, 65620)), 0SF.A15("biz_calling_page_experiment:", "pstn_call_from_messenger_v2", ":", this.A05, strA0b));
    }
}
