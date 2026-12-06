package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5491Mqk implements ViewModelProvider.Factory {
    public FbUserSession A00;

    public ViewModel create(Class cls) {
        csz.A0q(cls, 0);
        if (!cls.isAssignableFrom(LD5.class)) {
            throw 18n.A0L(cls, "Unknown ViewModel class: ");
        }
        FbUserSession fbUserSession = this.A00;
        csz.A0q(fbUserSession, 0);
        LD5 ld5 = new LD5();
        ld5.A00 = fbUserSession;
        3Bf r4 = Dhh.A0z(false);
        ld5.A02 = r4;
        XdE xdE = (XdE) 190.A03(196676);
        ld5.A01 = xdE;
        39g r5 = 1wn.A03(new FbT(10, (5Bx) null), xdE.A05, r4);
        5zU viewModelScope = ViewModelKt.getViewModelScope(ld5);
        5FY r2 = 1wI.A01;
        QJa qJa = QJa.A00;
        C2374Lax c2374Lax = new C2374Lax();
        c2374Lax.A00 = qJa;
        c2374Lax.A01 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ld5.A03 = 1wL.A02(c2374Lax, viewModelScope, r5, r2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ld5;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
