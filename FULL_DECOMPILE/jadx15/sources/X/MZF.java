package X;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZF {
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    public final synchronized void A00(Context context, C4790Mbh c4790Mbh) {
        boolean z;
        boolean z2;
        Function0 function0;
        Function0 function1;
        csz.A0n(context);
        MZH mzh = AbstractC4025M8w.A01;
        C4023M8u c4023M8u = new C4023M8u(context, c4790Mbh.A00);
        c4023M8u.A01 = c4790Mbh;
        c4023M8u.A00 = MEJ.Default;
        C4791Mbi c4791Mbi = c4790Mbh.A01;
        if (c4791Mbi.A00 instanceof N5H) {
            C6403NEb c6403NEb = c4791Mbi.A01;
            z = (c6403NEb == null || (function1 = c6403NEb.A0Y) == null) ? AbstractC1603L6w.A1Y() : 18m.A1b(function1);
        }
        c4023M8u.A04 = z;
        boolean z3 = !AbstractC1603L6w.A1Y();
        C4812Mc4 c4812Mc4 = new C4812Mc4();
        c4812Mc4.A03 = true;
        c4812Mc4.A01 = 1;
        c4812Mc4.A04 = true;
        c4812Mc4.A00 = 1;
        c4812Mc4.A02 = z3;
        c4812Mc4.A05 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4023M8u.A02 = c4812Mc4;
        C5124MhO c5124MhO = C5124MhO.A03;
        if (z) {
            C6403NEb c6403NEb2 = c4791Mbi.A01;
            z2 = (c6403NEb2 == null || (function0 = c6403NEb2.A0X) == null) ? AbstractC1603L6w.A1Y() : 18m.A1b(function0);
        }
        String str = c5124MhO.A00;
        boolean z4 = c5124MhO.A02;
        C5124MhO c5124MhO2 = new C5124MhO();
        c5124MhO2.A00 = str;
        c5124MhO2.A02 = z4;
        c5124MhO2.A01 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4023M8u.A03 = c5124MhO2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        mzh.A00(c4023M8u);
    }
}
