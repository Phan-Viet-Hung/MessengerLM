package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2466Lca extends DataClassSuper {
    public final int A00;
    public final 7zx A01;
    public final String A02;

    public C2466Lca(9ef r4) {
        csz.A0n(r4);
        String str = r4.A07;
        7zx r1 = r4.A04;
        int iHashCode = r4.A06.hashCode();
        csz.A0n(str);
        csz.A0o(r1);
        this.A02 = str;
        this.A01 = r1;
        this.A00 = iHashCode;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2466Lca) {
                C2466Lca c2466Lca = (C2466Lca) obj;
                if (!csz.areEqual(this.A02, c2466Lca.A02) || this.A01 != c2466Lca.A01 || this.A00 != c2466Lca.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A0A(this.A02)) + this.A00;
    }
}
