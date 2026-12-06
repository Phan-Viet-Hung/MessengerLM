package X;

import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lgs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2682Lgs extends 1NX {
    public int A00;
    public Function0 A01;

    public 1Jx render(2Gk r14) {
        1PS r1 = Fv3.A0N(r14);
        float fA00 = 18m.A00(r1.A0B);
        r14.A09(-1806748063, 0);
        try {
            1Rt r2 = C6611NOi.A01(20Y.A07((ViewOutlineProvider) 2Gp.A00(r14, new NMA(fA00, 5), new Object[]{Float.valueOf(fA00)}), 2QL.A0Q(Fv5.A0W(Fv3.A0R(r14), Fv3.A04(this.A00 + 32)), (1S9) null, (Float) null, ANR.A0i(), (Float) null), -16777216, -1996488704, 2J6.A0G()), this, 61);
            2JS r7 = 2JS.A04;
            2JR r8 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            2KG r3 = 2KB.A04(r1);
            r3.A25(2132541770);
            r3.A0f(24.0f);
            r3.A0S(24.0f);
            r3.A1X(r7);
            Fv7.A1H(r3, arrayListA0z);
            return new 2JV(r2, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r7, r8, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
