package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N65 implements InterfaceC7007Nbc {
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List A04;
    public final boolean A05;

    public N65(Integer num, String str, String str2, String str3, List list) {
        this.A03 = str;
        this.A01 = str2;
        this.A00 = num;
        this.A04 = list;
        this.A02 = str3;
        boolean z = false;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C4855Mcm) it.next()).A00()) {
                    z = true;
                    break;
                }
            }
        }
        this.A05 = z;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "footer_action";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A05;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N65) {
                N65 n65 = (N65) obj;
                if (!this.A03.equals(n65.A03) || !this.A01.equals(n65.A01) || this.A00 != n65.A00 || !csz.areEqual(this.A04, n65.A04) || !csz.areEqual(this.A02, n65.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = 002.A06(this.A01, 18k.A0A(this.A03));
        Integer num = this.A00;
        return ((((iA06 + (num == null ? 0 : 4HX.A06(num, AbstractC4539MTq.A00(num)))) * 31) + 002.A04(this.A04)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A01;
        Integer num = this.A00;
        List list = this.A04;
        String str3 = this.A02;
        StringBuilder sbA0w = 001.A0w("FooterActionSectionContent(responseId=", str);
        sbA0w.append(", ctaText=");
        sbA0w.append(str2);
        sbA0w.append(Nc0.A00(103));
        sbA0w.append(num != null ? AbstractC4539MTq.A00(num) : "null");
        sbA0w.append(", additionalContent=");
        sbA0w.append(list);
        return 4HX.A0l(", ctaUrl=", str3, sbA0w);
    }
}
