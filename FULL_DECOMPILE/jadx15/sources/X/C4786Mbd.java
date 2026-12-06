package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mbd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4786Mbd {
    public final List A00;
    public final List A01;
    public final boolean A02;

    public C4786Mbd(List list, List list2, boolean z) {
        csz.A0o(list);
        this.A02 = z;
        this.A00 = list;
        this.A01 = list2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4786Mbd) {
                C4786Mbd c4786Mbd = (C4786Mbd) obj;
                if (this.A02 != c4786Mbd.A02 || !this.A00.equals(c4786Mbd.A00) || !csz.areEqual(this.A01, c4786Mbd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A00, 4HW.A0A(this.A02)) + 002.A04(this.A01);
    }

    public String toString() {
        boolean z = this.A02;
        List list = this.A00;
        List list2 = this.A01;
        StringBuilder sbA0u = 18l.A0u("RichResponseTableRow(isHeader=", z);
        sbA0u.append(", cells=");
        sbA0u.append(list);
        return 18n.A0U(list2, ", markdownCells=", sbA0u);
    }
}
