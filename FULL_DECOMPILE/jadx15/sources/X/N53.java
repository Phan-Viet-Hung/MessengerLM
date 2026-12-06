package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N53 implements NT7 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 0YG A01;
    public final /* synthetic */ C5980Myh A02;

    public N53(Context context, 0YG r2, C5980Myh c5980Myh) {
        this.A02 = c5980Myh;
        this.A00 = context;
        this.A01 = r2;
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
    }

    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C4304MKb c4304MKb = (C4304MKb) obj;
        csz.A0n(c4304MKb);
        C5980Myh c5980Myh = this.A02;
        View view = c5980Myh.A00;
        if (view != null) {
            Context context = this.A00;
            0YG r3 = this.A01;
            FbUserSession fbUserSession = c5980Myh.A01;
            MigColorScheme migColorScheme = c5980Myh.A03;
            boolean z = c4304MKb.A01;
            6br.A00(context, view, r3, fbUserSession, c5980Myh.A02, migColorScheme, c4304MKb.A00, z);
        }
    }
}
