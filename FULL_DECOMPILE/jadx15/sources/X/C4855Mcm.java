package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mcm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4855Mcm {
    public final Long A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final C4740Mas A07;

    public C4855Mcm(Long l, String str, String str2, List list, List list2, List list3, C4740Mas c4740Mas) {
        csz.A0f(list);
        this.A02 = str;
        this.A01 = str2;
        this.A06 = list;
        this.A05 = list2;
        this.A04 = list3;
        this.A07 = c4740Mas;
        this.A00 = l;
        this.A03 = QJb.A1D(list2 == null ? QJa.A00 : list2, list);
    }

    public final boolean A00() {
        List list = this.A03;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C5307Mm5.A00(it).BqX()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4855Mcm) {
                C4855Mcm c4855Mcm = (C4855Mcm) obj;
                if (!csz.areEqual(this.A02, c4855Mcm.A02) || !csz.areEqual(this.A01, c4855Mcm.A01) || !this.A06.equals(c4855Mcm.A06) || !csz.areEqual(this.A05, c4855Mcm.A05) || !csz.areEqual(this.A04, c4855Mcm.A04) || !csz.areEqual(this.A07, c4855Mcm.A07) || !csz.areEqual(this.A00, c4855Mcm.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((002.A05(this.A06, ((18o.A03(this.A02) * 31) + 18o.A03(this.A01)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A07)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A01;
        List list = this.A06;
        List list2 = this.A05;
        List list3 = this.A04;
        C4740Mas c4740Mas = this.A07;
        Long l = this.A00;
        StringBuilder sbA0w = 001.A0w("UnifiedResponseDataModel(responseId=", str);
        sbA0w.append(", chunkId=");
        sbA0w.append(str2);
        sbA0w.append(", richResponseSections=");
        sbA0w.append(list);
        sbA0w.append(", richResponseFooterSections=");
        sbA0w.append(list2);
        sbA0w.append(", nestedRichResponseDataModels=");
        sbA0w.append(list3);
        sbA0w.append(", embeddedScreens=");
        sbA0w.append(c4740Mas);
        return 18n.A0U(l, ", ttftMs=", sbA0w);
    }
}
