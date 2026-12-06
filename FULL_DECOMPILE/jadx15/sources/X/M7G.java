package X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7G extends AbstractC4293MJq {
    public M7D A00;
    public Integer A01;
    public String A02;
    public String A03;
    public List A04;
    public Function0 A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7G) {
                M7G m7g = (M7G) obj;
                if (!csz.areEqual(this.A00, m7g.A00) || this.A01 != m7g.A01 || !csz.areEqual(this.A02, m7g.A02) || !csz.areEqual(this.A03, m7g.A03) || !csz.areEqual(this.A05, m7g.A05) || !csz.areEqual(this.A04, m7g.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A00);
        Integer num = this.A01;
        return 18k.A08(this.A04, 002.A05(this.A05, 002.A06(this.A03, 002.A06(this.A02, AbstractC1603L6w.A05(num, h7t.A00(num), iA07)))));
    }

    public String toString() {
        M7D m7d = this.A00;
        Integer num = this.A01;
        String str = this.A02;
        String str2 = this.A03;
        Function0 function0 = this.A05;
        List list = this.A04;
        StringBuilder sbA0t = 001.A0t(m7d, "Image(image=");
        sbA0t.append(", action=");
        sbA0t.append(num != null ? h7t.A00(num) : "null");
        AbstractC1604L6x.A1B(str, str2, sbA0t);
        sbA0t.append(", dismissBottomSheet=");
        sbA0t.append(function0);
        return 18n.A0U(list, ", allImages=", sbA0t);
    }
}
