package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lau, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2371Lau extends DataClassSuper {
    public int A00;
    public Taw A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2371Lau) {
                C2371Lau c2371Lau = (C2371Lau) obj;
                if (!csz.areEqual(this.A01, c2371Lau.A01) || this.A00 != c2371Lau.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }
}
