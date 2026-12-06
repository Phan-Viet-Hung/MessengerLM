package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2395LbI extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2395LbI) {
                C2395LbI c2395LbI = (C2395LbI) obj;
                if (!csz.areEqual(this.A02, c2395LbI.A02) || !csz.areEqual(this.A01, c2395LbI.A01) || !csz.areEqual(this.A00, c2395LbI.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 002.A06(this.A01, 18k.A0A(this.A02)));
    }
}
