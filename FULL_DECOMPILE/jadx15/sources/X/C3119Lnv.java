package X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lnv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3119Lnv extends 1NX {
    public long A00;
    public long A01;
    public Fragment A02;
    public 0YG A03;
    public FbUserSession A04;
    public ThreadKey A05;
    public MigColorScheme A06;
    public 4ax A07;
    public Function1 A08;
    public boolean A09;

    public 1Jx render(2Gk r25) {
        1i4 r18;
        String strA0I;
        int iBW2;
        2QF r20;
        int i;
        20X r3 = Fv3.A0S(r25, 0);
        long jA0W = 2J6.A0W();
        1Rt r6 = 2H1.A0g(r3, 1S9.A06(jA0W), 1S9.A06(jA0W));
        ArrayList arrayListA0z = 001.A0z();
        boolean z = this.A09;
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A06;
        if (z) {
            r18 = 1i4.A7C;
            strA0I = 2ZT.A0I(r25, 2132022391);
            iBW2 = migColorScheme.BW2();
            r20 = 2QF.A08;
            i = 131;
        } else {
            r18 = 1i4.A1h;
            strA0I = 2ZT.A0I(r25, 2132036369);
            iBW2 = migColorScheme.BW2();
            r20 = 2QF.A08;
            i = 132;
        }
        arrayListA0z.add(new C3397LsP(fbUserSession, r18, C6616NOn.A00(r3, r25, this, i), r20, migColorScheme, strA0I, iBW2));
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
