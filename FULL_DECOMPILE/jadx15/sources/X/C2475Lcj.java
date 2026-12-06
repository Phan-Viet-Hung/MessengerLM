package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2475Lcj extends DataClassSuper {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public C2475Lcj(float f, float f2, float f3, float f4) {
        this.A00 = f;
        this.A03 = f2;
        this.A02 = f3;
        this.A01 = f4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2475Lcj) {
                C2475Lcj c2475Lcj = (C2475Lcj) obj;
                if (Float.compare(this.A00, c2475Lcj.A00) != 0 || Float.compare(this.A03, c2475Lcj.A03) != 0 || Float.compare(this.A02, c2475Lcj.A02) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.A01, c2475Lcj.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(18o.A01(18o.A01(Dhg.A01(this.A00), this.A03), this.A02), 0.0f), this.A01);
    }
}
