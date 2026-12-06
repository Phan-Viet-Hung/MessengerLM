package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mh6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5106Mh6 {
    public final int A00;
    public final List A01;

    public C5106Mh6(List list, int i) {
        this.A01 = list;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5106Mh6) {
                C5106Mh6 c5106Mh6 = (C5106Mh6) obj;
                if (!csz.areEqual(this.A01, c5106Mh6.A01) || this.A00 != c5106Mh6.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }

    public String toString() {
        List list = this.A01;
        return AbstractC1604L6x.A0j(", currentIndex=", 001.A0t(list, "EditCanvasHistoryState(history="), this.A00);
    }

    public C5106Mh6() {
        this(001.A0z(), -1);
    }
}
