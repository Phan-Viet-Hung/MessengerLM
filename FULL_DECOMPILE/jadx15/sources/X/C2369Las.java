package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Las, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2369Las extends DataClassSuper {
    public long A00;
    public C2495Ld6 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2369Las) {
                C2369Las c2369Las = (C2369Las) obj;
                if (!csz.areEqual(this.A01, c2369Las.A01) || this.A00 != c2369Las.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, 18k.A07(this.A01));
    }
}
