package X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6396NDu implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        CGd cGd;
        CFY cfyA0I;
        String strA16;
        N6L n6lA00;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQD) && (cGd = ((NQD) abstractC4550MUbA00).A00) != null && (cfyA0I = cGd.A0I()) != null) {
            ImmutableList immutableListA09 = cfyA0I.A09("metadata", LK2.class);
            if (immutableListA09 == null) {
                strA16 = null;
                break;
            }
            Iterator it = immutableListA09.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strA16 = null;
                    break;
                }
                L76 l76 = (L76) it.next();
                if (4HX.A04(l76) == -1040975703) {
                    strA16 = 4HW.A16(l76.A00, "search_query");
                    break;
                }
            }
            1nX r2 = 39B.A05();
            C4391MNs c4391MNs = null;
            for (L76 l77 : cfyA0I.A0A("primitives", LK3.class)) {
                if (4HW.A01(l77) != 2097809604) {
                    if (4HW.A01(l77) == -97676369) {
                        n6lA00 = AbstractC4949MeJ.A00(new C1917LKs(l77.A00));
                    } else if (4HW.A01(l77) == -1015686283) {
                        n6lA00 = AbstractC4949MeJ.A01(new LL5(l77.A00));
                    }
                    r2.add(n6lA00);
                } else {
                    LLA lla = new LLA(l77.A00);
                    if (c4391MNs == null) {
                        N68 n68A00 = N68.A00(lla);
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        int size = r2.size() + 1;
                        c4391MNs = new C4391MNs();
                        c4391MNs.A01 = n68A00;
                        c4391MNs.A00 = size;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
            }
            1nX r3 = 39B.A07(r2);
            if (!r3.isEmpty()) {
                C6171N5b c6171N5b = new C6171N5b();
                c6171N5b.A03 = r3;
                c6171N5b.A02 = strA16;
                c6171N5b.A00 = c4391MNs;
                c6171N5b.A01 = "post_grid";
                return C5307Mm5.A03(c6171N5b);
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6171N5b) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6171N5b) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
