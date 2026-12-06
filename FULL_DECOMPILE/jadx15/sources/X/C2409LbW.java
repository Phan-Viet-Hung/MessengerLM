package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2409LbW extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2409LbW) {
                C2409LbW c2409LbW = (C2409LbW) obj;
                if (!csz.areEqual(this.A01, c2409LbW.A01) || !csz.areEqual(this.A02, c2409LbW.A02) || !csz.areEqual(this.A00, c2409LbW.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 002.A06(this.A02, 18k.A0A(this.A01)));
    }
}
