package X;

import com.facebook.messaging.photobucket.share.ShareMomentBottomSheetFragment;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KQq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0088KQq implements Hlz {
    public final /* synthetic */ ShareMomentBottomSheetFragment A00;

    public C0088KQq(ShareMomentBottomSheetFragment shareMomentBottomSheetFragment) {
        this.A00 = shareMomentBottomSheetFragment;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    public 1Jx Ac0(1PS r6, MigColorScheme migColorScheme) {
        boolean z;
        csz.A0o(migColorScheme);
        ShareMomentBottomSheetFragment shareMomentBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        Iqf iqf = (Iqf) ((ShareMomentViewModel) shareMomentBottomSheetFragment.A01.getValue()).A0c.getValue();
        JHt jHt = iqf.A01;
        boolean z2 = jHt instanceof iDy;
        boolean z3 = jHt instanceof J2O;
        if (!iqf.A04.isEmpty() && !z2) {
            z = z3 ? false : true;
        }
        HqO hqOA0G = HqO.A0G(shareMomentBottomSheetFragment, 150);
        HqO hqOA0G2 = HqO.A0G(shareMomentBottomSheetFragment, 151);
        GM4 gm4 = new GM4();
        gm4.A03 = z;
        gm4.A00 = migColorScheme;
        gm4.A02 = hqOA0G;
        gm4.A01 = hqOA0G2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gm4;
    }
}
