package X;

import com.facebook.messaging.wellbeing.spectra.contacts.view.SpectraProfileBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNK implements InterfaceC0801Kpr {
    public final /* synthetic */ SpectraProfileBottomSheetFragment A00;

    public KNK(SpectraProfileBottomSheetFragment spectraProfileBottomSheetFragment) {
        this.A00 = spectraProfileBottomSheetFragment;
    }

    @Override // X.InterfaceC0801Kpr
    public void EOp() {
        SpectraProfileBottomSheetFragment.A06(this.A00, false);
    }

    @Override // X.InterfaceC0801Kpr
    public void EZn() {
        this.A00.A1O();
    }

    @Override // X.InterfaceC0801Kpr
    public void EdF() {
    }

    @Override // X.InterfaceC0801Kpr
    public void EgQ(2Vu r1, 2Vu r2) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0801Kpr
    public void EpD() throws 0S4 {
        SpectraProfileBottomSheetFragment spectraProfileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        User user = spectraProfileBottomSheetFragment.A03;
        if (user == null) {
            HqA.A10();
            throw 0S4.createAndThrow();
        }
        Jzw.A00.A00(spectraProfileBottomSheetFragment.requireContext(), ((BaseMigBottomSheetDialogFragment) spectraProfileBottomSheetFragment).fbUserSession, 4HW.A0U(user.A18), Hqz.A02(spectraProfileBottomSheetFragment, 110));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0801Kpr
    public void F4D(String str) throws 0S4 {
        throw 0S4.createAndThrow();
    }

    @Override // X.InterfaceC0801Kpr
    public void FEK() {
    }

    @Override // X.InterfaceC0801Kpr
    public void FES() {
    }

    @Override // X.InterfaceC0801Kpr
    public void FFe() {
        SpectraProfileBottomSheetFragment.A06(this.A00, true);
    }
}
