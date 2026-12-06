package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2477Lcl extends DataClassSuper {
    public float A00;
    public float A01;
    public final int A02;
    public final boolean A03;

    public C2477Lcl(float f, float f2, int i, boolean z) {
        this.A02 = i;
        this.A03 = z;
        this.A01 = f;
        this.A00 = f2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2477Lcl) {
                C2477Lcl c2477Lcl = (C2477Lcl) obj;
                if (this.A02 != c2477Lcl.A02 || this.A03 != c2477Lcl.A03 || Float.compare(this.A01, c2477Lcl.A01) != 0 || Float.compare(this.A00, c2477Lcl.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(2n6.A03(this.A03, this.A02 * 31), this.A01), this.A00);
    }
}
