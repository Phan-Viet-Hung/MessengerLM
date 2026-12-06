package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ljb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2851Ljb extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public Function1 A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r34) throws 0S4 {
        csz.A0q(r34, 0);
        r34.A09(-2088731300, 0);
        try {
            2Vu r30 = Fv5.A0H(r34, C1629L7w.A03(this, 142));
            2JR r15 = 2JR.A03;
            2JS r14 = 2JS.A04;
            20X r8 = 1Rt.A02;
            1Rt r13 = 2H1.A02(r8);
            ArrayList arrayListA0z = 001.A0z();
            List list = this.A02;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                ZxI zxI = (ZxI) obj;
                1Rt r19 = 2H1.A0K(r8, ANT.A0U((int) (i == list.size() - 1 ? 0.0f : r34.A0D.A04().getDimension(2QH.A04.sizeRes))));
                ArrayList arrayListA0z2 = 001.A0z();
                FbUserSession fbUserSession = this.A00;
                MigColorScheme migColorScheme = this.A01;
                boolean zA0q = 002.A0q(i, Fv7.A04(r30));
                1Rt r0 = 20Y.A0T(r8, new NNK(i, 2, zxI, r30, this));
                18m.A0r(1, fbUserSession, migColorScheme, zxI);
                C3357Lrl c3357Lrl = new C3357Lrl();
                c3357Lrl.A00 = fbUserSession;
                c3357Lrl.A03 = migColorScheme;
                c3357Lrl.A02 = zxI;
                c3357Lrl.A04 = zA0q;
                c3357Lrl.A01 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3357Lrl);
                arrayListA0z.add(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                i = i2;
            }
            return Fv5.A0e(r13, r14, r15, arrayListA0z);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
