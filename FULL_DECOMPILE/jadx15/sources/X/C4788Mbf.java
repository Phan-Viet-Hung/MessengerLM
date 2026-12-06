package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mbf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4788Mbf {
    public Integer A00;
    public boolean A01;
    public boolean A02;

    public C4788Mbf() {
        Integer num = 0Rv.A00;
        this.A02 = true;
        this.A01 = true;
        this.A00 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4788Mbf) {
                C4788Mbf c4788Mbf = (C4788Mbf) obj;
                if (this.A02 != c4788Mbf.A02 || this.A01 != c4788Mbf.A01 || this.A00 != c4788Mbf.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2n6.A03(this.A01, 2n6.A03(this.A02, 2n6.A00() * 31));
        Integer num = this.A00;
        return iA03 + 4HX.A06(num, MUE.A00(num));
    }

    public String toString() {
        boolean z = this.A02;
        boolean z2 = this.A01;
        Integer num = this.A00;
        StringBuilder sbA0u = 18l.A0u("WriteWithAIUIConfig(forceDarkMode=", false);
        sbA0u.append(", isPillVisible=");
        sbA0u.append(z);
        sbA0u.append(", isComposerVisible=");
        sbA0u.append(z2);
        sbA0u.append(", nuxIllustrationType=");
        return AbstractC1602L6v.A16(num != null ? MUE.A00(num) : "null", sbA0u);
    }
}
