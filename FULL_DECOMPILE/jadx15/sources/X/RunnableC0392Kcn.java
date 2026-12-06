package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Kcn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0392Kcn implements Runnable {
    public static final String __redex_internal_original_name = "MessengerInCallMenuEligibilityFetcher$fetchEligibility$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JgP A01;
    public final /* synthetic */ Jji A02;
    public final /* synthetic */ KHK A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public RunnableC0392Kcn(FbUserSession fbUserSession, JgP jgP, Jji jji, KHK khk, String str, boolean z) {
        this.A02 = jji;
        this.A04 = str;
        this.A00 = fbUserSession;
        this.A03 = khk;
        this.A05 = z;
        this.A01 = jgP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        4se r6 = HqC.A0u(this.A02.A00);
        String str = this.A04;
        r6.A04(new I1S(0, this.A01, this.A05), HqE.A0e(this.A03.ASe(), HqA.A08(this.A00, 65620)), str);
    }
}
