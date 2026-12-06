package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2414Lbb extends DataClassSuper {
    public RcF A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2414Lbb) {
                C2414Lbb c2414Lbb = (C2414Lbb) obj;
                if (!csz.areEqual(this.A00, c2414Lbb.A00) || !csz.areEqual(this.A01, c2414Lbb.A01) || !csz.areEqual(this.A03, c2414Lbb.A03) || !csz.areEqual(this.A02, c2414Lbb.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A06(this.A03, 002.A06(this.A01, 18k.A07(this.A00))));
    }
}
