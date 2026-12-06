package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LkK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2896LkK extends 1NX {
    public String A00;
    public Function0 A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    public 1Jx render(2Gk r33) {
        boolean z;
        MGY mgy;
        MGY mgy2;
        csz.A0q(r33, 0);
        if (this.A03) {
            z = this.A02;
        }
        1Rt r22 = Fv3.A0T();
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A00;
        Integer num = 0Rv.A00;
        Integer num2 = z ? num : 0Rv.A0N;
        MGT mgt = MGT.A0L;
        if (z) {
            mgy = MGY.A2U;
            mgy2 = MGY.A2X;
        } else {
            mgy = MGY.A3N;
            mgy2 = this.A02 ? MGY.A2d : MGY.A1M;
        }
        boolean z2 = this.A02;
        Function0 function0 = this.A01;
        Integer numA0w = AbstractC1600L6t.A0w();
        arrayListA0z.add(new C3485Ltp(null, null, null, mgy, mgy2, null, mgt, null, str, num, num2, num, numA0w, numA0w, function0, z2, true));
        return new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
