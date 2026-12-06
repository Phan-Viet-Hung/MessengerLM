package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9L extends DataClassSuper {
    public final float A00;
    public final int A01 = 2;

    public L9L(float f) {
        this.A00 = f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof L9L) {
                L9L l9l = (L9L) obj;
                if (Float.compare(this.A00, l9l.A00) != 0 || this.A01 != l9l.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A01(this.A00) + this.A01;
    }
}
