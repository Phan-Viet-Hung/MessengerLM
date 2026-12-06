package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: renamed from: X.MRb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4476MRb {
    public static final void A00(C5782MvS c5782MvS, List list) throws JSONException {
        QJZ qjzA13;
        csz.A0n(list);
        if (c5782MvS != null) {
            if (list.isEmpty()) {
                qjzA13 = QJZ.A00;
            } else {
                qjzA13 = 001.A13();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    qjzA13.add(((Qks) it.next()).A05);
                }
            }
            if (c5782MvS.A08 != null && !QJb.A1f(qjzA13, c5782MvS.A08)) {
                c5782MvS.A08 = null;
            }
            java.util.Map map = c5782MvS.A04;
            Set setKeySet = map.keySet();
            ArrayList arrayListA0z = 001.A0z();
            Iterator it2 = setKeySet.iterator();
            while (it2.hasNext()) {
                7Bt.A1W(arrayListA0z, it2, qjzA13);
            }
            boolean z = false;
            for (Object obj : arrayListA0z) {
                map.remove(obj);
                c5782MvS.A05.remove(obj);
                z = true;
            }
            if (QJc.A1v(c5782MvS.A06, L8W.A03(qjzA13, 42))) {
                z = true;
            }
            long jA00 = 19I.A00(c5782MvS.A01);
            java.util.Map map2 = c5782MvS.A05;
            LinkedHashMap linkedHashMapA13 = 18k.A13();
            Iterator itA17 = 001.A17(map2);
            while (itA17.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                if (jA00 - 001.A04(entryA1A.getValue()) > 90000000) {
                    002.A0j(linkedHashMapA13, entryA1A);
                }
            }
            for (Object obj2 : linkedHashMapA13.keySet()) {
                map.remove(obj2);
                map2.remove(obj2);
                z = true;
            }
            if (map.size() > 50) {
                List listA00 = NCK.A00(map2.entrySet(), 4);
                Iterator it3 = QJb.A1S(listA00, AbstractC1600L6t.A0C(listA00, 50)).iterator();
                while (it3.hasNext()) {
                    java.util.Map.Entry entryA1A2 = 001.A1A(it3);
                    map.remove(entryA1A2.getKey());
                    map2.remove(entryA1A2.getKey());
                    z = true;
                }
            }
            if (z) {
                c5782MvS.A07.incrementAndGet();
                C5782MvS.A00(c5782MvS);
            }
        }
    }
}
