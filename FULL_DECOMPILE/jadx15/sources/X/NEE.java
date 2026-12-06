package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEE implements NTJ {
    /* JADX WARN: Code duplicated, block: B:26:0x0086 A[EDGE_INSN: B:26:0x0086->B:16:0x0053 BREAK  A[LOOP:5: B:21:0x0069->B:25:0x007e]] */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        CGd cGd;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQD) && (cGd = ((NQD) abstractC4550MUbA00).A00) != null && 4HW.A01(cGd) == -883492624) {
            ImmutableList immutableListA0A = new LM7(cGd.A00).A0A("primitives", LM6.class);
            boolean z = true;
            if (immutableListA0A.size() <= 1) {
                z = false;
                break;
            }
            L76 l76 = (L76) QJb.A0x(immutableListA0A);
            if (4HW.A01(l76) != -1467746608) {
                z = false;
                break;
            }
            new LKT(l76.A00);
            List<L76> listA1R = QJb.A1R(immutableListA0A, 1);
            if (!(listA1R instanceof Collection) || !listA1R.isEmpty()) {
                for (L76 l77 : listA1R) {
                    if (4HW.A01(l77) != 863148057) {
                        z = false;
                        break;
                    }
                    new C1883LJk(l77.A00);
                }
            }
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = immutableListA0A.iterator();
            while (it.hasNext()) {
                AbstractC4550MUb.A00(arrayListA0z, it, c5146Mhl);
            }
            if (!arrayListA0z.isEmpty()) {
                if (z) {
                    if ((arrayListA0z instanceof Collection) && arrayListA0z.isEmpty()) {
                        return null;
                    }
                    Iterator it2 = arrayListA0z.iterator();
                    while (it2.hasNext()) {
                        if (C5307Mm5.A00(it2) instanceof N6J) {
                        }
                    }
                }
                ArrayList arrayListA0z2 = 001.A0z();
                ArrayList arrayListA0z3 = 001.A0z();
                for (Object obj : arrayListA0z) {
                    if (((C5307Mm5) obj).A00 instanceof N5Q) {
                        arrayListA0z2.add(obj);
                    } else {
                        arrayListA0z3.add(obj);
                    }
                }
                if (!arrayListA0z2.isEmpty()) {
                    ArrayList arrayListA02 = 39B.A02(arrayListA0z2);
                    Iterator it3 = arrayListA0z2.iterator();
                    while (it3.hasNext()) {
                        arrayListA02.add(C5307Mm5.A00(it3));
                    }
                    ArrayList arrayListA0z4 = 001.A0z();
                    Iterator it4 = arrayListA02.iterator();
                    while (it4.hasNext()) {
                        QJc.A1p(((N5Q) it4.next()).A00, arrayListA0z4);
                    }
                    N5Q n5q = new N5Q();
                    n5q.A00 = arrayListA0z4;
                    if (!(arrayListA0z4 instanceof Collection) || !arrayListA0z4.isEmpty()) {
                        Iterator it5 = arrayListA0z4.iterator();
                        if (it5.hasNext()) {
                            it5.next();
                            throw 001.A0U("getPhotoUrl");
                        }
                    }
                    n5q.A01 = QJa.A00;
                    arrayListA0z = QJb.A1E(C5307Mm5.A03(n5q), arrayListA0z3);
                }
                return C5307Mm5.A02(new C6191N5v(arrayListA0z));
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof C6191N5v)) {
            return null;
        }
        Iterator it = ((C6191N5v) interfaceC6732NTa).A00.iterator();
        int iA00 = 0;
        while (it.hasNext()) {
            iA00 += C5086Mgk.A00.A00(((C5307Mm5) it.next()).A00);
        }
        return Integer.valueOf(iA00);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) throws 0Up {
        boolean z;
        MJN mjnA00;
        csz.A0q(c4797Mbo, 0);
        InterfaceC6732NTa interfaceC6732NTa = c4797Mbo.A01.A00;
        if (!(interfaceC6732NTa instanceof C6191N5v)) {
            return null;
        }
        List<C5307Mm5> list = ((C6191N5v) interfaceC6732NTa).A00;
        int i = c4797Mbo.A00;
        boolean z2 = c4797Mbo.A03;
        ArrayList arrayListA0z = 001.A0z();
        int i2 = 0;
        for (C5307Mm5 c5307Mm5 : list) {
            int iA00 = C5086Mgk.A00.A00(c5307Mm5.A00);
            int i3 = i - i2;
            if (iA00 > i3) {
                if (!z2) {
                    z = arrayListA0z.isEmpty() ? false : true;
                }
                C4797Mbo c4797Mbo2 = new C4797Mbo();
                c4797Mbo2.A01 = c5307Mm5;
                c4797Mbo2.A00 = i3;
                c4797Mbo2.A03 = z;
                c4797Mbo2.A02 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Iterator itA14 = AbstractC1601L6u.A14(238);
                do {
                    if (!itA14.hasNext()) {
                        mjnA00 = C4797Mbo.A00(c4797Mbo2);
                        break;
                    }
                    mjnA00 = ((NTJ) itA14.next()).G14(c4797Mbo2);
                } while (mjnA00 == null);
                if (mjnA00 instanceof NQA) {
                    c5307Mm5 = ((NQA) mjnA00).A00;
                } else if (!(mjnA00 instanceof NQB)) {
                    if (mjnA00 instanceof NQC) {
                        break;
                    }
                    throw 18k.A1A();
                }
                arrayListA0z.add(c5307Mm5);
                break;
            }
            arrayListA0z.add(c5307Mm5);
            i2 += iA00;
        }
        if (arrayListA0z.isEmpty()) {
            return NQC.A00;
        }
        C5307Mm5 c5307Mm5A02 = C5307Mm5.A02(new C6191N5v(arrayListA0z));
        NQA nqa = new NQA();
        nqa.A00 = c5307Mm5A02;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nqa;
    }
}
