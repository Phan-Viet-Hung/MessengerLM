package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KVx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0222KVx implements 779 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C0222KVx(I05 i05, MigColorScheme migColorScheme, Function0 function0, int i) {
        this.$t = i;
        this.A02 = i05;
        this.A00 = migColorScheme;
        this.A01 = function0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private IwJ A00(1PS r9, QN9 qn9) throws 0S4 {
        csz.A0n(r9);
        csz.A0o(qn9);
        I05 i05 = (I05) this.A02;
        FbUserSession fbUserSession = i05.A00;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        MigColorScheme migColorScheme = (MigColorScheme) this.A00;
        Fv3.A1P(r9);
        Izn izn = new Izn();
        FbUserSession fbUserSession2 = i05.A00;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        izn.A00 = fbUserSession2;
        izn.A02 = qn9;
        izn.A01 = migColorScheme;
        VE7 ve7 = new VE7(0, (Function0) this.A01);
        Bundle bundle = ((Fragment) i05).mArguments;
        Long lA0v = bundle != null ? Fv5.A0v(bundle, "consumer_id") : null;
        csz.A0o(migColorScheme);
        IwJ iwJ = new IwJ();
        iwJ.A00 = fbUserSession;
        iwJ.A02 = migColorScheme;
        iwJ.A04 = qn9;
        iwJ.A01 = izn;
        iwJ.A03 = ve7;
        iwJ.A06 = "thread";
        iwJ.A05 = lA0v;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iwJ;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private IwJ A01(1PS r9, QN9 qn9) throws 0S4 {
        csz.A0n(r9);
        csz.A0o(qn9);
        I05 i05 = (I05) this.A02;
        FbUserSession fbUserSession = i05.A00;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        MigColorScheme migColorScheme = (MigColorScheme) this.A00;
        Fv3.A1P(r9);
        Izo izo = new Izo();
        FbUserSession fbUserSession2 = i05.A00;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        izo.A00 = fbUserSession2;
        izo.A02 = qn9;
        izo.A01 = migColorScheme;
        VE7 ve7 = new VE7(0, (Function0) this.A01);
        Bundle bundle = ((Fragment) i05).mArguments;
        Long lA0v = bundle != null ? Fv5.A0v(bundle, "consumer_id") : null;
        csz.A0o(migColorScheme);
        IwJ iwJ = new IwJ();
        iwJ.A00 = fbUserSession;
        iwJ.A02 = migColorScheme;
        iwJ.A04 = qn9;
        iwJ.A01 = izo;
        iwJ.A03 = ve7;
        iwJ.A06 = "user_inbox";
        iwJ.A05 = lA0v;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iwJ;
    }

    public /* bridge */ /* synthetic */ 1Jx FVx(1PS r2, Object obj) {
        QN9 qn9 = (QN9) obj;
        return this.$t != 0 ? A01(r2, qn9) : A00(r2, qn9);
    }

    public 1Jx FWC(1PS r2) {
        int i = this.$t;
        csz.A0n(r2);
        return i != 0 ? A01(r2, QN9.A00()) : A00(r2, QN9.A00());
    }
}
