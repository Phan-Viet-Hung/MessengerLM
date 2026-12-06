package X;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lo3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3127Lo3 extends 1NX {
    public int A00;
    public Fragment A01;
    public C4688MZu A02;
    public MBT A03;
    public InterfaceC6707NSb A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public boolean A09;

    public 1Jx render(2Gk r47) {
        csz.A0q(r47, 0);
        r47.A09(-321307025, 0);
        try {
            Function1 function1A02 = C1612L7f.A02(r47, this, 141);
            boolean z = this.A09;
            float fA03 = z ? 0.0f : AbstractC5346Mmq.A03(r47, MGX.A1E);
            20X r6 = 1Rt.A02;
            1Rt r36 = 2H1.A0S(2H1.A02(2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), Fv7.A0w(fA03));
            ArrayList arrayListA0z = 001.A0z();
            String str = this.A05;
            if (str != null) {
                arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0l(2H1.A02(r6), Fv5.A0m(), Fv5.A0l()), 1QN.A01, null, 1RT.A03, MGY.A2p, MGV.A05, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            InterfaceC6707NSb interfaceC6707NSb = this.A04;
            int i = this.A00;
            Fragment fragment = this.A01;
            if (fragment == null) {
                throw 001.A0P();
            }
            arrayListA0z.add(new C3443Lt9(fragment, this.A02, this.A03, interfaceC6707NSb, this.A07, this.A06, function1A02, i, !z, true));
            return new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r47.A07();
            throw th;
        }
    }
}
