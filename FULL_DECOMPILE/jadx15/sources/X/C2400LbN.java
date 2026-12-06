package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2400LbN extends DataClassSuper {
    public MEY A00;
    public C2438Lbz A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2400LbN) {
                C2400LbN c2400LbN = (C2400LbN) obj;
                if (this.A02 != c2400LbN.A02 || !csz.areEqual(this.A01, c2400LbN.A01) || this.A00 != c2400LbN.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((4HW.A0A(this.A02) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00);
    }
}
