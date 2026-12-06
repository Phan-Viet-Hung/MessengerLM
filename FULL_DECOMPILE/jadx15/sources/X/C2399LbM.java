package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2399LbM extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2399LbM) {
                C2399LbM c2399LbM = (C2399LbM) obj;
                if (!csz.areEqual(this.A00, c2399LbM.A00) || !csz.areEqual(this.A01, c2399LbM.A01) || !csz.areEqual(this.A02, c2399LbM.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((18o.A03(this.A00) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }
}
