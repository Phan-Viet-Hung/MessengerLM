package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LqN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3271LqN extends 1NX {
    public final Function0 A00;
    public final 1Jx A01;
    public final C4681MZi A02;

    public C3271LqN(1Jx r1, C4681MZi c4681MZi, Function0 function0) {
        csz.A0f(r1);
        this.A00 = function0;
        this.A02 = c4681MZi;
        this.A01 = r1;
    }

    public 1Jx render(2Gk r19) {
        csz.A0q(r19, 0);
        r19.A09(1460264901, 0);
        try {
            Function0 function0A11 = Fv3.A11(r19, C1629L7w.A03(this, 34));
            r19.A09(1460264902, 0);
            C4681MZi c4681MZi = this.A02;
            Function0 function0 = this.A00;
            C5306Mm3 c5306Mm3A02 = AbstractC5183MiS.A02(r19, c4681MZi, 200L, function0A11, 001.A1T(function0));
            r19.A07();
            r19.A09(1460264903, 0);
            Function1 function1A02 = C6614NOl.A02(r19, function0A11, 8);
            r19.A09(1460264904, 0);
            Function1 function1A03 = C6614NOl.A02(r19, c5306Mm3A02, 9);
            1Rt r8 = Fv3.A0T();
            if (function0 != null) {
                r8 = 20Y.A0T(r8, function1A02);
            }
            if (c5306Mm3A02 != null) {
                r8 = 20Y.A0W(r8, function1A03);
            }
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A01;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r19.A07();
            throw th;
        }
    }
}
