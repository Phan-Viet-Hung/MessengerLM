package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbO implements Runnable {
    public static final String __redex_internal_original_name = "BulkArchiveConfirmationController$show$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;

    public KbO(View view, FbUserSession fbUserSession, int i) {
        this.A01 = view;
        this.A02 = fbUserSession;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A01;
        view.post(new KbN(view, this.A02, this.A00));
    }
}
