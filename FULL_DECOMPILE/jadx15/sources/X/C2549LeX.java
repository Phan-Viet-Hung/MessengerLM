package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LeX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2549LeX extends DataClassSuper implements 5Ch {
    public Integer A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2549LeX) {
                C2549LeX c2549LeX = (C2549LeX) obj;
                if (this.A02 != c2549LeX.A02 || this.A03 != c2549LeX.A03 || this.A04 != c2549LeX.A04 || !csz.areEqual(this.A00, c2549LeX.A00) || !csz.areEqual(this.A01, c2549LeX.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A04, 2n6.A03(this.A03, 4HW.A0A(this.A02))) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        boolean z = this.A02;
        boolean z2 = this.A03;
        boolean z3 = this.A04;
        Integer num = this.A00;
        String str = this.A01;
        StringBuilder sbA0u = 18l.A0u("Ended(connectionDropped=", z);
        sbA0u.append(", endedByDevXAgent=");
        sbA0u.append(z2);
        sbA0u.append(", shouldStartNewSession=");
        sbA0u.append(z3);
        sbA0u.append(", reason=");
        sbA0u.append(num);
        return 4HX.A0l(ANQ.A00(433), str, sbA0u);
    }
}
