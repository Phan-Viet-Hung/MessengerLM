package X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MVy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4599MVy {
    public static final List A00;
    public static final List A01;

    static {
        List listAsList = Arrays.asList(MGV.A19, MGV.A1A, MGV.A1C, MGV.A18, MGV.A1B);
        A00 = listAsList;
        ArrayList arrayListA02 = 39B.A02(listAsList);
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            001.A1M(arrayListA02, (int) C5205Mjh.A00.G1M(it.next()).A00);
        }
        A01 = arrayListA02;
    }
}
