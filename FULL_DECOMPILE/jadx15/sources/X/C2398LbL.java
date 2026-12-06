package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2398LbL extends DataClassSuper {
    public AlL A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2398LbL) {
                C2398LbL c2398LbL = (C2398LbL) obj;
                if (!csz.areEqual(this.A01, c2398LbL.A01) || this.A00 != c2398LbL.A00 || !csz.areEqual(this.A02, c2398LbL.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((18o.A03(this.A01) * 31) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A02);
    }
}
