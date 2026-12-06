package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lk4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2880Lk4 extends 1NX {
    public int A00;
    public 1Rt A01;
    public List A02;
    public Function1 A03;

    public 1Jx render(2Gk r37) {
        Object objInvoke;
        csz.A0q(r37, 0);
        List list = this.A02;
        int size = list.size();
        int i = this.A00;
        int i2 = (size / i) + (list.size() % i == 0 ? 0 : 1);
        1Rt r4 = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        for (int i3 = 0; i3 < i2; i3++) {
            20X r12 = 1Rt.A02;
            1Rt r25 = 2QL.A0Q(2H1.A02(r12), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            for (int i4 = 0; i4 < i; i4++) {
                Object objA13 = QJb.A13(list, (i * i3) + i4);
                if (objA13 == null) {
                    objInvoke = new 2JV(2H1.A02(r12), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                } else {
                    objInvoke = this.A03.invoke(objA13);
                    if (objInvoke != null) {
                    }
                }
                arrayListA0z2.add(objInvoke);
            }
            arrayListA0z.add(new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return Fv5.A0d(r4, arrayListA0z, false);
    }
}
