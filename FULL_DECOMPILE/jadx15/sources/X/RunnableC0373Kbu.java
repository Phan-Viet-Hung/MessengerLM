package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;

/* JADX INFO: renamed from: X.Kbu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0373Kbu implements Runnable {
    public static final String __redex_internal_original_name = "MeSettingsQpInterstitialHelper$refreshQp$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Jia A02;

    public RunnableC0373Kbu(Context context, FbUserSession fbUserSession, Jia jia) {
        this.A02 = jia;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterstitialTrigger interstitialTrigger = new InterstitialTrigger(901, (String) null);
        7Ls r2 = (7Ls) 195.A02(165108);
        if (this.A02.A00) {
            7Ls.A01(this.A00, this.A01, r2, interstitialTrigger, 7cy.class, (Object) null);
        }
    }
}
