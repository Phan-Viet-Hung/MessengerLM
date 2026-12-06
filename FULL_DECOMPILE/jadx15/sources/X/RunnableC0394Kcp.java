package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Kcp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0394Kcp implements Runnable {
    public static final String __redex_internal_original_name = "ChatSuggestionHelper$handleMenuItemClick$1$onSuccess$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Xy7 A02;
    public final /* synthetic */ Jsp A03;
    public final /* synthetic */ JX0 A04;
    public final /* synthetic */ Boolean A05;

    public RunnableC0394Kcp(Context context, FbUserSession fbUserSession, Xy7 xy7, Jsp jsp, JX0 jx0, Boolean bool) {
        this.A02 = xy7;
        this.A05 = bool;
        this.A03 = jsp;
        this.A01 = fbUserSession;
        this.A04 = jx0;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.Fxb();
        if (18n.A1U(this.A05)) {
            this.A03.A01(this.A01);
            return;
        }
        HvU hvUA05 = Fv7.A0p().A05(this.A00);
        hvUA05.A0L(2132020650);
        hvUA05.A03(2132020648);
        hvUA05.A0G(K7D.A00, 2132020649);
        hvUA05.A0E();
    }
}
