package X;

/* JADX INFO: renamed from: X.MOy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4423MOy {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4423MOy) {
                C4423MOy c4423MOy = (C4423MOy) obj;
                if (!csz.areEqual(this.A00, c4423MOy.A00) || !csz.areEqual(this.A02, c4423MOy.A02) || !csz.areEqual(this.A01, c4423MOy.A01) || this.A03 != c4423MOy.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (002.A06(this.A02, 18k.A0A(this.A00)) + 18o.A03(this.A01)) * 31);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A02;
        String str3 = this.A01;
        boolean z = this.A03;
        StringBuilder sbA0w = 001.A0w("MEmuProfileItem(id=", str);
        AbstractC1604L6x.A14(", name=", str2, str3, sbA0w);
        return 7Bt.A0w(", hasMemuProfile=", sbA0w, z);
    }
}
