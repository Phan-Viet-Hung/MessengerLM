package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2503LdE extends DataClassSuper {
    public final int A00;
    public final String A01;
    public final String A02;

    public C2503LdE(String str, int i, String str2) {
        this.A01 = str;
        this.A00 = i;
        this.A02 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2503LdE) {
                C2503LdE c2503LdE = (C2503LdE) obj;
                if (!csz.areEqual(this.A01, c2503LdE.A01) || this.A00 != c2503LdE.A00 || !csz.areEqual(this.A02, c2503LdE.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((18o.A03(this.A01) * 31) + this.A00) * 31) + 4HW.A07(this.A02);
    }

    public C2503LdE() {
        this(null, 0, null);
    }
}
