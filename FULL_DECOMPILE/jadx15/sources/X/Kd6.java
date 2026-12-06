package X;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd6 implements Comparator {
    public static final Kd6 A00 = new Kd6();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:14:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:17:0x003b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) throws 0Up {
        int iIntValue;
        int i;
        int i2;
        int iCompare;
        JuC juC = (JuC) obj;
        JuC juC2 = (JuC) obj2;
        boolean zA1S = 18m.A1S(juC, juC2);
        Integer numA00 = juC.A00();
        csz.A0a(numA00);
        int iIntValue2 = numA00.intValue();
        int i3 = 1;
        int i4 = 2;
        if (iIntValue2 != 2) {
            if (iIntValue2 != zA1S) {
                i3 = 3;
                if (iIntValue2 != 0) {
                    if (iIntValue2 != 3) {
                        throw 18k.A1A();
                    }
                }
            }
            Integer numA01 = juC2.A00();
            csz.A0a(numA01);
            iIntValue = numA01.intValue();
            i = 1;
            i2 = 2;
            if (iIntValue != 2) {
                if (iIntValue != zA1S) {
                    i = 3;
                    if (iIntValue != 0) {
                        if (iIntValue != 3) {
                            throw 18k.A1A();
                        }
                    }
                }
                iCompare = Integer.compare(i3, i);
                if (iCompare == 0) {
                    return Boolean.compare(juC2.A03, juC.A03);
                }
                return iCompare;
            }
            i2 = 0;
            i = i2;
            iCompare = Integer.compare(i3, i);
            if (iCompare == 0) {
                return Boolean.compare(juC2.A03, juC.A03);
            }
            return iCompare;
        }
        i4 = 0;
        i3 = i4;
        Integer numA02 = juC2.A00();
        csz.A0a(numA02);
        iIntValue = numA02.intValue();
        i = 1;
        i2 = 2;
        if (iIntValue != 2) {
            if (iIntValue != zA1S) {
                i = 3;
                if (iIntValue != 0) {
                    if (iIntValue != 3) {
                        throw 18k.A1A();
                    }
                }
            }
            iCompare = Integer.compare(i3, i);
            if (iCompare == 0) {
                return Boolean.compare(juC2.A03, juC.A03);
            }
            return iCompare;
        }
        i2 = 0;
        i = i2;
        iCompare = Integer.compare(i3, i);
        if (iCompare == 0) {
            return Boolean.compare(juC2.A03, juC.A03);
        }
        return iCompare;
    }
}
