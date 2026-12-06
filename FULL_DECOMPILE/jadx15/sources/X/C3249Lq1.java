package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3249Lq1 extends 1NX {
    public Function1 A00;
    public Function1 A01;

    public C3249Lq1() {
        C6607NOe c6607NOeA02 = C6607NOe.A02(57);
        C6607NOe c6607NOeA03 = C6607NOe.A02(58);
        this.A01 = c6607NOeA02;
        this.A00 = c6607NOeA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r52) {
        1Rt r41 = 2H1.A02(2H1.A0U(Fv3.A0S(r52, 0), Fv5.A0m()));
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r52, 2132035649);
        String strA0I2 = 2ZT.A0I(r52, 2132035650);
        Integer num = 0Rv.A01;
        Integer num2 = 0Rv.A00;
        1Rt r7 = AbstractC5321MmQ.A02(Fv5.A0p());
        C6516NKq c6516NKq = new C6516NKq(strA0I, this, 23);
        Integer numA0w = AbstractC1600L6t.A0w();
        arrayListA0z.add(new C3485Ltp(r7, null, null, null, null, null, null, null, strA0I, num, num2, num2, numA0w, numA0w, c6516NKq, true, false));
        Integer num3 = 0Rv.A0C;
        MGY mgy = MGY.A2O;
        MGY mgy2 = MGY.A0X;
        long jA09 = 2J6.A09();
        arrayListA0z.add(new C3485Ltp(AbstractC5321MmQ.A05(null, 1S9.A06(jA09), 1S9.A06(jA09)), null, null, mgy, mgy2, null, null, null, strA0I2, num, num3, num2, numA0w, numA0w, new C6516NKq(strA0I2, this, 24), true, false));
        return new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
