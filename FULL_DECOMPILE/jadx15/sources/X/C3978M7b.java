package X;

/* JADX INFO: renamed from: X.M7b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3978M7b extends AbstractC4347MLs {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3978M7b) {
                C3978M7b c3978M7b = (C3978M7b) obj;
                if (!csz.areEqual(this.A01, c3978M7b.A01) || !csz.areEqual(this.A00, c3978M7b.A00) || !csz.areEqual(this.A02, c3978M7b.A02) || this.A03 != c3978M7b.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A06(this.A02, 002.A06(this.A00, 18k.A0A(this.A01))));
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        String str3 = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0w = 001.A0w("InlineLinkEntity(key=", str);
        sbA0w.append(", displayName=");
        sbA0w.append(str2);
        sbA0w.append(", url=");
        sbA0w.append(str3);
        return 7Bt.A0w(", isTrusted=", sbA0w, z);
    }
}
