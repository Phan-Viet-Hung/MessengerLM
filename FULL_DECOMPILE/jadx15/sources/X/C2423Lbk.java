package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2423Lbk extends DataClassSuper {
    public float A00;
    public float A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2423Lbk) {
                C2423Lbk c2423Lbk = (C2423Lbk) obj;
                if (this.A02 != c2423Lbk.A02 || Float.compare(this.A00, c2423Lbk.A00) != 0 || Float.compare(this.A01, c2423Lbk.A01) != 0 || this.A03 != c2423Lbk.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18o.A01(18o.A01(this.A02 * 31, this.A00), this.A01) + this.A03;
    }
}
