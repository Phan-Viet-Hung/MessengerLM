package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LcU extends DataClassSuper {
    public final C2424Lbl A00;
    public final boolean A01;

    public LcU(C2424Lbl c2424Lbl, boolean z) {
        this.A01 = z;
        this.A00 = c2424Lbl;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LcU) {
                LcU lcU = (LcU) obj;
                if (this.A01 != lcU.A01 || !csz.areEqual(this.A00, lcU.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A0A(this.A01) + 002.A04(this.A00);
    }
}
