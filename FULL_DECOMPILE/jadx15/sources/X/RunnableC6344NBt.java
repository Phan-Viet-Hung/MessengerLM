package X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.NBt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6344NBt implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFreemiumController$2";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ YjC A02;
    public final /* synthetic */ 9Cz A03;
    public final /* synthetic */ 7PP A04;

    public RunnableC6344NBt(Activity activity, FbUserSession fbUserSession, YjC yjC, 9Cz r4, 7PP r5) {
        this.A01 = fbUserSession;
        this.A00 = activity;
        this.A02 = yjC;
        this.A03 = r4;
        this.A04 = r5;
    }

    @Override // java.lang.Runnable
    public void run() {
        Xgd xgd = (Xgd) this.A04.A06.get();
        FbUserSession fbUserSession = this.A01;
        xgd.A0C(this.A00, fbUserSession, this.A02, this.A03, 7Bs.A13());
    }
}
