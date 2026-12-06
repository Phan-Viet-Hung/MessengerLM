package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2420Lbh extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2420Lbh) {
                C2420Lbh c2420Lbh = (C2420Lbh) obj;
                if (!csz.areEqual(this.A02, c2420Lbh.A02) || !csz.areEqual(this.A03, c2420Lbh.A03) || !csz.areEqual(this.A01, c2420Lbh.A01) || !csz.areEqual(this.A00, c2420Lbh.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A03, 18k.A0A(this.A02)) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A00);
    }
}
