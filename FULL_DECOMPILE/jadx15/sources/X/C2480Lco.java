package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lco, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2480Lco extends DataClassSuper {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C2480Lco(String str, String str2, String str3, String str4, String str5) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2480Lco) {
                C2480Lco c2480Lco = (C2480Lco) obj;
                if (!csz.areEqual(this.A00, c2480Lco.A00) || !csz.areEqual(this.A01, c2480Lco.A01) || !csz.areEqual(this.A02, c2480Lco.A02) || !csz.areEqual(this.A03, c2480Lco.A03) || !csz.areEqual(this.A04, c2480Lco.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((18o.A03(this.A00) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A04);
    }
}
