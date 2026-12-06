package X;

import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Llu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2994Llu extends 1NX {
    public int A00;
    public FbUserSession A01;
    public 5nA A02;
    public MigColorScheme A03;
    public String A04;
    public boolean A05;

    public 1Jx render(2Gk r15) {
        1Rt r0 = 2QL.A0Q(Fv3.A0S(r15, 0), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        MigColorScheme migColorScheme = this.A03;
        1Rt r4 = Fv4.A0M(ViewOutlineProvider.BOUNDS, 20Y.A0K(Fv5.A0X(r0, migColorScheme), Fv6.A05(2QH.A04)));
        ArrayList arrayListA0z = 001.A0z();
        G0D g0dA04 = G0C.A04(r15.A0D);
        g0dA04.A26("");
        C5792Mvc c5792Mvc = new C5792Mvc(this, 2);
        G0C g0c = g0dA04.A01;
        g0c.A01 = c5792Mvc;
        g0dA04.A25(migColorScheme);
        g0dA04.A28(this.A05);
        g0c.A04 = this.A04;
        g0dA04.A24(this.A00);
        arrayListA0z.add(g0dA04.A23());
        return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
