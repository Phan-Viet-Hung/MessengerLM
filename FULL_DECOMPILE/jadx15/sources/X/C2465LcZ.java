package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LcZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2465LcZ extends DataClassSuper {
    public Integer A00 = null;
    public Integer A01 = null;
    public Integer A02 = null;

    public C2465LcZ() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2465LcZ) {
                C2465LcZ c2465LcZ = (C2465LcZ) obj;
                if (!csz.areEqual(this.A00, c2465LcZ.A00) || !csz.areEqual(this.A01, c2465LcZ.A01) || !csz.areEqual(this.A02, c2465LcZ.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((002.A04(this.A00) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A02);
    }
}
