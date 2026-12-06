package X;

import app.hushmessenger.extension.MaterialYouTheme;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mlt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5299Mlt {
    public static final int A00 = MaterialYouTheme.parseColor("#FFD0CD");
    public static final int A01 = MaterialYouTheme.parseColor("#FFFDCD");

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C2449LcG A00(U6T u6t) throws 0Up {
        C2449LcG c2449LcG;
        int i;
        int i2;
        int iA07 = 7Br.A07(u6t, 0);
        if (iA07 != 0) {
            if (iA07 == 1) {
                i = 2132040534;
                i2 = 2132040539;
            } else {
                if (iA07 != 2) {
                    throw 18k.A1A();
                }
                i = 2132040521;
                i2 = 2132040529;
            }
            c2449LcG = new C2449LcG();
            c2449LcG.A00 = i;
            c2449LcG.A01 = i2;
            c2449LcG.A02 = false;
        } else {
            c2449LcG = new C2449LcG();
            c2449LcG.A00 = 2132040521;
            c2449LcG.A01 = 2132040529;
            c2449LcG.A02 = true;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2449LcG;
    }

    public static final ArrayList A01(List list) {
        ArrayList arrayListA0z = 001.A0z();
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj : list) {
            if (((C2444LcB) obj).A0P) {
                arrayListA0z.add(obj);
            } else {
                arrayListA0z2.add(obj);
            }
        }
        return QJb.A1D(arrayListA0z2, arrayListA0z);
    }

    public static final List A02(65P r12, List list, Locale locale) {
        18m.A1A(r12, list, locale);
        SimpleDateFormat simpleDateFormatA14 = Fv6.A14("EEEEMMMd", locale);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        ArrayList arrayListA0z = 001.A0z();
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj : list) {
            if (((C2444LcB) obj).A00 > 0) {
                arrayListA0z2.add(obj);
            }
        }
        for (C2444LcB c2444LcB : NCK.A00(arrayListA0z2, 5)) {
            Date dateA0q = Dhi.A0q(c2444LcB.A00);
            String str = simpleDateFormat.format(dateA0q);
            Object objA00 = linkedHashMapA13.get(str);
            if (objA00 == null) {
                objA00 = 02y.A00(simpleDateFormatA14.format(dateA0q), 001.A0z());
                linkedHashMapA13.put(str, objA00);
            }
            ((List) ((02y) objA00).second).add(c2444LcB);
        }
        for (Object obj2 : list) {
            if (((C2444LcB) obj2).A00 <= 0) {
                arrayListA0z.add(obj2);
            }
        }
        Collection collectionA0z = 7Bs.A0z(linkedHashMapA13);
        ArrayList arrayListA02 = 39B.A02(collectionA0z);
        Iterator it = collectionA0z.iterator();
        while (it.hasNext()) {
            02y r0 = 18k.A1B(it);
            18l.A1P(r0.first, QJb.A1O((Iterable) r0.second), arrayListA02);
        }
        return arrayListA0z.isEmpty() ? arrayListA02 : QJb.A1E(02y.A00(2ZT.A0I(r12, 2132040544), QJb.A1O(arrayListA0z)), arrayListA02);
    }

    public static final boolean A03(C2444LcB c2444LcB, String str) {
        String str2;
        boolean zA1Q = 18m.A1Q(c2444LcB, str);
        String strA12 = 4HW.A12(str);
        if (strA12.length() == 0 || QJX.A1K(c2444LcB.A0K, strA12, zA1Q) || QJX.A1K(c2444LcB.A0C, strA12, zA1Q) || ((str2 = c2444LcB.A0G) != null && QJX.A1K(str2, strA12, zA1Q) == zA1Q)) {
            return zA1Q;
        }
        String str3 = c2444LcB.A08;
        if (str3 == null || QJX.A1K(str3, strA12, zA1Q) != zA1Q) {
            return false;
        }
        return zA1Q;
    }
}
