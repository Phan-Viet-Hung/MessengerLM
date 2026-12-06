package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5499Mqs implements ViewModelProvider.Factory {
    public MetaAIPsiQueryModel A00;
    public boolean A01;
    public boolean A02;

    public ViewModel create(Class cls) {
        boolean z = this.A01;
        MetaAIPsiQueryModel metaAIPsiQueryModel = this.A00;
        boolean z2 = this.A02;
        csz.A0o(metaAIPsiQueryModel);
        LDH ldh = new LDH();
        ldh.A06 = z2;
        3Bf r0 = Dhg.A11(metaAIPsiQueryModel);
        ldh.A01 = r0;
        ldh.A04 = r0;
        3Bf r1 = 3Bd.A00(M7K.A00);
        ldh.A02 = r1;
        ldh.A05 = r1;
        3Bf r2 = Dhh.A0z(z);
        ldh.A00 = r2;
        ldh.A03 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldh;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
