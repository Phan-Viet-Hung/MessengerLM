package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7F extends AbstractC4293MJq {
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public Function0 A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7F) {
                M7F m7f = (M7F) obj;
                if (!csz.areEqual(this.A02, m7f.A02) || !csz.areEqual(this.A03, m7f.A03) || this.A00 != m7f.A00 || this.A01 != m7f.A01 || !csz.areEqual(this.A04, m7f.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = (18k.A0A(this.A02) + 18o.A03(this.A03)) * 31;
        Integer num = this.A00;
        int iA05 = AbstractC1603L6w.A05(num, h7t.A00(num), iA0A);
        Integer num2 = this.A01;
        return 18k.A08(this.A04, AbstractC1603L6w.A05(num2, iOQ.A00(num2), iA05));
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A03;
        Integer num = this.A00;
        Integer num2 = this.A01;
        Function0 function0 = this.A04;
        StringBuilder sbA0w = 001.A0w("Prompt(label=", str);
        sbA0w.append(AbstractC1604L6x.A0h(num, str2, sbA0w));
        sbA0w.append(", entrypoint=");
        sbA0w.append(num2 != null ? iOQ.A00(num2) : "null");
        return 18n.A0U(function0, ", dismissBottomSheet=", sbA0w);
    }
}
