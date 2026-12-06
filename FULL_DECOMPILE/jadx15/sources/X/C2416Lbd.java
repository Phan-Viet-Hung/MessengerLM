package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2416Lbd extends DataClassSuper {
    public Object A00;
    public Object A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2416Lbd) {
                C2416Lbd c2416Lbd = (C2416Lbd) obj;
                if (!csz.areEqual(this.A00, c2416Lbd.A00) || !csz.areEqual(this.A02, c2416Lbd.A02) || !csz.areEqual(this.A01, c2416Lbd.A01) || this.A03 != c2416Lbd.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A03, 002.A05(this.A01, ((002.A04(this.A00) * 31) + 4HW.A07(this.A02)) * 31)) + 2n6.A00();
    }
}
