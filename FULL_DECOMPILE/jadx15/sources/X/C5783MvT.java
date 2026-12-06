package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MvT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5783MvT implements InterfaceC6726NSu {
    public Fragment A00;
    public fum A01;

    public static final C5783MvT A00(Fragment fragment, FbUserSession fbUserSession) {
        QKl qKl = new QKl(fbUserSession, 47);
        C5783MvT c5783MvT = new C5783MvT();
        c5783MvT.A00 = fragment;
        c5783MvT.A01 = qKl;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5783MvT;
    }

    public void A01(Function1 function1, Function0 function0) {
        Fragment fragment = this.A00;
        fragment.getChildFragmentManager().A1P(new C5479MqY(1, function1, this, function0), fragment.getViewLifecycleOwner(), QJC.A00(17));
    }

    @Override // X.InterfaceC6726NSu
    public 1Gc AYO(QSE qse, Function0 function0, Function1 function1) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A00.mViewLifecycleOwnerLiveData.getValue();
        if (lifecycleOwner == null) {
            return null;
        }
        return 1G9.A05(new SUG(function0, function1, qse, lifecycleOwner, (5Bx) null, 30), LifecycleOwnerKt.getLifecycleScope(lifecycleOwner));
    }

    @Override // X.InterfaceC6726NSu
    public boolean Fsp(QkS qkS) {
        Fragment fragment = this.A00;
        if (!fragment.isAdded() || fragment.mView == null) {
            return false;
        }
        0YG r1 = 18l.A0E(fragment);
        if (r1.A1W() || r1.A0B) {
            return false;
        }
        r1.A0s();
        if (r1.A0a(QJC.A00(127)) != null) {
            return false;
        }
        this.A01.invoke(r1, qkS);
        return true;
    }
}
