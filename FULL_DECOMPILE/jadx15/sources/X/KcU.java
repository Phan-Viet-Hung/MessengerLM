package X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.quickpromotion.interstitial.ui.bottomsheet.MessengerQpBottomSheetFragment;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcU implements Runnable {
    public static final String __redex_internal_original_name = "MessengerQuickPromotionInterstitialManager$launchMsysInterstitialBottomSheet$1";
    public final /* synthetic */ 0YG A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterstitialTrigger A02;
    public final /* synthetic */ 7dZ A03;

    public KcU(0YG r1, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, 7dZ r4) {
        this.A01 = fbUserSession;
        this.A00 = r1;
        this.A02 = interstitialTrigger;
        this.A03 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        0YG r5 = this.A00;
        InterstitialTrigger interstitialTrigger = this.A02;
        7dZ r2 = this.A03;
        Bundle bundleA06 = 001.A06();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA06.putParcelable("qp_view_model", new OpaqueParcelable(new MessengerQuickPromotionViewModel(interstitialTrigger.A01, r2)));
        bundleA06.putParcelable("qp_trigger", new OpaqueParcelable(interstitialTrigger));
        MessengerQpBottomSheetFragment messengerQpBottomSheetFragment = new MessengerQpBottomSheetFragment();
        messengerQpBottomSheetFragment.setArguments(bundleA06);
        08j r1 = Fv3.A0B(r5);
        r1.A0Q(messengerQpBottomSheetFragment, "MessengerInterstitialBaseFragment");
        r1.A07();
    }
}
