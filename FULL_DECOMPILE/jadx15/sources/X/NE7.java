package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NE7 implements NTJ {
    /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        boolean z;
        ImmutableList immutableListA09;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        ArrayList arrayList = null;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null && 4HX.A04(lm3) == 1576773166) {
            LLT llt = new LLT(lm3.A00);
            if (!llt.A0A("sources", LLR.class).isEmpty() || ((immutableListA09 = llt.A09("steps", LLS.class)) != null && !immutableListA09.isEmpty())) {
                String str = c5146Mhl.A02;
                String strA0E = llt.A0E("query_url");
                C5152Mhr c5152MhrA01 = AbstractC4948MeI.A01(L76.A00(llt, LLQ.class, "query_favicon"), null);
                ImmutableList immutableListA0A = llt.A0A("sources", LLR.class);
                ArrayList arrayListA02 = 39B.A02(immutableListA0A);
                Iterator it = immutableListA0A.iterator();
                while (it.hasNext()) {
                    LMQ.A02((L76) it.next(), arrayListA02);
                }
                MFY mfy = (MFY) llt.A0C("search_engine", MFY.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                String strName = mfy.ordinal() == 0 ? null : mfy.name();
                ImmutableList immutableListA010 = llt.A09("facepile_favicons", LLP.class);
                if (immutableListA010 != null) {
                    ArrayList arrayListA0z = 001.A0z();
                    Iterator it2 = immutableListA010.iterator();
                    while (it2.hasNext()) {
                        C5152Mhr c5152MhrA02 = AbstractC4948MeI.A01(new LMP(4HW.A1F(it2)), null);
                        if (c5152MhrA02 != null) {
                            arrayListA0z.add(c5152MhrA02);
                        }
                    }
                    arrayList = arrayListA0z;
                }
                C6178N5i c6178N5i = new C6178N5i();
                c6178N5i.A01 = str;
                c6178N5i.A00 = strA0E;
                c6178N5i.A05 = c5152MhrA01;
                c6178N5i.A04 = arrayListA02;
                c6178N5i.A02 = strName;
                c6178N5i.A03 = arrayList;
                if (c5152MhrA01 == null) {
                    z = arrayList != null;
                }
                c6178N5i.A06 = z;
                return C5307Mm5.A03(c6178N5i);
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6178N5i) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6178N5i) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
