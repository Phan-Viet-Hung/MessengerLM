package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDT implements NTJ {
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        String strA0E;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -909347722) {
            return null;
        }
        LJE lje = new LJE(lm3.A00);
        ImmutableList immutableListA0A = lje.A0A("buttons", LJD.class);
        ArrayList arrayListA02 = 39B.A02(immutableListA0A);
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            LJC ljc = new LJC(4HW.A1F(it));
            L76 l76A05 = ljc.A05(LJB.class, "deeplink");
            C1887LJo c1887LJo = l76A05 != null ? new C1887LJo(l76A05.A00) : null;
            String strA0F = ljc.A0F(18j.A00(153));
            String strA0F2 = ljc.A0F("label");
            String strA0E2 = ljc.A0E("client_action_id");
            if (c1887LJo == null) {
                strA0E = null;
            } else {
                strA0E = c1887LJo.A0E("android_deeplink_url");
                if (strA0E == null || QJX.A19(strA0E)) {
                    strA0E = c1887LJo.A0F("deeplink_url");
                    if (QJX.A19(strA0E)) {
                        strA0E = null;
                    }
                }
            }
            MP1 mp1 = new MP1();
            mp1.A00 = strA0F;
            mp1.A03 = strA0F2;
            mp1.A01 = strA0E2;
            mp1.A02 = strA0E;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(mp1);
        }
        if (arrayListA02.isEmpty()) {
            return null;
        }
        String strA0F3 = lje.A0F("group_id");
        String strA0E3 = lje.A0E("recommended_action_id");
        N5Y n5y = new N5Y();
        n5y.A00 = strA0F3;
        n5y.A02 = arrayListA02;
        n5y.A01 = strA0E3;
        n5y.A03 = QJa.A00;
        return C5307Mm5.A03(n5y);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return interfaceC6732NTa instanceof N5Y ? 0 : null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N5Y) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
