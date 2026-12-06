package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2394LbH extends DataClassSuper {
    public long A00;
    public long A01;
    public 1Jx A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2394LbH) {
                C2394LbH c2394LbH = (C2394LbH) obj;
                if (!csz.areEqual(this.A02, c2394LbH.A02) || this.A01 != c2394LbH.A01 || this.A00 != c2394LbH.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A03(this.A00, 002.A02(this.A01, 18k.A07(this.A02)));
    }
}
