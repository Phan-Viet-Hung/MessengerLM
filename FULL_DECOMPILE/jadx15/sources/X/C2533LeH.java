package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.LeH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2533LeH extends DataClassSuper implements NQV {
    public ThreadKey A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2533LeH) {
                C2533LeH c2533LeH = (C2533LeH) obj;
                if (!csz.areEqual(this.A00, c2533LeH.A00) || this.A01 != c2533LeH.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A07(this.A00));
    }
}
