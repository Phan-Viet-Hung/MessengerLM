package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M5F extends AbstractC4270MIt {
    public EnumC4081MBb A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M5F) {
                M5F m5f = (M5F) obj;
                if (!csz.areEqual(this.A01, m5f.A01) || this.A00 != m5f.A00 || this.A02 != m5f.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 002.A05(this.A00, 18o.A03(this.A01) * 31));
    }

    public String toString() {
        String str = this.A01;
        EnumC4081MBb enumC4081MBb = this.A00;
        boolean z = this.A02;
        StringBuilder sbA0w = 001.A0w("CanvasCreate(prompt=", str);
        sbA0w.append(", memuProfileStatus=");
        sbA0w.append(enumC4081MBb);
        return 7Bt.A0w(", forceAnimateMode=", sbA0w, z);
    }
}
