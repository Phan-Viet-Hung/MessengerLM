package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LcW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2462LcW extends DataClassSuper {
    public final int A00;
    public final int A01;
    public final List A02;

    public C2462LcW(List list, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2462LcW) {
                C2462LcW c2462LcW = (C2462LcW) obj;
                if (this.A01 != c2462LcW.A01 || this.A00 != c2462LcW.A00 || !csz.areEqual(this.A02, c2462LcW.A02) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, ((this.A01 * 31) + this.A00) * 31);
    }
}
