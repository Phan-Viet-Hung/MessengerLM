package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2406LbT extends DataClassSuper {
    public int A00;
    public 1i4 A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2406LbT) {
                C2406LbT c2406LbT = (C2406LbT) obj;
                if (this.A00 != c2406LbT.A00 || this.A02 != c2406LbT.A02 || this.A01 != c2406LbT.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 2n6.A03(this.A02, this.A00 * 31));
    }
}
