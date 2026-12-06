package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2436Lbx extends DataClassSuper {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2436Lbx) {
                C2436Lbx c2436Lbx = (C2436Lbx) obj;
                if (!csz.areEqual(this.A06, c2436Lbx.A06) || !csz.areEqual(this.A05, c2436Lbx.A05) || !csz.areEqual(this.A04, c2436Lbx.A04) || this.A00 != c2436Lbx.A00 || this.A01 != c2436Lbx.A01 || !csz.areEqual(this.A03, c2436Lbx.A03) || !csz.areEqual(this.A02, c2436Lbx.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A03, (((002.A06(this.A04, 002.A06(this.A05, 18k.A0A(this.A06))) + this.A00) * 31) + this.A01) * 31) + 18o.A03(this.A02);
    }
}
