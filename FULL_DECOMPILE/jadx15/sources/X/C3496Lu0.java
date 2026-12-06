package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3496Lu0 extends 1NX {
    public static final C3432Lsy A03(float f, int i) {
        return new C3432Lsy(AbstractC5321MmQ.A02(Fv7.A0x(i > 0 ? 10 : 0)), 1S9.A06(2J6.A0E()), null, 1S9.A06(2J6.A0F()), null, Float.valueOf(f), null, 0Rv.A00, i);
    }

    public 1Jx render(2Gk r14) {
        1Rt r3 = 2QL.A0Q(Fv3.A0S(r14, 0), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        int i = 0;
        do {
            arrayListA0z.add(A03(100.0f, i));
            i++;
        } while (i < 4);
        arrayListA0z.add(A03(50.0f, 4));
        return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
