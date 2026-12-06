package X;

import android.view.ViewManager;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NB2 implements Runnable {
    public static final String __redex_internal_original_name = "QPLOverlayUiController$attach$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MZM A01;
    public final /* synthetic */ iMJ A02;

    public NB2(FbUserSession fbUserSession, MZM mzm, iMJ imj) {
        this.A02 = imj;
        this.A00 = fbUserSession;
        this.A01 = mzm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2038, 264, -3);
        layoutParams.gravity = 80;
        iMJ imj = this.A02;
        ViewManager viewManager = (ViewManager) 19I.A0F(imj.A02);
        LithoView lithoView = imj.A04;
        viewManager.addView(lithoView, layoutParams);
        FbUserSession fbUserSession = this.A00;
        MZM mzm = this.A01;
        MWF mwf = imj.A00;
        csz.A0n(fbUserSession);
        csz.A0f(mwf);
        C2746Lhu c2746Lhu = new C2746Lhu();
        c2746Lhu.A00 = fbUserSession;
        c2746Lhu.A01 = mzm;
        c2746Lhu.A02 = mwf;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A12(c2746Lhu);
    }
}
