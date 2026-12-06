package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LkE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2890LkE extends 1NX {
    public 1Rt A00;
    public EnumC4102MBw A01;
    public String A02;
    public Function0 A03;

    public 1Jx render(2Gk r32) {
        csz.A0q(r32, 0);
        boolean zA1W = 001.A1W(this.A01, EnumC4102MBw.PENDING);
        1Rt r21 = 2H1.A02(this.A00);
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A02;
        Integer num = 0Rv.A00;
        Integer num2 = 0Rv.A0N;
        MGT mgt = MGT.A0L;
        MGY mgy = MGY.A3N;
        MGY mgy2 = MGY.A2d;
        Function0 function0 = this.A03;
        Integer numA0w = AbstractC1600L6t.A0w();
        arrayListA0z.add(new C3485Ltp(null, null, null, mgy, mgy2, null, mgt, null, str, num, num2, num, numA0w, numA0w, function0, zA1W, true));
        return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
