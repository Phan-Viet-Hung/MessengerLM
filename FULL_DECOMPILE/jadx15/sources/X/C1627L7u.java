package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.L7u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1627L7u extends DataClassSuper {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public C1627L7u(float f, float f2, float f3, float f4) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1627L7u) {
                C1627L7u c1627L7u = (C1627L7u) obj;
                if (Float.compare(this.A00, c1627L7u.A00) != 0 || Float.compare(this.A01, c1627L7u.A01) != 0 || Float.compare(this.A02, c1627L7u.A02) != 0 || Float.compare(this.A03, c1627L7u.A03) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(18o.A01(Dhg.A01(this.A00), this.A01), this.A02), this.A03);
    }
}
