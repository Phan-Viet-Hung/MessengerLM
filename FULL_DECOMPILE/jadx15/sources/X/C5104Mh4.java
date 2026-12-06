package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mh4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5104Mh4 {
    public final int A00;
    public final List A01;

    public C5104Mh4(List list, int i) {
        this.A01 = list;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5104Mh4) {
                C5104Mh4 c5104Mh4 = (C5104Mh4) obj;
                if (!csz.areEqual(this.A01, c5104Mh4.A01) || this.A00 != c5104Mh4.A00) {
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
        return AbstractC1604L6x.A0j(", currentIndex=", 001.A0t(list, "EditHistoryState(history="), this.A00);
    }

    public C5104Mh4() {
        this(001.A0z(), -1);
    }
}
