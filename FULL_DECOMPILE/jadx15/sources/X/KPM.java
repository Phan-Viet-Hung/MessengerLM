package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPM implements InterfaceC0691Ko4 {
    public final /* synthetic */ AiSingleSubscriptionBottomSheetDialogFragment A00;

    public KPM(AiSingleSubscriptionBottomSheetDialogFragment aiSingleSubscriptionBottomSheetDialogFragment) {
        this.A00 = aiSingleSubscriptionBottomSheetDialogFragment;
    }

    @Override // X.InterfaceC0691Ko4
    public void F2K(List list) {
        if (list.isEmpty()) {
            return;
        }
        AiSingleSubscriptionBottomSheetDialogFragment aiSingleSubscriptionBottomSheetDialogFragment = this.A00;
        IpS ipS = (IpS) list.get(0);
        1cg r0 = BaseMigBottomSheetDialogFragment.A00;
        LithoView lithoView = aiSingleSubscriptionBottomSheetDialogFragment.A01;
        if (lithoView != null) {
            String str = ipS.A0A;
            if (str == null) {
                str = "";
            }
            MigColorScheme migColorSchemeA1r = aiSingleSubscriptionBottomSheetDialogFragment.A1r();
            csz.A0o(migColorSchemeA1r);
            Ish ish = new Ish();
            ish.A01 = str;
            ish.A00 = migColorSchemeA1r;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A12(ish);
        }
        LithoView lithoView2 = aiSingleSubscriptionBottomSheetDialogFragment.A00;
        if (lithoView2 != null) {
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) aiSingleSubscriptionBottomSheetDialogFragment).fbUserSession;
            MigColorScheme migColorSchemeA1r2 = aiSingleSubscriptionBottomSheetDialogFragment.A1r();
            KfH kfHA0y = HqA.A0y(aiSingleSubscriptionBottomSheetDialogFragment, 3);
            Fv6.A1X(fbUserSession, ipS, migColorSchemeA1r2);
            Itz itz = new Itz();
            itz.A00 = fbUserSession;
            itz.A01 = ipS;
            itz.A02 = migColorSchemeA1r2;
            itz.A03 = kfHA0y;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView2.A12(itz);
        }
    }
}
