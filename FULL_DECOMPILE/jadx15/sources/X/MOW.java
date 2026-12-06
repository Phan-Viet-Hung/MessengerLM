package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOW {
    public String A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOW) {
                MOW mow = (MOW) obj;
                if (!csz.areEqual(this.A00, mow.A00) || !csz.areEqual(this.A02, mow.A02) || !csz.A11() || !csz.areEqual(this.A01, mow.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A05(this.A02, 18k.A0A(this.A00)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A00;
        List list = this.A02;
        String str2 = this.A01;
        StringBuilder sbA0w = 001.A0w("ThreadSurfingItem(entity=", str);
        sbA0w.append(", prompts=");
        sbA0w.append(list);
        sbA0w.append(", contextToken=");
        sbA0w.append((String) null);
        return 4HX.A0l(", entityType=", str2, sbA0w);
    }
}
