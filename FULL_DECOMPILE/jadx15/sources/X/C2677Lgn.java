package X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lgn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2677Lgn extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;

    public 1Jx render(2Gk r22) {
        20X r2 = Fv3.A0S(r22, 0);
        1Rt r10 = 2H1.A02(r2);
        2JR r16 = 2JR.A05;
        ArrayList arrayListA0z = 001.A0z();
        Fv5.A19(4HX.A0I().A0B(1i4.A2I, this.A01.DYa()), ImageView.ScaleType.FIT_CENTER, 20Y.A0T(2QL.A04(2H1.A0E(2H1.A0d(r2, Fv6.A0p(), 1S9.A06(2J6.A0V())), 2J6.A0A())), new Soa(r22, 112)), arrayListA0z, true);
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r16, (5tT) null, (String) null, arrayListA0z, false);
    }
}
