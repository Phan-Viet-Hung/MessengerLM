package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MeP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4955MeP {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    public static final N5F A00(N63 n63) {
        Integer num;
        csz.A0n(n63);
        List<C4759MbB> list = n63.A01;
        Iterator it = list.iterator();
        String strA0b = "";
        while (it.hasNext()) {
            strA0b = 0SF.A0b(strA0b, ((C4759MbB) it.next()).A00);
        }
        String str = n63.A00;
        ArrayList arrayListA02 = 39B.A02(list);
        for (C4759MbB c4759MbB : list) {
            String str2 = c4759MbB.A00;
            switch (c4759MbB.A01) {
                case "METHOD":
                    num = 0Rv.A0Y;
                    break;
                case "NUMBER":
                    num = 0Rv.A0j;
                    break;
                case "KEYWORD":
                    num = 0Rv.A01;
                    break;
                case "STR":
                    num = 0Rv.A0C;
                    break;
                case "OPERATOR":
                    num = 0Rv.A0u;
                    break;
                case "COMMENT":
                    num = 0Rv.A0N;
                    break;
                default:
                    num = 0Rv.A00;
                    break;
            }
            C4760MbC c4760MbC = new C4760MbC();
            c4760MbC.A01 = str2;
            c4760MbC.A00 = num;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(c4760MbC);
        }
        N5F n5f = new N5F();
        n5f.A00 = strA0b;
        n5f.A01 = str;
        n5f.A02 = arrayListA02;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n5f;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[PHI: r10
      0x0070: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:27:0x006d, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    public static final N5G A01(N60 n60) throws 0S4 {
        int iIntValue;
        String strA0y;
        List list;
        N6B n6b;
        csz.A0n(n60);
        List list2 = n60.A00;
        Iterator it = list2.iterator();
        if (it.hasNext()) {
            Integer numA0i = 7Bs.A0i(((C4786Mbd) it.next()).A00);
            while (it.hasNext()) {
                Integer numA0i2 = 7Bs.A0i(((C4786Mbd) it.next()).A00);
                if (numA0i.compareTo(numA0i2) < 0) {
                    numA0i = numA0i2;
                }
            }
            iIntValue = numA0i.intValue();
        } else {
            iIntValue = 0;
        }
        ArrayList arrayListA0z = 001.A0z();
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            C4786Mbd c4786Mbd = (C4786Mbd) obj;
            for (int i3 = 0; i3 < iIntValue; i3++) {
                List list3 = c4786Mbd.A00;
                if (i3 < list3.size()) {
                    List list4 = c4786Mbd.A01;
                    if (list4 == null || (n6b = (N6B) QJb.A13(list4, i3)) == null) {
                        strA0y = 18k.A0y(list3, i3);
                        if (list4 == null) {
                            list = null;
                        }
                        arrayListA0z.add(new C6234N7m(strA0y, list, i, i3, c4786Mbd.A02));
                    } else {
                        strA0y = n6b.A00.A00;
                    }
                    N6B n6b2 = (N6B) QJb.A13(list4, i3);
                    if (n6b2 != null) {
                        list = n6b2.A00.A01;
                    } else {
                        list = null;
                    }
                    arrayListA0z.add(new C6234N7m(strA0y, list, i, i3, c4786Mbd.A02));
                } else {
                    arrayListA0z.add(new C6234N7m("", null, i, i3, c4786Mbd.A02));
                }
            }
            i = i2;
        }
        return new N5G(QJb.A1O(arrayListA0z), list2.size(), iIntValue);
    }
}
