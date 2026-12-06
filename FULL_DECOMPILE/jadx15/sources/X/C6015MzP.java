package X;

import com.facebook.odin.model.FeatureData;
import com.facebook.odin.model.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MzP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6015MzP implements Scd {
    public LinkedHashMap A00;
    public List A01;

    private final List A00() {
        double dDoubleValue;
        List<C4639MXn> list = this.A01;
        ArrayList arrayListA02 = 39B.A02(list);
        for (C4639MXn c4639MXn : list) {
            try {
                dDoubleValue = ((Number) c4639MXn.A01.invoke()).doubleValue();
            } catch (Exception e) {
                0sS.A0I("[MSGR_CASPER][SNAPSHOT]", 0SF.A0o("Getter ", c4639MXn.A00, 000.A00(53)), e);
                dDoubleValue = -1.0d;
            }
            0V3[] r0 = FeatureData.A0F;
            String str = c4639MXn.A00;
            Type type = Type.A03;
            if (Math.abs(dDoubleValue) > Double.MAX_VALUE) {
                dDoubleValue = -1.0d;
            }
            arrayListA02.add(new FeatureData(type, str, (String) null, dDoubleValue, 0.0f, 32756, 0L));
        }
        return arrayListA02;
    }

    public final void A01(long j) {
        List listA00 = A00();
        LinkedHashMap linkedHashMap = this.A00;
        synchronized (linkedHashMap) {
            linkedHashMap.put(Long.valueOf(j), listA00);
            while (linkedHashMap.size() > 4) {
                Set setKeySet = linkedHashMap.keySet();
                csz.A0a(setKeySet);
                linkedHashMap.remove(QJb.A0o(setKeySet));
            }
        }
    }

    public Object Bj6(long j) {
        List listA00;
        LinkedHashMap linkedHashMap = this.A00;
        synchronized (linkedHashMap) {
            listA00 = (List) linkedHashMap.get(7Br.A0w(j));
        }
        if (listA00 == null) {
            listA00 = A00();
        }
        C5803Mvn c5803Mvn = new C5803Mvn();
        c5803Mvn.A00 = listA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5803Mvn;
    }
}
