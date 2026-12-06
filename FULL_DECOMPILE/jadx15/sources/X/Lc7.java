package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Lc7 extends DataClassSuper {
    public C2460LcS A00;
    public C2465LcZ A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Lc7) {
                Lc7 lc7 = (Lc7) obj;
                if (this.A04 != lc7.A04 || !csz.areEqual(this.A08, lc7.A08) || !csz.areEqual(this.A02, lc7.A02) || !csz.areEqual(this.A05, lc7.A05) || !csz.areEqual(this.A06, lc7.A06) || !csz.areEqual(this.A00, lc7.A00) || !csz.areEqual(this.A03, lc7.A03) || !csz.areEqual(this.A07, lc7.A07) || !csz.areEqual(this.A0A, lc7.A0A) || !csz.areEqual(this.A09, lc7.A09) || !csz.areEqual(this.A01, lc7.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A04.intValue();
        return 18k.A08(this.A01, 002.A06(this.A09, 002.A06(this.A0A, (002.A05(this.A03, 002.A05(this.A00, 002.A06(this.A06, 002.A06(this.A05, 002.A05(this.A02, 002.A06(this.A08, Dhk.A08(1 != iIntValue ? "COMPACT" : "HERO", iIntValue))))))) + 18o.A03(this.A07)) * 31)));
    }
}
