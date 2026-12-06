package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Mz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5995Mz2 implements InterfaceC0714KoR {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 0YG A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;

    public C5995Mz2(Context context, 0YG r2, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A02 = fbUserSession;
        this.A03 = threadKey;
        this.A01 = r2;
        this.A00 = context;
    }

    @Override // X.InterfaceC0714KoR
    public final void onClick(View view) {
        csz.A0n(view);
        C5226Mk5 c5226Mk5 = (C5226Mk5) 195.A02(131304);
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKey = this.A03;
        C5226Mk5.A01(EnumC4236MHl.THREADVIEW_PILL, EnumC4233MHi.THREAD_INFO, fbUserSession, threadKey, c5226Mk5, null, null);
        0YG r3 = this.A01;
        Activity activity = r3.A05.A00;
        if (activity != null) {
            Context context = this.A00;
            ((5LF) 18w.A00(98828).get()).A7G(context, r3, 7HZ.A0w, fbUserSession, threadKey, new C6554NMc(3, activity, context, view, fbUserSession, threadKey), C6566NMo.A07(120));
        }
    }
}
