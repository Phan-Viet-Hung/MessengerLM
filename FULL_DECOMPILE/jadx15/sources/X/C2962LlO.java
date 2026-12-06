package X;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LlO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2962LlO extends 1NX {
    public int A00;
    public Fragment A01;
    public InterfaceC6707NSb A02;
    public Function1 A03;
    public boolean A04;

    public 1Jx render(2Gk r25) {
        csz.A0q(r25, 0);
        r25.A09(-716607373, 0);
        try {
            r25.A09(-1963042643, 0);
            try {
                C4688MZu c4688MZu = (C4688MZu) C6567NMp.A06(r25, new Object[0], 31);
                r25.A07();
                r25.A07();
                r25.A09(-716607372, 0);
                Function1 function1A03 = C6613NOk.A03(r25, this, 25);
                1Rt r14 = 2H1.A0S(2H1.A02(2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), AbstractC5346Mmq.A0K(r25, MGX.A1E));
                ArrayList arrayListA0z = 001.A0z();
                InterfaceC6707NSb interfaceC6707NSb = this.A02;
                int i = this.A00;
                Fragment fragment = this.A01;
                if (fragment == null) {
                    throw 001.A0P();
                }
                arrayListA0z.add(new C3443Lt9(fragment, c4688MZu, this.A04 ? MBT.ImageAndVideo : MBT.ImageOnly, interfaceC6707NSb, null, null, function1A03, i, true, false));
                return new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r25.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r25.A07();
            throw th2;
        }
    }
}
