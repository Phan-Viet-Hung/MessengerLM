package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lc8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2441Lc8 extends DataClassSuper {
    public C2471Lcf A00;
    public C2471Lcf A01;
    public C2471Lcf A02;
    public C2431Lbs A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2441Lc8) {
                C2441Lc8 c2441Lc8 = (C2441Lc8) obj;
                if (!csz.areEqual(this.A06, c2441Lc8.A06) || !csz.areEqual(this.A05, c2441Lc8.A05) || !csz.areEqual(this.A04, c2441Lc8.A04) || !csz.areEqual(this.A08, c2441Lc8.A08) || !csz.areEqual(this.A09, c2441Lc8.A09) || !csz.areEqual(this.A0A, c2441Lc8.A0A) || !csz.areEqual(this.A07, c2441Lc8.A07) || !csz.areEqual(this.A00, c2441Lc8.A00) || !csz.areEqual(this.A02, c2441Lc8.A02) || !csz.areEqual(this.A01, c2441Lc8.A01) || !csz.areEqual(this.A03, c2441Lc8.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((18o.A03(this.A06) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A00)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A03);
    }
}
