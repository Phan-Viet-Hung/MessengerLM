package X;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRH {
    public static final 7HZ A00(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString("entry_point")) != null) {
            for (Enum r1 : 7HZ.values()) {
                if (AbstractC1601L6u.A1a(r1, string)) {
                    return r1;
                }
            }
        }
        return 7HZ.A11;
    }
}
