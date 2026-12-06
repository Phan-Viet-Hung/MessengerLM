package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LcR extends DataClassSuper {
    public float A00 = 0.5f;
    public long A01 = 250;

    public LcR() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LcR) {
                LcR lcR = (LcR) obj;
                if (Float.compare(this.A00, lcR.A00) != 0 || this.A01 != lcR.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A01(this.A00) + ((int) this.A01);
    }
}
