package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2438Lbz extends DataClassSuper {
    public MEZ A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2438Lbz) {
                C2438Lbz c2438Lbz = (C2438Lbz) obj;
                if (this.A00 != c2438Lbz.A00 || !csz.areEqual(this.A02, c2438Lbz.A02) || !csz.areEqual(this.A03, c2438Lbz.A03) || !csz.areEqual(this.A05, c2438Lbz.A05) || !csz.areEqual(this.A06, c2438Lbz.A06) || !csz.areEqual(this.A07, c2438Lbz.A07) || !csz.areEqual(this.A01, c2438Lbz.A01) || !csz.areEqual(this.A04, c2438Lbz.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((002.A04(this.A00) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A04);
    }
}
