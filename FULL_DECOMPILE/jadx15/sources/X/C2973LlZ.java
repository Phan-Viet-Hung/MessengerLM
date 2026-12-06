package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LlZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2973LlZ extends 1NX {
    public Hq8 A00;
    public C6403NEb A01;
    public N65 A02;
    public Function0 A03;
    public Yoq A04;

    /* JADX WARN: Code duplicated, block: B:23:0x00e3  */
    public 1Jx render(2Gk r32) {
        boolean z;
        csz.A0q(r32, 0);
        r32.A09(1587231273, 0);
        try {
            boolean zA1b = AbstractC1603L6w.A1b(r32, this.A04);
            N65 n65 = this.A02;
            Integer num = n65.A00;
            if (num != null && num.intValue() == 1) {
                String str = n65.A01;
                return new C3489Ltt(null, null, Fv7.A0a(C6612NOj.A00(20Y.A0e(C6612NOj.A01(2H1.A0S(1Rt.A02, Fv5.A0t()), this, 115), zA1b), this, 116), str), 1QN.A07, null, 1RT.A03, zA1b ? MGY.A1W : MGY.A1X, MGV.A09, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false);
            }
            20X r2 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            MGY mgy = MGY.A1Y;
            C6403NEb c6403NEb = this.A01;
            7HS r16 = null;
            arrayListA0z.add(new 2m8(2H1.A0N(2H1.A02(AbstractC5346Mmq.A0J(r32, r2, MGW.A0r)), AbstractC5346Mmq.A0K(r32, MGX.A12)), AbstractC5346Mmq.A06(r32, mgy, c6403NEb.A0S)));
            String str2 = this.A02.A01;
            Integer num2 = 0Rv.A00;
            MGY mgy2 = MGY.A1U;
            MGY mgy3 = MGY.A1W;
            MGV mgv = MGV.A0W;
            1Rt r14 = AbstractC5321MmQ.A05(AbstractC5346Mmq.A0K(r32, MGX.A1B), 1S9.A06(AbstractC5346Mmq.A09(r32, MGX.A11)), 1S9.A06(AbstractC5346Mmq.A09(r32, MGX.A10)));
            Integer num3 = this.A02.A00;
            if (num3 != null && num3.intValue() == 2) {
                r16 = 7HS.A1X;
            }
            if (num != 0Rv.A0C) {
                z = c6403NEb.A0z;
            }
            C6563NMl c6563NMlA03 = C6563NMl.A03(this, 155);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z.add(new C3485Ltp(r14, null, r16, mgy2, mgy3, null, null, mgv, str2, num2, num2, num2, numA0w, numA0w, c6563NMlA03, zA1b, z));
            return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
