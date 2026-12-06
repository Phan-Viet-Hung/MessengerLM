package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2467Lcb extends DataClassSuper {
    public final Long A00;
    public final String A01;
    public final String A02;

    public C2467Lcb(Long l, String str, String str2) {
        csz.A0n(str);
        this.A02 = str;
        this.A00 = l;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2467Lcb) {
                C2467Lcb c2467Lcb = (C2467Lcb) obj;
                if (!csz.areEqual(this.A02, c2467Lcb.A02) || !csz.areEqual(this.A00, c2467Lcb.A00) || !csz.areEqual(this.A01, c2467Lcb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A02) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A01);
    }
}
