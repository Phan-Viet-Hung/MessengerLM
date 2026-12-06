package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LcN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2456LcN extends DataClassSuper {
    public float A00 = 3.4f;
    public int A01 = 1;

    public C2456LcN() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2456LcN) {
                C2456LcN c2456LcN = (C2456LcN) obj;
                if (Float.compare(this.A00, c2456LcN.A00) != 0 || this.A01 != c2456LcN.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1602L6v.A08(Dhg.A01(this.A00), this.A01);
    }
}
