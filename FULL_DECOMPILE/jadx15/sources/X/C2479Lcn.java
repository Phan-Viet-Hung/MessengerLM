package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2479Lcn extends DataClassSuper {
    public final int A00;
    public final int A01;
    public final long A02;
    public final String A03;
    public final String A04;

    public C2479Lcn(long j, int i, String str, String str2, int i2) {
        this.A02 = j;
        this.A00 = i;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2479Lcn) {
                C2479Lcn c2479Lcn = (C2479Lcn) obj;
                if (this.A02 != c2479Lcn.A02 || this.A00 != c2479Lcn.A00 || !csz.areEqual(this.A03, c2479Lcn.A03) || !csz.areEqual(this.A04, c2479Lcn.A04) || this.A01 != c2479Lcn.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A04, (((7Bt.A04(this.A02) + this.A00) * 31) + 18o.A03(this.A03)) * 31) + this.A01;
    }
}
