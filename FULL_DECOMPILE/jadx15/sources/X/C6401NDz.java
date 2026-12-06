package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6401NDz implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        String strA00;
        String strA0E;
        ArrayList arrayListA0z;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null && 4HX.A04(lm3) == -1758654766) {
            LKZ lkz = new LKZ(lm3.A00);
            if (!"META_AI_THINK_HARD".equals(lkz.A0E("meter_usage_type")) && ((strA0E = lkz.A0E((strA00 = 18j.A00(309)))) == null || !QJX.A1K(strA0E, "THINK_HARD", false))) {
                ImmutableList immutableListA09 = lkz.A09("buttons", LKY.class);
                if (immutableListA09 != null) {
                    ArrayList arrayListA02 = 39B.A02(immutableListA09);
                    Iterator it = immutableListA09.iterator();
                    while (it.hasNext()) {
                        LKX lkx = new LKX(4HW.A1F(it));
                        String strA0F = lkx.A0F("label");
                        String strA0F2 = lkx.A0F("action");
                        String strA0E2 = lkx.A0E("deeplink");
                        MOU mou = new MOU();
                        mou.A02 = strA0F;
                        mou.A00 = strA0F2;
                        mou.A01 = strA0E2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(mou);
                    }
                    arrayListA0z = 001.A0z();
                    for (Object obj : arrayListA02) {
                        MOU mou2 = (MOU) obj;
                        if (!QJX.A19(mou2.A02) && MGO.A00(mou2.A00) != MGO.CONTINUE) {
                            arrayListA0z.add(obj);
                        }
                    }
                } else {
                    arrayListA0z = QJa.A00;
                }
                String strA0E3 = lkz.A0E("title");
                if (strA0E3 == null || strA0E3.length() <= 0) {
                    strA0E3 = null;
                }
                return C5307Mm5.A02(new N66(strA0E3, lkz.A0E("body"), lkz.A0E(strA00), lkz.A0E("meter_usage_type"), arrayListA0z));
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N66) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N66) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
