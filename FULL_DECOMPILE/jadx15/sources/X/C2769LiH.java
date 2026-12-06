package X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LiH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2769LiH extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public CharSequence A02;

    public 1Jx render(2Gk r14) {
        1Rt r3 = 2H1.A09(2H1.A0m(Fv3.A0S(r14, 0), Fv5.A0m(), Fv5.A0l()), 2J6.A0C());
        ArrayList arrayListA0z = 001.A0z();
        C2589LfM c2589LfMA04 = C3753LyC.A04(r14.A0D);
        c2589LfMA04.A23(this.A00);
        CharSequence charSequence = this.A02;
        C3753LyC c3753LyC = c2589LfMA04.A01;
        c3753LyC.A08 = charSequence;
        c3753LyC.A06 = 20V.A03;
        c3753LyC.A05 = 2QF.A0B;
        c3753LyC.A07 = this.A01;
        c3753LyC.A02 = Layout.Alignment.ALIGN_NORMAL;
        Fv6.A1D(c2589LfMA04, c2589LfMA04.A02, c2589LfMA04.A03);
        C3753LyC c3753LyC2 = c2589LfMA04.A01;
        if (c3753LyC2 != null) {
            arrayListA0z.add(c3753LyC2);
        }
        return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
