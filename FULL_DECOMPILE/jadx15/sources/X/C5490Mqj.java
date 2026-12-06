package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5490Mqj implements ViewModelProvider.Factory {
    public 2Ec A00;

    public ViewModel create(Class cls) {
        csz.A0n(cls);
        if (!cls.isAssignableFrom(LD4.class)) {
            throw 18n.A0L(cls, "Unknown ViewModel class: ");
        }
        2Ec r0 = this.A00;
        csz.A0n(r0);
        LD4 ld4 = new LD4();
        ld4.A01 = r0;
        ld4.A00 = new MutableLiveData("");
        ld4.A02 = "";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ld4;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
