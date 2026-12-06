package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Lav, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2372Lav extends DataClassSuper {
    public ThreadKey A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2372Lav) {
                C2372Lav c2372Lav = (C2372Lav) obj;
                if (!csz.areEqual(this.A01, c2372Lav.A01) || !csz.areEqual(this.A00, c2372Lav.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A0A(this.A01));
    }
}
