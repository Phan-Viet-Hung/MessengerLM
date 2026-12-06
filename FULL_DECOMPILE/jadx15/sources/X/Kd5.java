package X;

import android.util.Pair;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd5 implements Comparator {
    public static final Kd5 A00 = new Kd5();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Pair pair = (Pair) obj;
        Pair pair2 = (Pair) obj2;
        if (pair.first == null) {
            return pair2.first == null ? 0 : -1;
        }
        Object obj3 = pair2.first;
        if (obj3 == null) {
            return 1;
        }
        float fFloatValue = ((Number) obj3).floatValue();
        Object obj4 = pair.first;
        csz.A0p(obj4);
        return Float.compare(fFloatValue, ((Number) obj4).floatValue());
    }
}
