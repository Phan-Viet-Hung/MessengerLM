package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.NDl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6387NDl implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        CGd cGd;
        String strA12;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        String str = null;
        if ((abstractC4550MUbA00 instanceof NQD) && (cGd = ((NQD) abstractC4550MUbA00).A00) != null && 4HX.A04(cGd) == 1027657437) {
            ImmutableList immutableListA01 = L76.A01(CFZ.class, "primitives", cGd.A00);
            if (immutableListA01 == null) {
                immutableListA01 = ImmutableList.of();
            }
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = immutableListA01.iterator();
            while (it.hasNext()) {
                AbstractC4550MUb.A00(arrayListA0z, it, c5146Mhl);
            }
            if (!arrayListA0z.isEmpty()) {
                String str2 = c5146Mhl.A01;
                if (str2 != null && (strA12 = 4HW.A12(str2)) != null && strA12.length() > 0) {
                    str = strA12;
                }
                return C5307Mm5.A02(new C6193N5x(arrayListA0z, str));
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        Integer num;
        int iIntValue;
        csz.A0n(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof C6193N5x)) {
            return null;
        }
        Iterator it = ((C6193N5x) interfaceC6732NTa).A01.iterator();
        if (it.hasNext()) {
            C5307Mm5 c5307Mm5 = (C5307Mm5) it.next();
            C5086Mgk c5086Mgk = C5086Mgk.A00;
            Integer numValueOf = Integer.valueOf(c5086Mgk.A00(c5307Mm5.A00));
            loop0: while (true) {
                num = numValueOf;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    numValueOf = Integer.valueOf(c5086Mgk.A00(C5307Mm5.A00(it)));
                } while (num.compareTo(numValueOf) >= 0);
            }
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue);
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6193N5x) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
