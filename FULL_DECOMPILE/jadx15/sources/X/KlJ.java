package X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.spectra.contacts.view.SpectraProfileBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlJ extends Vuw implements Function1 {
    public final /* synthetic */ boolean $isVideoCall;
    public final /* synthetic */ long $peerUserId;
    public final /* synthetic */ SpectraProfileBottomSheetFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlJ(SpectraProfileBottomSheetFragment spectraProfileBottomSheetFragment, long j, boolean z) {
        super(1);
        this.this$0 = spectraProfileBottomSheetFragment;
        this.$isVideoCall = z;
        this.$peerUserId = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA02;
        ThreadKey threadKey = (ThreadKey) obj;
        csz.A0q(threadKey, 0);
        if (this.this$0.isAdded()) {
            Hro hro = (Hro) 190.A03(114914);
            boolean z = this.$isVideoCall;
            boolean z2 = true;
            boolean zA00 = 1WZ.A00(this.this$0.requireContext());
            if (z) {
                if (!zA00 && !1yw.A00(this.this$0.requireContext())) {
                    z2 = false;
                }
                SpectraProfileBottomSheetFragment spectraProfileBottomSheetFragment = this.this$0;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                strA02 = hro.A03(((BaseMigBottomSheetDialogFragment) spectraProfileBottomSheetFragment).fbUserSession, threadKey, z2, false);
            } else {
                if (!zA00 && !1yw.A00(this.this$0.requireContext())) {
                    z2 = false;
                }
                SpectraProfileBottomSheetFragment spectraProfileBottomSheetFragment2 = this.this$0;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                strA02 = hro.A02(((BaseMigBottomSheetDialogFragment) spectraProfileBottomSheetFragment2).fbUserSession, threadKey, z2, false);
            }
            boolean z3 = this.$isVideoCall;
            5QO r5 = new 5QO(threadKey, (CallSurfaceLoggingParams) null, 18l.A0f(), strA02, (String) null, "profile_in_messenger", (String) null, (String) null, this.$peerUserId, z3, true, false, false);
            SpectraProfileBottomSheetFragment spectraProfileBottomSheetFragment3 = this.this$0;
            boolean z4 = this.$isVideoCall;
            FragmentActivity fragmentActivityRequireActivity = spectraProfileBottomSheetFragment3.requireActivity();
            190.A03(247618);
            Rp6 rp6 = new Rp6(fragmentActivityRequireActivity);
            S8f s8f = new S8f(r5, spectraProfileBottomSheetFragment3, 5);
            if (z4) {
                rp6.A02(fragmentActivityRequireActivity, s8f, (Function0) null, false, false, false);
            } else {
                rp6.A03(fragmentActivityRequireActivity, s8f, false, false);
            }
        }
        return Unit.INSTANCE;
    }
}
