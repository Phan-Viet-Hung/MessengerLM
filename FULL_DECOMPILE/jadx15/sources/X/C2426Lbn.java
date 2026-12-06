package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2426Lbn extends DataClassSuper {
    public 8iS A00;
    public Qm2 A01;
    public C2447LcE A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2426Lbn) {
                C2426Lbn c2426Lbn = (C2426Lbn) obj;
                if (!csz.areEqual(this.A02, c2426Lbn.A02) || !csz.areEqual(this.A03, c2426Lbn.A03) || !csz.areEqual(this.A01, c2426Lbn.A01) || !csz.areEqual(this.A00, c2426Lbn.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 002.A06(this.A03, 18k.A07(this.A02))) + 002.A04(this.A00);
    }
}
