package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2476Lck extends DataClassSuper {
    public final Boolean A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public C2476Lck(Boolean bool, String str, String str2, boolean z) {
        this.A01 = str;
        this.A02 = str2;
        this.A03 = z;
        this.A00 = bool;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2476Lck) {
                C2476Lck c2476Lck = (C2476Lck) obj;
                if (!csz.areEqual(this.A01, c2476Lck.A01) || !csz.areEqual(this.A02, c2476Lck.A02) || this.A03 != c2476Lck.A03 || !csz.areEqual(this.A00, c2476Lck.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A03, (18k.A0A(this.A01) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A00);
    }
}
