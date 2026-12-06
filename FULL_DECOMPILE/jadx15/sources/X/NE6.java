package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NE6 implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        ArrayList arrayListA0z;
        ImmutableList immutableListA09;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        ArrayList arrayListA02 = null;
        if (!(abstractC4550MUb instanceof NQE) || (lm3 = ((NQE) abstractC4550MUb).A00) == null || 4HX.A04(lm3) != 55625226) {
            return null;
        }
        LLO llo = new LLO(lm3.A00);
        C4740Mas c4740Mas = c5146Mhl.A05;
        InterfaceC6704NRy interfaceC6704NRy = c4740Mas != null ? c4740Mas.A00 : null;
        if (!(interfaceC6704NRy instanceof NEU)) {
            interfaceC6704NRy = null;
        }
        if (llo.A0A("sources", LLM.class).isEmpty() && (((immutableListA09 = llo.A09("steps", LLN.class)) == null || immutableListA09.isEmpty()) && interfaceC6704NRy == null)) {
            return null;
        }
        String str = c5146Mhl.A02;
        String strA0E = llo.A0E("query_url");
        C5152Mhr c5152MhrA01 = AbstractC4948MeI.A01(L76.A00(llo, LLL.class, "query_favicon"), null);
        ImmutableList immutableListA0A = llo.A0A("sources", LLM.class);
        ArrayList arrayListA03 = 39B.A02(immutableListA0A);
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            LMQ.A02((L76) it.next(), arrayListA03);
        }
        MFY mfy = (MFY) llo.A0C("search_engine", MFY.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        String strName = mfy.ordinal() == 0 ? null : mfy.name();
        ImmutableList immutableListA010 = llo.A09("facepile_favicons", LLK.class);
        if (immutableListA010 != null) {
            arrayListA0z = 001.A0z();
            Iterator it2 = immutableListA010.iterator();
            while (it2.hasNext()) {
                C5152Mhr c5152MhrA02 = AbstractC4948MeI.A01(new LMP(4HW.A1F(it2)), null);
                if (c5152MhrA02 != null) {
                    arrayListA0z.add(c5152MhrA02);
                }
            }
        } else {
            arrayListA0z = null;
        }
        ImmutableList immutableListA011 = llo.A09("steps", LLN.class);
        if (immutableListA011 != null) {
            arrayListA02 = 39B.A02(immutableListA011);
            Iterator it3 = immutableListA011.iterator();
            while (it3.hasNext()) {
                arrayListA02.add(C5061MgH.A00.A00(new LLH(((L76) it3.next()).A00)));
            }
        }
        return C5307Mm5.A02(new N69(str, strA0E, strName, arrayListA03, arrayListA0z, arrayListA02, c4740Mas, c5152MhrA01));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N69) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N69) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
