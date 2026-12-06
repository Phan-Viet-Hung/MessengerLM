package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LcG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2449LcG extends DataClassSuper {
    public int A00;
    public int A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2449LcG) {
                C2449LcG c2449LcG = (C2449LcG) obj;
                if (this.A00 != c2449LcG.A00 || this.A01 != c2449LcG.A01 || this.A02 != c2449LcG.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, ((this.A00 * 31) + this.A01) * 31);
    }

    public String toString() {
        int i = this.A00;
        int i2 = this.A01;
        boolean z = this.A02;
        StringBuilder sbA0s = 001.A0s(i, "SportPresentation(headerRes=");
        sbA0s.append(", subtitleRes=");
        sbA0s.append(i2);
        return 7Bt.A0w(", rowShowsDate=", sbA0s, z);
    }
}
