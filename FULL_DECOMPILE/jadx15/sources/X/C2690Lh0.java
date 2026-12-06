package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2690Lh0 extends 1NX {
    public 1Jx A00;
    public Function1 A01;

    public 1Jx render(2Gk r37) {
        1Jx r0;
        csz.A0q(r37, 0);
        long jA09 = 2J6.A09();
        1S9 r27 = 1S9.A06(jA09);
        20X r12 = 1Rt.A02;
        1Rt r26 = 2H1.A0W(r12, Fv5.A0l());
        ArrayList arrayListA0z = 001.A0z();
        int i = 0;
        do {
            1S9 r13 = 1S9.A06(jA09);
            ArrayList arrayListA0z2 = 001.A0z();
            for (int i2 = 0; i2 < 3; i2++) {
                1Rt r16 = 2H1.A09(2QL.A0Q(r12, Fv8.A0o(), 7Bs.A0d(), (Float) null, (Float) null), 2J6.A0C());
                ArrayList arrayListA0z3 = 001.A0z();
                if (i < 3) {
                    Object objA10 = AbstractC1601L6u.A10(this.A01, (i * 3) + i2 + 1);
                    if (objA10 != null) {
                        arrayListA0z3.add(objA10);
                    }
                } else if (i2 == 1) {
                    Object objA11 = AbstractC1601L6u.A10(this.A01, 0);
                    if (objA11 != null) {
                        arrayListA0z3.add(objA11);
                    }
                } else if (i2 == 2 && (r0 = this.A00) != null) {
                    arrayListA0z3.add(r0);
                }
                arrayListA0z2.add(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            arrayListA0z.add(new 2JV(r12, r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            i++;
        } while (i < 4);
        return new 2IP(r26, r27, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
