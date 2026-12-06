package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5492Mql implements ViewModelProvider.Factory {
    public FbUserSession A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* synthetic */ ViewModel create(Class cls) throws 0S4 {
        ViewModelProvider.Factory.-CC.$default$create(this, cls);
        throw 0S4.createAndThrow();
    }

    public ViewModel create(Class cls, 3CR r6) {
        csz.A0n(cls);
        if (cls.isAssignableFrom(LDF.class)) {
            FbUserSession fbUserSession = this.A00;
            csz.A0n(fbUserSession);
            LDF ldf = new LDF();
            ldf.A00 = fbUserSession;
            ldf.A01 = 19H.A00(131321);
            QJa qJa = QJa.A00;
            C2494Ld2 c2494Ld2 = new C2494Ld2();
            c2494Ld2.A01 = qJa;
            c2494Ld2.A00 = null;
            3Bf r0 = Dhh.A0y(c2494Ld2);
            ldf.A02 = r0;
            ldf.A03 = Dhg.A10((5Jf) null, r0);
            L8I.A0T(ldf, ViewModelKt.getViewModelScope(ldf), 71);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ldf;
        }
        throw new UnsupportedOperationException(002.A0N("ViewModel is not supported: ", cls));
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }
}
