package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LcQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2459LcQ extends DataClassSuper {
    public final C2419Lbg A00;
    public final Boolean A01;

    public C2459LcQ(C2419Lbg c2419Lbg, Boolean bool) {
        this.A01 = bool;
        this.A00 = c2419Lbg;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2459LcQ) {
                C2459LcQ c2459LcQ = (C2459LcQ) obj;
                if (!csz.areEqual(this.A01, c2459LcQ.A01) || !csz.areEqual(this.A00, c2459LcQ.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A01) * 31) + 18l.A04(this.A00);
    }
}
