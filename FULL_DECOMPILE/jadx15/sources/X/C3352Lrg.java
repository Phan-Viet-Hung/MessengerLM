package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lrg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3352Lrg extends 1NX {
    public final Function0 A00;
    public final 1Rt A01;
    public final String A02;
    public final Function0 A03;
    public final boolean A04;

    public C3352Lrg(1Rt r1, String str, Function0 function0, Function0 function1, boolean z) {
        this.A02 = str;
        this.A03 = function0;
        this.A01 = r1;
        this.A04 = z;
        this.A00 = function1;
    }

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        r34.A09(1880841431, 0);
        try {
            2Vw.A00(r34, C6558NMg.A02(this, 86), new Object[]{Unit.INSTANCE});
            r34.A07();
            2JS r27 = 2JS.A04;
            2JR r28 = 2JR.A07;
            1Rt r22 = 2H1.A02(this.A01);
            ArrayList arrayListA0z = 001.A0z();
            String str = this.A02;
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A00;
            MGT mgt = MGT.A0j;
            Function0 function0 = this.A03;
            boolean z = this.A04;
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z.add(new C3485Ltp(null, null, null, null, null, null, mgt, null, str, num, num2, num2, numA0w, numA0w, function0, z, false));
            return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
