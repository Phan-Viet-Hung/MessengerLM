package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LcS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2460LcS extends DataClassSuper {
    public String A00 = null;
    public String A01 = null;

    public C2460LcS() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2460LcS) {
                C2460LcS c2460LcS = (C2460LcS) obj;
                if (!csz.areEqual(this.A00, c2460LcS.A00) || !csz.areEqual(this.A01, c2460LcS.A01) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18o.A03(this.A00) * 31) + 18o.A03(this.A01)) * 31;
    }
}
