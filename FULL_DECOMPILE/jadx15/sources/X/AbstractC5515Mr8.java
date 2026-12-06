package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/* JADX INFO: renamed from: X.Mr8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5515Mr8 implements ViewModelProvider.Factory {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.063 */
    public ViewModel A00() throws 063 {
        throw new 063("Must be implemented by subclass");
    }

    public ViewModel A01(3CR r2) {
        return A00();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.063 */
    public final ViewModel create(Class cls) throws 063 {
        ViewModel viewModelA00 = A00();
        csz.A0t(viewModelA00, "null cannot be cast to non-null type T of com.meta.hatch.common.mvvm.HatchViewModelFactory.create");
        return viewModelA00;
    }

    public final ViewModel create(Class cls, 3CR r4) {
        csz.A0o(r4);
        ViewModel viewModelA01 = A01(r4);
        csz.A0t(viewModelA01, "null cannot be cast to non-null type T of com.meta.hatch.common.mvvm.HatchViewModelFactory.create");
        return viewModelA01;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }
}
