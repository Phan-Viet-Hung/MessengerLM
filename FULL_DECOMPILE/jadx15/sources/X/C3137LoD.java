package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3137LoD extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public MGY A03;
    public MGY A04;
    public MGV A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;
    public boolean A0A;

    public 1Jx render(2Gk r16) {
        2JS r9 = Fv3.A0r(r16, 0);
        1Rt r4 = 2H1.A0W(Fv3.A0T(), Fv5.A0m());
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new GW8(this, this.A06, this.A07, this.A00));
        Function1 function1 = this.A08;
        if (function1 != null) {
            arrayListA0z.add(new GW9(this, function1, this.A09, this.A01));
        }
        return new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r9, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
