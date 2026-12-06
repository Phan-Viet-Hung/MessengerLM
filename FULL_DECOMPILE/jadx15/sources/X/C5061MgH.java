package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.MgH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5061MgH {
    public static final C5061MgH A00 = new C5061MgH();

    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    public final C4784Mbb A00(LLH llh) {
        Integer num;
        int iOrdinal;
        String strA0E = llh.A0E("header");
        ImmutableList immutableListA0A = llh.A0A("instructions", LLG.class);
        ArrayList arrayListA02 = 39B.A02(immutableListA0A);
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            LLF llf = new LLF(4HW.A1F(it));
            String strA0E2 = llf.A0E("title");
            ImmutableList immutableListA0A2 = llf.A0A("sources", LLE.class);
            ArrayList arrayListA03 = 39B.A02(immutableListA0A2);
            Iterator it2 = immutableListA0A2.iterator();
            while (it2.hasNext()) {
                LMQ.A02((L76) it2.next(), arrayListA03);
            }
            arrayListA02.add(new C4758MbA(strA0E2, arrayListA03));
        }
        EnumC4187MFf enumC4187MFf = (EnumC4187MFf) llh.A0D("status", EnumC4187MFf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (enumC4187MFf == null || (iOrdinal = enumC4187MFf.ordinal()) == 3) {
            num = 0Rv.A00;
        } else if (iOrdinal == 2) {
            num = 0Rv.A01;
        } else if (iOrdinal == 1) {
            num = 0Rv.A0C;
        } else if (iOrdinal == 4) {
            num = 0Rv.A0N;
        } else {
            num = 0Rv.A00;
        }
        return new C4784Mbb(num, strA0E, arrayListA02);
    }
}
