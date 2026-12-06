package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4811Mc3 {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public static final List A00(List list) {
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4811Mc3 c4811Mc3 = (C4811Mc3) it.next();
            1bk r9 = AbstractC1600L6t.A0N(217);
            String str = c4811Mc3.A01;
            String strA00 = QJC.A00(0);
            csz.A0q(str, 0);
            r9.A0F(strA00, str);
            1bk r10 = AbstractC1600L6t.A0N(217);
            String str2 = c4811Mc3.A02;
            csz.A0q(str2, 0);
            r10.A0F(strA00, str2);
            1bk r11 = AbstractC1600L6t.A0N(217);
            String str3 = c4811Mc3.A03;
            csz.A0q(str3, 0);
            r11.A0F(strA00, str3);
            1bk r8 = new 1bk(r9, r10, r11, String.valueOf(c4811Mc3.A00), 231);
            String str4 = c4811Mc3.A04;
            if (str4 != null) {
                1bk r1 = AbstractC1600L6t.A0N(217);
                r1.A0F(strA00, str4);
                r8.A0H(r1, "thread_name");
            }
            r8.A0C(18j.A00(2286), Boolean.valueOf(c4811Mc3.A05));
            arrayListA02.add(r8);
        }
        return arrayListA02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4811Mc3) {
                C4811Mc3 c4811Mc3 = (C4811Mc3) obj;
                if (!csz.areEqual(this.A01, c4811Mc3.A01) || !csz.areEqual(this.A03, c4811Mc3.A03) || !csz.areEqual(this.A02, c4811Mc3.A02) || this.A00 != c4811Mc3.A00 || !csz.areEqual(this.A04, c4811Mc3.A04) || this.A05 != c4811Mc3.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, (Dhl.A03(this.A00, 002.A06(this.A02, 002.A06(this.A03, 18k.A0A(this.A01)))) + 18o.A03(this.A04)) * 31);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A03;
        String str3 = this.A02;
        long j = this.A00;
        String str4 = this.A04;
        boolean z = this.A05;
        StringBuilder sbA0w = 001.A0w("MetaAIPromptSheetContextMessage(body=", str);
        sbA0w.append(", senderShortName=");
        sbA0w.append(str2);
        sbA0w.append(", senderFullName=");
        sbA0w.append(str3);
        sbA0w.append(7Bq.A00(14));
        sbA0w.append(j);
        sbA0w.append(7Bq.A00(308));
        sbA0w.append(str4);
        return 7Bt.A0w(", isThreadOneToOne=", sbA0w, z);
    }
}
