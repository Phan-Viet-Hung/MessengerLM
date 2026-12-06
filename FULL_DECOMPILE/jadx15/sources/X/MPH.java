package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPH {
    public String A00;
    public List A01;
    public List A02;
    public java.util.Map A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPH) {
                MPH mph = (MPH) obj;
                if (!csz.areEqual(this.A00, mph.A00) || !csz.areEqual(this.A02, mph.A02) || !csz.areEqual(this.A01, mph.A01) || !csz.areEqual(this.A03, mph.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A05(this.A01, 002.A05(this.A02, 18o.A03(this.A00) * 31)));
    }

    public String toString() {
        String str = this.A00;
        List list = this.A02;
        List list2 = this.A01;
        java.util.Map map = this.A03;
        StringBuilder sbA0w = 001.A0w("UnifiedResponseViewModel(responseId=", str);
        sbA0w.append(", sectionViewModels=");
        sbA0w.append(list);
        sbA0w.append(", footerViewModels=");
        sbA0w.append(list2);
        return 18n.A0U(map, ", logAnnotations=", sbA0w);
    }
}
