package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2392LbF extends DataClassSuper {
    public long A00;
    public MC2 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2392LbF) {
                C2392LbF c2392LbF = (C2392LbF) obj;
                if (this.A00 != c2392LbF.A00 || this.A01 != c2392LbF.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 7Bt.A04(this.A00));
    }
}
