package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2482Lcq extends DataClassSuper {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final MEU A05;

    public C2482Lcq(MEU meu, String str, String str2, String str3, String str4, String str5) {
        this.A01 = str;
        this.A00 = str2;
        this.A04 = str3;
        this.A02 = str4;
        this.A03 = str5;
        this.A05 = meu;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2482Lcq) {
                C2482Lcq c2482Lcq = (C2482Lcq) obj;
                if (!csz.areEqual(this.A01, c2482Lcq.A01) || !csz.areEqual(this.A00, c2482Lcq.A00) || !csz.areEqual(this.A04, c2482Lcq.A04) || !csz.areEqual(this.A02, c2482Lcq.A02) || !csz.areEqual(this.A03, c2482Lcq.A03) || this.A05 != c2482Lcq.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A03, (002.A06(this.A04, (18k.A0A(this.A01) + 18o.A03(this.A00)) * 31) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A05);
    }
}
