package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5493Mqm implements ViewModelProvider.Factory {
    public 5tF A00;
    public String A01;

    public ViewModel create(Class cls) {
        csz.A0q(cls, 0);
        if (!cls.isAssignableFrom(LD6.class)) {
            throw 001.A0O("Unknown ViewModel class");
        }
        5tF r1 = this.A00;
        String str = this.A01;
        csz.A0q(r1, 0);
        csz.A0g(str);
        LD6 ld6 = new LD6();
        ld6.A00 = r1;
        ld6.A01 = str;
        C4737Map c4737Map = new C4737Map();
        c4737Map.A00 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        3Bf r0 = Dhg.A11(c4737Map);
        ld6.A02 = r0;
        ld6.A03 = Dhg.A10((5Jf) null, r0);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ld6;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
