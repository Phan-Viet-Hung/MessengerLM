package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP2 {
    public String A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP2) {
                MP2 mp2 = (MP2) obj;
                if (!csz.areEqual(this.A03, mp2.A03) || !csz.areEqual(this.A02, mp2.A02) || !csz.areEqual(this.A01, mp2.A01) || !csz.areEqual(this.A00, mp2.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A02, 18k.A07(this.A03)) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A00);
    }

    public String toString() {
        List list = this.A03;
        String str = this.A02;
        String str2 = this.A01;
        String str3 = this.A00;
        StringBuilder sbA0t = 001.A0t(list, "AvatarRow(avatars=");
        sbA0t.append(", title=");
        sbA0t.append(str);
        AbstractC1604L6x.A1Q(sbA0t, str2);
        return 4HX.A0l(", deeplink=", str3, sbA0t);
    }
}
