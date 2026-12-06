package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Lc5 extends DataClassSuper {
    public aca A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Lc5) {
                Lc5 lc5 = (Lc5) obj;
                if (!csz.areEqual(this.A06, lc5.A06) || !csz.areEqual(this.A05, lc5.A05) || !csz.areEqual(this.A07, lc5.A07) || this.A00 != lc5.A00 || !csz.areEqual(this.A04, lc5.A04) || !csz.areEqual(this.A03, lc5.A03) || !csz.areEqual(this.A01, lc5.A01) || !csz.areEqual(this.A09, lc5.A09) || !csz.areEqual(this.A08, lc5.A08) || !csz.areEqual(this.A02, lc5.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((002.A05(this.A00, 002.A06(this.A07, 002.A06(this.A05, 18k.A0A(this.A06)))) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A08)) * 31) + 18l.A04(this.A02);
    }
}
