package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LeR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2543LeR extends DataClassSuper implements InterfaceC6667NQm {
    public int A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2543LeR) {
                C2543LeR c2543LeR = (C2543LeR) obj;
                if (!csz.areEqual(this.A01, c2543LeR.A01) || this.A00 != c2543LeR.A00 || this.A02 != c2543LeR.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, (18k.A0A(this.A01) + this.A00) * 31);
    }
}
