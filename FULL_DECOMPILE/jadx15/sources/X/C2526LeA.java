package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LeA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2526LeA extends DataClassSuper implements NS1 {
    public final 1f1 A00;
    public final boolean A01;

    public C2526LeA(1f1 r1, boolean z) {
        csz.A0n(r1);
        this.A00 = r1;
        this.A01 = z;
    }

    @Override // X.NS1
    public boolean DwR() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2526LeA) {
                C2526LeA c2526LeA = (C2526LeA) obj;
                if (this.A00 != c2526LeA.A00 || this.A01 != c2526LeA.A01) {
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
