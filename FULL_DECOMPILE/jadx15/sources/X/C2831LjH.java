package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.LjH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2831LjH extends 1NX {
    public H2J A00;
    public MGY A01;
    public String A02;

    public 1Jx render(2Gk r31) {
        csz.A0q(r31, 0);
        r31.A09(1725872241, 0);
        try {
            2Vw.A00(r31, FwJ.A00(this, 57), new Object[]{this.A02});
            20X r3 = Fv3.A0R(r31);
            1Rt r19 = 2H1.A0E(2H1.A09(2QL.A04(r3), 2J6.A0R()), 1S9.A02(0.9f, Fv3.A03(MUM.A00(r31))));
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(AP1.A00(r31, 20Y.A0W(r3, new Fvx(88)), this.A00, (9B0) null, new Fvp(this, 151), (Function3) null, 1, 0, AbstractC1600L6t.A0D(), false, false, false));
            AbstractC1604L6x.A0u(2QL.A0D(2QL.A06(2H1.A00(2H1.A08(r3, 16.0f))), Fv8.A0o()), arrayListA0z, new ctk(r31, this, 67));
            return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
