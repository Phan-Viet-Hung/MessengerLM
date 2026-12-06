package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mlr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5297Mlr {
    public static final C5297Mlr A00 = new C5297Mlr();

    public static final LM3 A00(CFi cFi) {
        CGa cGaA0J = cFi.A06(CGd.class, "view_model").A0J();
        if (cGaA0J != null) {
            LM3 lm3 = new LM3(cGaA0J.A0H().A00);
            if (4HW.A01(lm3) == -1764220598 || 4HW.A01(lm3) == -1346647610) {
                return lm3;
            }
        }
        return null;
    }

    public static final List A01(LM5 lm5) {
        csz.A0n(lm5);
        ImmutableList immutableListA0A = lm5.A0A("sections", CFh.class);
        ArrayList arrayListA02 = 39B.A02(immutableListA0A);
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            arrayListA02.add(new CFi(4HW.A1F(it)));
        }
        QJa qJaA09 = lm5.A09("footer_sections", LM4.class);
        if (qJaA09 == null) {
            qJaA09 = QJa.A00;
        }
        ArrayList arrayListA03 = 39B.A02(qJaA09);
        Iterator it2 = qJaA09.iterator();
        while (it2.hasNext()) {
            arrayListA03.add(new CFi(4HW.A1F(it2)));
        }
        ArrayList<CFi> arrayListA1D = QJb.A1D(arrayListA03, arrayListA02);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it3 = arrayListA1D.iterator();
        while (it3.hasNext()) {
            LM3 lm3A00 = A00((CFi) it3.next());
            if (lm3A00 != null) {
                NQE nqe = new NQE();
                nqe.A00 = lm3A00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                InterfaceC6732NTa interfaceC6732NTaA02 = A02(lm5, nqe);
                if ((interfaceC6732NTaA02 instanceof N67) && interfaceC6732NTaA02 != null) {
                    arrayListA0z.add(interfaceC6732NTaA02);
                }
            }
        }
        if (!arrayListA0z.isEmpty() && (!(arrayListA1D instanceof Collection) || !arrayListA1D.isEmpty())) {
            for (CFi cFi : arrayListA1D) {
                if (A00(cFi) == null) {
                    CGd cGdA06 = cFi.A06(CGd.class, "view_model");
                    NQD nqd = new NQD();
                    nqd.A00 = cGdA06;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (A02(lm5, nqd) != null) {
                        return arrayListA0z;
                    }
                }
            }
        }
        return QJa.A00;
    }

    public static final InterfaceC6732NTa A02(LM5 lm5, AbstractC4550MUb abstractC4550MUb) {
        C5307Mm5 c5307Mm5A01 = C5086Mgk.A00.A01(new C5146Mhl(lm5.A0F("response_id"), null, null, abstractC4550MUb, null, 0L, false));
        if (c5307Mm5A01 != null) {
            return c5307Mm5A01.A00;
        }
        return null;
    }
}
