package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbN implements Runnable {
    public static final String __redex_internal_original_name = "BulkArchiveConfirmationController$show$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;

    public KbN(View view, FbUserSession fbUserSession, int i) {
        this.A01 = view;
        this.A02 = fbUserSession;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A01;
        if (view.isAttachedToWindow()) {
            FbUserSession fbUserSession = this.A02;
            int i = this.A00;
            Context context = view.getContext();
            Jzr jzr = Jzr.A00;
            String strA0i = 4HX.A0i(context.getResources(), i, 2131886119);
            csz.A0a(strA0i);
            jzr.A00(view, strA0i, context.getString(2132019978), Hqg.A00(context, view, fbUserSession, 6));
        }
    }
}
