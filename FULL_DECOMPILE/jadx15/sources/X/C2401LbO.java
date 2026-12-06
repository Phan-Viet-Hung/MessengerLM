package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2401LbO extends DataClassSuper {
    public int A00;
    public int A01;
    public Vec A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2401LbO) {
                C2401LbO c2401LbO = (C2401LbO) obj;
                if (this.A01 != c2401LbO.A01 || this.A00 != c2401LbO.A00 || !csz.areEqual(this.A02, c2401LbO.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, ((this.A01 * 31) + this.A00) * 31);
    }
}
