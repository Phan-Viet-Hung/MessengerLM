package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2468Lcc extends DataClassSuper {
    public final float A00;
    public final float A01;
    public final int A02;

    public C2468Lcc(int i, float f, float f2) {
        this.A02 = i;
        this.A00 = f;
        this.A01 = f2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2468Lcc) {
                C2468Lcc c2468Lcc = (C2468Lcc) obj;
                if (this.A02 != c2468Lcc.A02 || Float.compare(this.A00, c2468Lcc.A00) != 0 || Float.compare(this.A01, c2468Lcc.A01) != 0) {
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
