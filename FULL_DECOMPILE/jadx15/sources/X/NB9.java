package X;

import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NB9 implements Runnable {
    public static final String __redex_internal_original_name = "OwnerMuseMentionsMatcher$resolveMissingOwners$3$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ 5G1 A01;
    public final /* synthetic */ java.util.Map A02;

    public NB9(5G1 r1, java.util.Map map, int i) {
        this.A01 = r1;
        this.A00 = i;
        this.A02 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        5G1 r5 = this.A01;
        int i = this.A00;
        Set setEntrySet = this.A02.entrySet();
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(it);
            UserKey userKey = (UserKey) entryA1A.getKey();
            Object value = entryA1A.getValue();
            String str = userKey.id;
            if (str != null) {
                18l.A1P(str, value, arrayListA0z);
            }
        }
        5G1.A02(r5, 4NS.A0E(arrayListA0z), i);
    }
}
