package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2402LbP extends DataClassSuper {
    public float A00;
    public float A01;
    public int A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2402LbP) {
                C2402LbP c2402LbP = (C2402LbP) obj;
                if (this.A02 != c2402LbP.A02 || Float.compare(this.A00, c2402LbP.A00) != 0 || Float.compare(this.A01, c2402LbP.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(this.A02 * 31, this.A00), this.A01);
    }
}
