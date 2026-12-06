package X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.NBj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6334NBj implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFlexController$3";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ YjC A02;
    public final /* synthetic */ 7PK A03;

    public RunnableC6334NBj(Activity activity, FbUserSession fbUserSession, YjC yjC, 7PK r4) {
        this.A01 = fbUserSession;
        this.A00 = activity;
        this.A02 = yjC;
        this.A03 = r4;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((Xgd) this.A03.A05.get()).A0C(this.A00, this.A01, this.A02, (YoG) null, (Object) null);
    }
}
