package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9S extends DataClassSuper {
    public final float A00;
    public final float A01;
    public final float A02;
    public final int A03;

    public L9S(float f, float f2, float f3, int i) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof L9S) {
                L9S l9s = (L9S) obj;
                if (Float.compare(this.A00, l9s.A00) != 0 || Float.compare(this.A01, l9s.A01) != 0 || Float.compare(this.A02, l9s.A02) != 0 || this.A03 != l9s.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18o.A01(18o.A01(Dhg.A01(this.A00), this.A01), this.A02) + this.A03;
    }
}
