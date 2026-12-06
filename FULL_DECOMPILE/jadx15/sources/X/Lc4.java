package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Lc4 extends DataClassSuper {
    public C2478Lcm A00;
    public C2495Ld6 A01;
    public C5148Mhn A02;
    public C5154Mht A03;
    public N1O A04;
    public C5338Mmi A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Lc4) {
                Lc4 lc4 = (Lc4) obj;
                if (!csz.areEqual(this.A01, lc4.A01) || !csz.areEqual(this.A05, lc4.A05) || !csz.areEqual(this.A02, lc4.A02) || !csz.areEqual(this.A03, lc4.A03) || this.A07 != lc4.A07 || !csz.areEqual(this.A04, lc4.A04) || this.A09 != lc4.A09 || !csz.areEqual(this.A00, lc4.A00) || this.A08 != lc4.A08 || this.A06 != lc4.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, 2n6.A03(this.A08, (2n6.A03(this.A09, (2n6.A03(this.A07, (002.A05(this.A02, 002.A05(this.A05, 18k.A07(this.A01))) + 002.A04(this.A03)) * 31) + 002.A04(this.A04)) * 31) + 18l.A04(this.A00)) * 31));
    }
}
