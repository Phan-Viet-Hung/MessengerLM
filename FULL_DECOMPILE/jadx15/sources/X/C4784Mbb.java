package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mbb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4784Mbb {
    public final Integer A00;
    public final String A01;
    public final List A02;

    public C4784Mbb(Integer num, String str, List list) {
        csz.A0o(list);
        this.A01 = str;
        this.A02 = list;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4784Mbb) {
                C4784Mbb c4784Mbb = (C4784Mbb) obj;
                if (!csz.areEqual(this.A01, c4784Mbb.A01) || !this.A02.equals(c4784Mbb.A02) || this.A00 != c4784Mbb.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = 002.A05(this.A02, 18o.A03(this.A01) * 31);
        Integer num = this.A00;
        return iA05 + 4HX.A06(num, AbstractC4537MTo.A00(num));
    }

    public String toString() {
        String str = this.A01;
        List list = this.A02;
        Integer num = this.A00;
        StringBuilder sbA0w = 001.A0w("AiPlannerStep(header=", str);
        sbA0w.append(", instructions=");
        sbA0w.append(list);
        sbA0w.append(", status=");
        return AbstractC1602L6v.A16(AbstractC4537MTo.A00(num), sbA0w);
    }
}
