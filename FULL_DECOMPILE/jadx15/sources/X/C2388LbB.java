package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2388LbB extends DataClassSuper {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2388LbB) {
                C2388LbB c2388LbB = (C2388LbB) obj;
                if (!csz.areEqual(this.A01, c2388LbB.A01) || !csz.areEqual(this.A00, c2388LbB.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (18o.A03(this.A01) * 31) + 4HW.A07(this.A00);
    }
}
