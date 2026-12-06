package X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mdx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4927Mdx {
    public static final C2375Lay A00(float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        ArrayList arrayListA02;
        int i12;
        int i13 = i;
        Float fA01 = A01(f, i2, i3, i11);
        if (i <= 0 || fA01 == null) {
            arrayListA02 = QJa.A00;
            i12 = 0;
        } else {
            float fFloatValue = fA01.floatValue();
            int i14 = (int) (i4 * fFloatValue);
            int i15 = (int) (i5 * fFloatValue);
            int i16 = (int) (i7 * fFloatValue);
            C2468Lcc c2468Lcc = new C2468Lcc(i14, -i14, 0.0f);
            int i17 = -i14;
            float f2 = i17;
            List listAsList = Arrays.asList(c2468Lcc, new C2468Lcc(i14, f2 * 1.5f, i14 + i16), new C2468Lcc(i14, f2 * 0.1f, i14 - i16), new C2468Lcc(i15, (i17 - i15) - ((int) (i8 * fFloatValue)), i15 * 0.4f), new C2468Lcc((int) (i6 * fFloatValue), (int) (i9 * fFloatValue), (int) (i10 * fFloatValue)));
            if (i13 > 5) {
                i13 = 5;
            }
            List<C2468Lcc> listA1S = QJb.A1S(listAsList, i13);
            Iterator it = listA1S.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            float fMin = ((C2468Lcc) it.next()).A00;
            while (it.hasNext()) {
                fMin = Math.min(fMin, ((C2468Lcc) it.next()).A00);
            }
            Iterator it2 = listA1S.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            C2468Lcc c2468Lcc2 = (C2468Lcc) it2.next();
            float fMax = c2468Lcc2.A00 + c2468Lcc2.A02;
            while (it2.hasNext()) {
                C2468Lcc c2468Lcc3 = (C2468Lcc) it2.next();
                fMax = Math.max(fMax, c2468Lcc3.A00 + c2468Lcc3.A02);
            }
            float f3 = (i2 / 2.0f) - ((fMin + fMax) / 2.0f);
            arrayListA02 = 39B.A02(listA1S);
            for (C2468Lcc c2468Lcc4 : listA1S) {
                arrayListA02.add(new C2468Lcc(c2468Lcc4.A02, c2468Lcc4.A00 + f3, c2468Lcc4.A01));
            }
            i12 = (int) (i11 * fFloatValue);
        }
        C2375Lay c2375Lay = new C2375Lay();
        c2375Lay.A01 = arrayListA02;
        c2375Lay.A00 = i12;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2375Lay;
    }

    public static final Float A01(float f, int i, int i2, int i3) {
        if (i <= 0 || f <= 0.0f) {
            return null;
        }
        float f2 = Float.MAX_VALUE;
        if (Math.abs(f) > Float.MAX_VALUE) {
            return null;
        }
        float f3 = (i / f) / 393.0f;
        if (i2 >= 0 && i3 > 0) {
            f2 = i2 / i3;
        }
        float fMin = Math.min(f3, Math.min(f2, 1.0f));
        if (fMin < 0.0f) {
            fMin = 0.0f;
        }
        return Float.valueOf(fMin);
    }
}
