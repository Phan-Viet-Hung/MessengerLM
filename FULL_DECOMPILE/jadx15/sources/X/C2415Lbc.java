package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2415Lbc extends DataClassSuper {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2415Lbc) {
                C2415Lbc c2415Lbc = (C2415Lbc) obj;
                if (this.A02 != c2415Lbc.A02 || this.A03 != c2415Lbc.A03 || this.A00 != c2415Lbc.A00 || this.A01 != c2415Lbc.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A02 * 31) + this.A03) * 31) + this.A00) * 31) + this.A01;
    }
}
