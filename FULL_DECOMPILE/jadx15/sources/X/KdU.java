package X;

import com.facebook.litho.ComponentTree;
import com.facebook.messaging.wellbeing.spectra.contacts.view.SpectraFriendRequestBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdU implements Sen {
    public final int $t;
    public final Object A00;

    @NeverInline
    public KdU(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r6) throws 0Up {
        if (this.$t != 0) {
            ANt aNt = (ANt) ((MailboxNullable) obj).value;
            if (aNt != null) {
                56H r2 = (56H) this.A00;
                CompositeThreadThemeInfo compositeThreadThemeInfoA03 = ANx.A03((0AM) 18k.A0n(r2.A02), aNt);
                if (compositeThreadThemeInfoA03 == null) {
                    compositeThreadThemeInfoA03 = 33e.A00;
                }
                r2.A09 = true;
                r2.A0E(compositeThreadThemeInfoA03);
            }
        } else {
            if (!(obj instanceof J4N) && !(obj instanceof J4O)) {
                throw 18k.A1A();
            }
            SpectraFriendRequestBottomSheetFragment spectraFriendRequestBottomSheetFragment = (SpectraFriendRequestBottomSheetFragment) this.A00;
            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
            if (spectraFriendRequestBottomSheetFragment.isAdded()) {
                ComponentTree componentTreeA00 = spectraFriendRequestBottomSheetFragment.A24().A01;
                if (componentTreeA00 == null) {
                    componentTreeA00 = ComponentTree.A01(spectraFriendRequestBottomSheetFragment.requireContext(), spectraFriendRequestBottomSheetFragment).A00();
                    spectraFriendRequestBottomSheetFragment.A24().A14(componentTreeA00);
                }
                componentTreeA00.A0V(spectraFriendRequestBottomSheetFragment.A23(Fv5.A0E(spectraFriendRequestBottomSheetFragment.requireContext())));
            }
        }
        return Unit.INSTANCE;
    }
}
