package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7E extends AbstractC4293MJq {
    public C4375MNc A00;
    public Integer A01;
    public String A02;
    public String A03;
    public Function0 A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7E) {
                M7E m7e = (M7E) obj;
                if (!csz.areEqual(this.A00, m7e.A00) || !csz.areEqual(this.A02, m7e.A02) || !csz.areEqual(this.A03, m7e.A03) || this.A01 != m7e.A01 || !csz.areEqual(this.A04, m7e.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (002.A06(this.A02, 18k.A07(this.A00)) + 18o.A03(this.A03)) * 31;
        Integer num = this.A01;
        return 18k.A08(this.A04, AbstractC1603L6w.A05(num, h7t.A00(num), iA06));
    }

    public String toString() {
        C4375MNc c4375MNc = this.A00;
        String str = this.A02;
        String str2 = this.A03;
        Integer num = this.A01;
        Function0 function0 = this.A04;
        StringBuilder sbA0t = 001.A0t(c4375MNc, "Poll(pollMetadata=");
        AbstractC1604L6x.A1M(sbA0t, str);
        sbA0t.append(AbstractC1604L6x.A0h(num, str2, sbA0t));
        return 18n.A0U(function0, ", dismissBottomSheet=", sbA0t);
    }
}
