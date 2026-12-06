package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LgH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2645LgH extends 1NX {
    public LD6 A00;

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    public 1Jx render(2Gk r32) {
        Fuk fuk;
        csz.A0q(r32, 0);
        boolean zA0P = AbstractC5346Mmq.A0P(r32, MGU.A0S);
        LD6 ld6 = this.A00;
        if (ld6 == null || (fuk = ld6.A03) == null) {
            new C4737Map().A00 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            r32.A08(356302039);
            try {
                C4737Map c4737Map = (C4737Map) 4a9.A01(r32, fuk);
                r32.A07();
                if (c4737Map == null) {
                    new C4737Map().A00 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } catch (Throwable th) {
                r32.A07();
                throw th;
            }
        }
        2JR r26 = 2JR.A03;
        2JS r25 = 2JS.A04;
        1Rt r20 = 2H1.A0j(Fv3.A0T(), Fv5.A0m(), 1S9.A06(2J6.A0K()));
        ArrayList arrayListA0z = 001.A0z();
        Integer num = zA0P ? 0Rv.A00 : 0Rv.A01;
        C6562NMk c6562NMkA04 = C6562NMk.A04(this, 13);
        String strA0I = 2ZT.A0I(r32, 2132029703);
        Integer num2 = 0Rv.A00;
        arrayListA0z.add(new C3485Ltp(null, null, 7HS.A1s, MGY.A0x, MGY.A0y, null, null, null, strA0I, num2, num2, num, null, null, c6562NMkA04, true, false));
        return new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r25, r26, (5tT) null, (String) null, arrayListA0z, false);
    }
}
