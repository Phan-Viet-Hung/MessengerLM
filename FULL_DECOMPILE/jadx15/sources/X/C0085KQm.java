package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* JADX INFO: renamed from: X.KQm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0085KQm implements InterfaceC0762KpD {
    public final /* synthetic */ ImmersiveProfileBottomSheetFragment A00;

    public C0085KQm(ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment) {
        this.A00 = immersiveProfileBottomSheetFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0762KpD
    public void EHR() throws 0S4 {
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        5KX r0 = immersiveProfileBottomSheetFragment.A01;
        if (r0 == null || !r0.E4M()) {
            return;
        }
        immersiveProfileBottomSheetFragment.A1O();
        Context contextRequireContext = immersiveProfileBottomSheetFragment.requireContext();
        5KX r1 = immersiveProfileBottomSheetFragment.A01;
        if (r1 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        RlW.A00(contextRequireContext, immersiveProfileBottomSheetFragment, r1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0762KpD
    public void EHS() throws 0S4 {
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        immersiveProfileBottomSheetFragment.A1O();
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        5KX r0 = immersiveProfileBottomSheetFragment.A01;
        if (r0 == null || !r0.E4M()) {
            return;
        }
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
        5KX r1 = immersiveProfileBottomSheetFragment.A01;
        if (r1 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        RlW.A01(immersiveProfileBottomSheetFragment, fbUserSession, r1);
    }
}
